package link.mccoy88f.zephyr

import android.app.Dialog
import android.app.role.RoleManager
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.Window
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import link.mccoy88f.zephyr.MainActivity.Companion.FIRE_HELP_URL
import link.mccoy88f.zephyr.MainActivity.Companion.HELP_URL
import link.mccoy88f.zephyr.MainActivity.Companion.ROLE_REQUEST
import link.mccoy88f.zephyr.MainActivity.Companion.WRITE_SECURE
import link.mccoy88f.zephyr.SettingsRows.HOME_REMOTE_ROW
import java.net.InetSocketAddress
import java.net.Socket

// Making Home land on Zephyr TV: the Home button service, the default-home role, and the guided setup popups.
// Functions of MainActivity, kept here by topic; their state lives in MainActivity.

/**
 * Android drops our Home service from the enabled accessibility services whenever the app is
 * force-stopped, and then Home lands on Google TV. Put it back (needs the adb-granted permission),
 * unless the user turned it off.
 */
internal fun MainActivity.ensureHomeService() {
    if (homeServiceOn()) {
        HomeAlarm.engage(this) // the permission may have come after the service
        return prefs.edit().remove(K.HOME_OFF).apply() // what Android says wins
    }
    HomeAlarm.release(this) // the service died without telling us: its alarm setting must not stay
    if (prefs.getBoolean(K.HOME_OFF, false) || checkSelfPermission(WRITE_SECURE) != PackageManager.PERMISSION_GRANTED) return
    val me = ComponentName(this, HomeOverride::class.java).flattenToString()
    val on = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES).orEmpty()
    Settings.Secure.putString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES, if (on.isEmpty()) me else "$on:$me")
    Settings.Secure.putInt(contentResolver, Settings.Secure.ACCESSIBILITY_ENABLED, 1)
}

/** Compared as components: Settings may store us in short form (link.mccoy88f.zephyr/.HomeOverride). */
internal fun MainActivity.homeServiceOn(): Boolean {
    val me = ComponentName(this, HomeOverride::class.java)
    return Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES).orEmpty()
        .split(':').any { ComponentName.unflattenFromString(it) == me }
}

internal fun MainActivity.toggleHomeButton() {
    val wasOn = homeServiceOn()
    // A Fire TV has no switch of its own for the service: the guided setup instead, unless Zephyr TV can switch it on.
    if (!wasOn && isFireTv(this) && checkSelfPermission(WRITE_SECURE) != PackageManager.PERMISSION_GRANTED) {
        closeLauncherSettings()
        return startHomeSetup()
    }
    if (wasOn) turnOffHomeButton() else turnOnHomeButton()
    showHomeRemotePage(focus = 1)
    // Not switched from here: Android's Accessibility settings opened. Back from them, the switch as it is then.
    if (homeServiceOn() == wasOn) pageReturn = { showHomeRemotePage(focus = 1) }
}

/** Keys straight to the system, not through the Home service's filter (see HomeOverride). Off by default. */
internal fun MainActivity.directKeys() = prefs.getBoolean(K.DIRECT_KEYS, false)

internal fun MainActivity.toggleDirectKeys() {
    prefs.edit().putBoolean(K.DIRECT_KEYS, !directKeys()).commit() // committed: the service reads it at once
    HomeOverride.running?.applyKeyFilter()
    showHomeRemotePage(focus = 2)
}

/** Remote behaviour: setting up Home, the Home button service, Direct remote keys and the default launcher. */
internal fun MainActivity.showHomeRemotePage(focus: Int = 0) {
    val fire = isFireTv(this) // Fire OS never gives apps the Home key, nor another launcher: those two rows do nothing there
    val intro = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(14), dp(4), dp(14), dp(8))
        addView(label(getString(if (fire) R.string.home_remote_intro_fire else R.string.home_remote_intro), 13f).apply {
            maxLines = 8
            setLineSpacing(0f, 1.15f)
        })
    }
    showPage(
        getString(R.string.setting_home_remote),
        listOfNotNull(
            page(getString(R.string.setup_home)) { closeLauncherSettings(); startHomeSetup() },
            page(getString(R.string.setting_home_button), toggle(homeServiceOn())) { toggleHomeButton() },
            if (fire) null else page(getString(R.string.setting_direct_keys),
                if (directKeys()) getString(R.string.direct_keys_on) else getString(R.string.state_off)) { toggleDirectKeys() },
            if (fire) null else page(getString(R.string.setting_default_launcher),
                if (isDefaultHome()) getString(R.string.plume_press_change) else getString(R.string.default_launcher_set_prompt)) {
                pageReturn = { showHomeRemotePage(focus = 3) } // back from Android's dialog or Settings: the row as it is now
                makeDefaultHome()
            },
        ),
        focus = focus,
        top = intro,
        back = { renderSettings(HOME_REMOTE_ROW) },
    )
}

/** Off hands Home back to the TV's own launcher, and Zephyr TV leaves it off until switched on again. */
internal fun MainActivity.turnOffHomeButton() {
    prefs.edit().putBoolean(K.HOME_OFF, true).apply()
    HomeOverride.running?.disableSelf()
    if (homeServiceOn() && checkSelfPermission(WRITE_SECURE) == PackageManager.PERMISSION_GRANTED) {
        val me = ComponentName(this, HomeOverride::class.java)
        val on = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES).orEmpty()
        Settings.Secure.putString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES,
            on.split(':').filter { ComponentName.unflattenFromString(it) != me }.joinToString(":"))
    }
    HomeAlarm.release(this)
    if (homeServiceOn()) {
        toast(R.string.home_off_hint)
        openSettings(Settings.ACTION_ACCESSIBILITY_SETTINGS)
    }
}

/** The Home key service is an accessibility service, which Android only lets the user switch on. */
internal fun MainActivity.turnOnHomeButton() {
    prefs.edit().remove(K.HOME_OFF).apply()
    ensureHomeService() // works where the adb permission was granted
    if (homeServiceOn()) return
    // The written path is the safety net: some Google TVs (a Xiaomi stick) answer the Accessibility link
    // with "You don't have an app that can do this", which we can't detect from here.
    toast(R.string.home_on_hint)
    openHomeServiceSettings()
}

/**
 * Opens [intent]'s screen if the TV really has it: many TVs answer settings actions with an empty stub, which
 * opens without error and shows nothing. Telling needs the action in the manifest's <queries>; one Android won't
 * resolve for us is still tried, as before. False when nothing opened.
 */
internal fun MainActivity.tryScreen(intent: Intent): Boolean {
    val found = intent.resolveActivity(packageManager)
    if (found != null && found.className.contains("Stub", ignoreCase = true)) return false
    return try {
        startActivity(intent)
        true
    } catch (e: Exception) {
        false
    }
}

/** False when no Settings screen opened at all. */
internal fun MainActivity.openHomeServiceSettings(): Boolean {
    val service = ComponentName(this, HomeOverride::class.java).flattenToString()
    val tries = listOf(
        // Straight to our own toggle (Android 12+, where the TV supports it), then the list, then Settings.
        Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS").putExtra(Intent.EXTRA_COMPONENT_NAME, service),
        Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS),
        Intent(Settings.ACTION_SETTINGS),
    )
    return tries.any { tryScreen(it) }
}

internal fun MainActivity.isDefaultHome() = Build.VERSION.SDK_INT >= 29 &&
    getSystemService(RoleManager::class.java).isRoleHeld(RoleManager.ROLE_HOME)

/**
 * Asks Android to make us the default home app (its own confirmation dialog). On Google TV the system
 * launcher still wins Home intents, which is why the Home button service exists; on other Android TVs
 * this alone is enough. Where Android can't ask: the TV's home app settings, else Android's chooser of home
 * apps (only shown while none is the default; "Always" makes it stick), else the ADB commands.
 */
internal fun MainActivity.makeDefaultHome() {
    if (canAskForHome()) return askForHome()
    if (isDefaultHome()) return openSettings(Settings.ACTION_HOME_SETTINGS) // Android lets apps ask for Home, not give it back
    if (tryScreen(Intent(Settings.ACTION_HOME_SETTINGS))) return
    val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
    val current = packageManager.resolveActivity(home, PackageManager.MATCH_DEFAULT_ONLY)?.activityInfo
    if ((current == null || current.packageName == "android") && tryScreen(home)) return
    closeLauncherSettings()
    homeWays = homeWays(homeDevice(this), Build.VERSION.SDK_INT, canAskForHome())
    computerPopup()
}

/** Android 10+ can show its own "use as home app" dialog; older versions only have the Settings screen. */
internal fun MainActivity.canAskForHome() = Build.VERSION.SDK_INT >= 29 &&
    getSystemService(RoleManager::class.java).let { it.isRoleAvailable(RoleManager.ROLE_HOME) && !it.isRoleHeld(RoleManager.ROLE_HOME) }

internal fun MainActivity.askForHome() {
    if (Build.VERSION.SDK_INT < 29) return
    @Suppress("DEPRECATION")
    startActivityForResult(getSystemService(RoleManager::class.java).createRequestRoleIntent(RoleManager.ROLE_HOME), ROLE_REQUEST)
}

/** First which kind of device this is and what setup does on it; then the ways that suit it, one at a time. */
internal fun MainActivity.startHomeSetup() {
    val device = homeDevice(this)
    homeWays = homeWays(device, Build.VERSION.SDK_INT, canAskForHome())
    homePopup(0, getString(when (device) {
        HomeDevice.FIRE_TV -> R.string.setup_device_fire_title
        HomeDevice.GOOGLE_TV -> R.string.setup_device_google_title
        HomeDevice.ANDROID -> R.string.setup_device_android_title
    }, Build.MODEL), getString(when (device) {
        HomeDevice.FIRE_TV -> R.string.setup_device_fire_body
        HomeDevice.GOOGLE_TV -> R.string.setup_device_google_body
        HomeDevice.ANDROID -> R.string.setup_device_android_body
    }), null,
        getString(R.string.setup_continue) to {
            when {
                homeServiceOn() -> testPopup(HomeWay.SERVICE)
                device == HomeDevice.ANDROID && isDefaultHome() -> testPopup(HomeWay.ROLE)
                else -> tryHomeWay(homeWays.first())
            }
        },
        getString(R.string.setup_not_now) to { setupDialog?.dismiss() })
}

internal fun MainActivity.tryHomeWay(way: HomeWay) = when (way) {
    HomeWay.ROLE -> rolePopup()
    HomeWay.SERVICE -> tryHomeService()
    HomeWay.RESTRICTED -> restrictedPopup()
    HomeWay.ADB_HERE -> adbHerePopup()
    HomeWay.ADB_COMPUTER -> computerPopup()
}

/** [way] didn't do it: the next one for this device; the last one stays. */
private fun MainActivity.nextHomeWay(way: HomeWay) =
    tryHomeWay(homeWays.getOrNull(homeWays.indexOf(way) + 1) ?: HomeWay.ADB_COMPUTER)

/** The Home press didn't come back here. With the service on, what's left are the ADB commands. */
private fun MainActivity.homeTestFailed(way: HomeWay) = if (way == HomeWay.ROLE) nextHomeWay(way) else computerPopup()

internal fun MainActivity.afterHomeRole() = if (isDefaultHome()) testPopup(HomeWay.ROLE) else nextHomeWay(HomeWay.ROLE)

internal fun MainActivity.tryHomeService() {
    prefs.edit().remove(K.HOME_OFF).apply()
    ensureHomeService() // works where the adb permission was granted
    if (homeServiceOn()) testPopup(HomeWay.SERVICE) else servicePopup()
}

/** Back from the role dialog, a system screen, or another home screen after a Home press. */
internal fun MainActivity.homeSetupResumed() {
    val step = setupStep
    val failed = homeTest
    if (step == HomeWay.SERVICE) {
        setupStep = null
        if (homeServiceOn()) testPopup(HomeWay.SERVICE)
        // Allowed in App info and still off: past it, not round again.
        else nextHomeWay(if (restrictedTried) HomeWay.RESTRICTED else HomeWay.SERVICE)
    } else if (step == HomeWay.RESTRICTED) {
        setupStep = null
        servicePopup() // the switch may work now
    } else if (failed != null && leftDuringTest) {
        homeTest = null
        homeTestFailed(failed)
    }
}

/**
 * First start: where films and series come from, Nuvio's catalog (TMDB, in the TV's language) or Cinemeta; then
 * [next], the Home setup. Settings → Catalog source changes it later.
 */
internal fun MainActivity.catalogPopup(next: () -> Unit) = homePopup(0, getString(R.string.setup_catalog_title),
    getString(R.string.setup_catalog_body), null,
    getString(R.string.catalog_nuvio) to { setCatalog(nuvioUrl()); next() },
    getString(R.string.cinemeta_default) to { setCatalog(null); next() })

/**
 * First start, first of all: a local account (nothing to sign up for; this TV keeps its things to itself) or a Zephyr
 * TV account (this TV linked to it, and kept in step with the account's other TVs: see Sync). Then [next].
 */
internal fun MainActivity.accountPopup(next: () -> Unit) = homePopup(0, getString(R.string.setup_account_title),
    getString(R.string.setup_account_body), null,
    getString(R.string.setup_account_local) to next,
    getString(R.string.setup_account_ztv) to { setupLink(next) })

/**
 * The first start's linking: the code and its QR code on the card; once allowed, the first sync. The account had
 * settings: the home screen built again with them, the Home setup after (see K.SETUP_RESUME), the catalog already
 * chosen. Else, or offline, [next] as with a local account. Back: the choice again.
 */
private fun MainActivity.setupLink(next: () -> Unit) {
    var on = true
    val title = getString(R.string.setup_account_ztv)
    val back = getString(R.string.dialog_cancel) to { on = false; accountPopup(next) }
    val status = label("", 14f)
    homePopup(0, title, getString(R.string.ztv_waiting), null, back)
    linkTv({ on && setupDialog != null }, status, { box, url ->
        val open = openLinkRow(url)?.let { (name, _, act) -> name to act }
        if (open != null) homePopup(0, title, "", box, open, back) else homePopup(0, title, "", box, back)
    },
        { toast(R.string.ztv_failed); on = false; accountPopup(next) }) { token, email ->
        firstSync(token, email, { main, names, choose ->
            syncChoice(main, names, { t, body, buttons -> homePopup(0, t, body, null, *buttons.toTypedArray()) }, choose)
        }, { r ->
            if (!on) return@firstSync
            on = false
            if (r?.settings == true) {
                prefs.edit().putBoolean(K.SETUP_RESUME, true).apply()
                Sync.recreatePending = false
                setupDialog?.let { setupDialog = null; it.dismiss() }
                recreate()
            } else next()
        }) { on = false; accountPopup(next) }
    }
}

internal fun MainActivity.rolePopup() = homePopup(homeStep(HomeWay.ROLE), getString(R.string.setup_role_title), getString(R.string.setup_role_body), null,
    getString(R.string.setup_continue) to {
        setupStep = HomeWay.ROLE
        askForHome()
    },
    getString(R.string.setup_not_now) to { setupDialog?.dismiss() })

internal fun MainActivity.testPopup(way: HomeWay) {
    if (previewAt < 0) {
        homeTest = way
        leftDuringTest = false
    }
    homePopup(0, getString(R.string.setup_test_title), getString(R.string.setup_test_body), null,
        getString(R.string.setup_skip_check) to { homeTest = null; homeTestFailed(way) })
}

internal fun MainActivity.servicePopup() = homePopup(homeStep(HomeWay.SERVICE), getString(R.string.setup_service_title),
    getString(if (isFireTv(this)) R.string.setup_service_body_fire else R.string.setup_service_body), null,
    getString(R.string.setup_open_accessibility) to {
        setupStep = HomeWay.SERVICE
        if (!openHomeServiceSettings()) {
            setupStep = null
            nextHomeWay(HomeWay.SERVICE)
        }
    },
    getString(R.string.setup_next_way) to { nextHomeWay(if (restrictedTried) HomeWay.RESTRICTED else HomeWay.SERVICE) },
    getString(R.string.setup_not_now) to { setupDialog?.dismiss() })

/** Android 13+: App info has "Allow restricted settings", as a row or under ⋮, on the TVs that show it. */
internal fun MainActivity.restrictedPopup() {
    if (previewAt < 0) restrictedTried = true
    homePopup(homeStep(HomeWay.RESTRICTED), getString(R.string.setup_restricted_title), getString(R.string.setup_restricted_body), null,
        getString(R.string.setup_open_app_info) to {
            setupStep = HomeWay.RESTRICTED
            val info = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", packageName, null))
            if (runCatching { startActivity(info) }.isFailure) {
                setupStep = null
                nextHomeWay(HomeWay.RESTRICTED)
            }
        },
        getString(R.string.setup_next_way) to { nextHomeWay(HomeWay.RESTRICTED) },
        getString(R.string.setup_not_now) to { setupDialog?.dismiss() })
}

/**
 * ADB with no computer: with debugging on, Zephyr TV connects to this device itself, the device asks the user, and
 * Zephyr TV gives itself the one permission that lets it switch its Home service on.
 */
internal fun MainActivity.adbHerePopup(failed: Boolean = false) {
    val how = getString(if (isFireTv(this)) R.string.setup_adb_here_body_fire else R.string.setup_adb_here_body)
    homePopup(homeStep(HomeWay.ADB_HERE), getString(R.string.setup_adb_here_title),
        if (failed) getString(R.string.setup_adb_here_failed) + "\n\n" + how else how, null,
        getString(R.string.setup_open_developer) to {
            if (!tryScreen(Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS))) openSettings(Settings.ACTION_SETTINGS)
        },
        getString(R.string.setup_connect) to { connectAdbHere() },
        getString(R.string.setup_next_way) to { nextHomeWay(HomeWay.ADB_HERE) },
        getString(R.string.setup_not_now) to { setupDialog?.dismiss() })
}

private fun MainActivity.connectAdbHere() {
    homePopup(homeStep(HomeWay.ADB_HERE), getString(R.string.setup_adb_here_title), getString(R.string.setup_adb_here_wait), null,
        getString(R.string.dialog_cancel) to { setupDialog?.dismiss() })
    val dialog = setupDialog
    val socket = Socket()
    homeAdb = socket
    Thread({
        // What counts is the permission, checked below: the connection may also drop right after the grant.
        runCatching { socket.use { LocalAdb.shell(it, "pm grant $packageName $WRITE_SECURE", InetSocketAddress("127.0.0.1", 5555)) } }
            .onFailure { warn("home setup: ADB to this device ($it)") }
        ui.post {
            if (homeAdb !== socket || setupDialog !== dialog || isDestroyed) return@post
            homeAdb = null
            if (checkSelfPermission(WRITE_SECURE) == PackageManager.PERMISSION_GRANTED) tryHomeService() else adbHerePopup(failed = true)
        }
    }, "home-adb").start()
}

/** The one-time grant lets Zephyr TV switch the service on itself, past the greyed-out toggle. */
internal fun MainActivity.computerPopup() {
    val mono = Typeface.MONOSPACE
    val code = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(14), dp(10), dp(14), dp(10))
        background = GradientDrawable().apply {
            cornerRadius = dp(10).toFloat()
            setColor(if (dark) 0xFF09090B.toInt() else 0xFFE9EBEF.toInt())
        }
        // The grant switches the Home button service on; set-home-activity makes Zephyr TV the home app where the
        // TV has no screen for it (on TVs without Google TV's launcher that alone is enough); the listener, what's playing.
        listOfNotNull(lanAddress()?.let { "adb connect $it:5555" }, "adb shell pm grant $packageName $WRITE_SECURE",
            "adb shell cmd package set-home-activity $packageName/.MainActivity".takeIf { !isFireTv(context) }, // Fire OS ignores it
            "adb shell $LISTENER_GRANT").forEach {
            addView(label(it, 12f).apply { typeface = mono; maxLines = 2; ellipsize = null; setPadding(0, dp(2), 0, dp(2)) })
        }
    }
    val qr = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER_HORIZONTAL
        addView(ImageView(context).apply { setImageBitmap(qrBitmap(if (isFireTv(context)) FIRE_HELP_URL else HELP_URL, dp(108))) }, LinearLayout.LayoutParams(dp(108), dp(108)))
        addView(label(getString(R.string.setup_scan_help), 11f).apply { alpha = 0.6f; setPadding(0, dp(6), 0, 0) })
    }
    val extra = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        setPadding(0, dp(12), 0, 0)
        addView(code, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
        addView(qr, LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT).apply { marginStart = dp(20) })
    }
    homePopup(homeStep(HomeWay.ADB_COMPUTER), getString(R.string.setup_adb_title), getString(R.string.setup_adb_body), extra,
        getString(R.string.setup_try_again) to { tryHomeService() },
        getString(R.string.setup_close) to { setupDialog?.dismiss() })
}

internal fun MainActivity.donePopup() = homePopup(0, getString(R.string.setup_done_title),
    getString(if (homeServiceOn() && homeDevice(this) == HomeDevice.GOOGLE_TV) R.string.setup_done_body_service else R.string.setup_done_body), null,
    getString(R.string.setup_done) to { setupDialog?.dismiss() })

/** [way]'s place among this device's ways, for the card's "Step 1 of 3". */
private fun MainActivity.homeStep(way: HomeWay) = homeWays.indexOf(way) + 1

/** A card in the middle of the screen over the dimmed home screen, in the hold menus' colours. */
internal fun MainActivity.homePopup(step: Int, title: String, body: String, extra: View?, vararg buttons: Pair<String, () -> Unit>) {
    setupDialog?.let { setupDialog = null; it.dismiss() } // replaced, not closed: the dismiss listener leaves the flow alone
    val card = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(28), dp(24), dp(28), dp(20))
        background = GradientDrawable().apply {
            cornerRadius = dp(16).toFloat()
            setColor(if (dark) 0xFF141418.toInt() else 0xFFF7F8FA.toInt())
        }
        if (step > 0) addView(label(getString(R.string.setup_step, step, homeWays.size), 12f).apply { alpha = 0.6f })
        addView(label(title, 22f).apply { setTypeface(typeface, Typeface.BOLD); setPadding(0, dp(4), 0, 0) })
        addView(label(body, 14f).apply { maxLines = 11; alpha = 0.8f; setLineSpacing(0f, 1.15f); setPadding(0, dp(10), 0, 0) })
        extra?.let { addView(it) }
        buttons.forEachIndexed { i, (name, action) ->
            addView(settingsRow(name, "") { if (previewAt >= 0) previewHomeSetup(previewAt + 1) else action() },
                LinearLayout.LayoutParams(MATCH_PARENT, dp(44)).apply { topMargin = if (i == 0) dp(20) else dp(4) })
        }
    }
    val dialog = Dialog(this)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
    dialog.setContentView(card)
    dialog.window?.run {
        setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setLayout(dp(if (extra != null) 600 else 480), ViewGroup.LayoutParams.WRAP_CONTENT)
        setDimAmount(0.6f)
    }
    dialog.setOnDismissListener {
        if (setupDialog !== dialog) return@setOnDismissListener
        setupDialog = null // closed with Back or a button: setup stops here, and Settings can start it again
        setupStep = null
        homeTest = null
        restrictedTried = false
        homeAdb?.let { socket -> runCatching { socket.close() } } // cancelled: the question on the TV has no one to answer to
        homeAdb = null
        previewAt = -1
    }
    setupDialog = dialog
    dialog.show()
    card.getChildAt(card.childCount - buttons.size).requestFocus()
}

/** Debug builds: every popup in turn, with buttons that only move on, to check the look on a TV. */
internal fun MainActivity.previewHomeSetup(at: Int = 0) {
    previewAt = at
    if (at == 0) homeWays = homeWays(homeDevice(this), Build.VERSION.SDK_INT, canAsk = true)
    when (at) {
        0 -> accountPopup {}
        1 -> startHomeSetup()
        2 -> rolePopup()
        3 -> testPopup(HomeWay.ROLE)
        4 -> servicePopup()
        5 -> restrictedPopup()
        6 -> adbHerePopup()
        7 -> computerPopup()
        8 -> donePopup()
        else -> setupDialog?.dismiss()
    }
}
