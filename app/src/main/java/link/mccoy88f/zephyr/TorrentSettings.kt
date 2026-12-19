package link.mccoy88f.zephyr

import android.content.Intent
import android.content.pm.PackageInstaller
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.LinearLayout
import link.mccoy88f.zephyr.MainActivity.Companion.REPO
import link.mccoy88f.zephyr.MainActivity.Companion.SUBMENU
import link.mccoy88f.zephyr.SettingsRows.TORRENT_ROW

// Settings → Content → Torrent engine: Zephyr Torrent installed, updated and removed (see Torrents), and its
// settings: how much its cache may hold, whether it keeps it, whether finished downloads are shared on. The engine
// comes from Zephyr TV's own release on GitHub (ZephyrTorrent.apk, next to ZephyrTV.apk), through the same install
// session as Zephyr TV's updates. Functions of MainActivity, kept here by topic.

/** Being installed (the download and Android's install). */
@Volatile private var installingEngine = false

/** The cache limits to choose from, in MB. */
private val CACHE_SIZES = listOf(1024, 2048, 4096, 8192, 16384)

/** The upload limits to choose from, in KB/s: 0 for none. */
private val UPLOAD_KB = listOf(10, 25, 50, 100, 250, 500, 1024, 0)

/** The engine's Update pressed once: the row says the version there is, and the next press installs it. */
private var engineUpdateSeen = false

/** The row's value: not installed, or its version (with "update" when an older one than this release's). */
internal fun MainActivity.torrentValue(): String {
    val v = Torrents.installed(this) ?: return getString(if (installingEngine) R.string.torrent_installing else R.string.torrent_not_installed)
    return if (v.first < Torrents.bundledVersion(this)) getString(R.string.torrent_update_value, v.second) else v.second
}

/**
 * The engine's page: installed, its version, its settings (asked of the engine first, off the main thread: its process
 * may have to start), Update and Uninstall; not installed, what torrents mean for the user, then Install.
 */
internal fun MainActivity.torrentPage(focus: Int = 0) {
    val title = getString(R.string.setting_torrent_engine)
    val installed = Torrents.installed(this)
    // What a torrent shows of the TV, and whose the choice is: above the rows, whether it's installed or not.
    val intro = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(14), dp(4), dp(14), dp(8))
        addView(label(getString(R.string.torrent_intro), 13f).apply {
            maxLines = 10
            setLineSpacing(0f, 1.15f)
        })
    }
    if (installed == null) {
        val rows = listOf(
            if (installingEngine) page(getString(R.string.torrent_installing)) { }
            else page(getString(R.string.torrent_install), getString(R.string.torrent_install_size)) { installEngine() },
        )
        return showPage(title, rows, top = intro, back = { renderSettings(TORRENT_ROW) })
    }
    netIo.execute {
        applyTorrentBackupNow()
        val s = Torrents.settings(this)?.also { rememberTorrent(it) }
        val nodes = Torrents.call(this, "health")?.getLong("nodes")
        val cacheUse = Torrents.call(this, "cache")?.let { it.getLong("used") to it.getLong("free") }
        ui.post {
            if (settingsScrim.visibility != android.view.View.VISIBLE) return@post // the settings closed meanwhile
            val cache = s?.getInt("cache_mb") ?: 4096
            val keep = s?.getBoolean("keep_cache") ?: false
            val upload = s?.getInt("upload_kb") ?: 10
            // The page again with the engine's answer, where it was (see showPage); no answer, said so.
            fun set(b: Bundle.() -> Unit, at: Int) = netIo.execute {
                val ok = Torrents.settings(this, Bundle().apply(b))?.also { rememberTorrent(it) } != null
                ui.post {
                    if (!ok) android.widget.Toast.makeText(this, getString(R.string.torrent_disconnected) +
                        (Torrents.lastError?.let { " · $it" } ?: ""), android.widget.Toast.LENGTH_LONG).show()
                    if (pageShowing(title)) torrentPage(at)
                }
            }
            val older = installed.first < Torrents.bundledVersion(this)
            val rows = ArrayList<Triple<String, String, () -> Unit>>()
            rows += page(getString(R.string.torrent_state), engineState(nodes)) { }
            rows += page(getString(R.string.torrent_version), installed.second) { }
            // Update in two steps: the first press says which version there is, the second installs it.
            val updateAt = rows.size
            if (older) rows += when {
                installingEngine -> page(getString(R.string.torrent_installing)) { }
                engineUpdateSeen -> page(getString(R.string.update_available_version, getString(R.string.torrent_version_name)),
                    getString(R.string.update_press_again)) { engineUpdateSeen = false; installEngine() }
                else -> page(getString(R.string.torrent_update), SUBMENU) { engineUpdateSeen = true; torrentPage(updateAt) }
            }
            // How much the streams' cache may hold: a film bigger than this is only downloaded around where it plays.
            val cacheAt = rows.size
            rows += choice(getString(R.string.torrent_cache), CACHE_SIZES.map { it to sizeName(it.toLong() shl 20) }, cache,
                reopen = { torrentPage(cacheAt) }) { mb -> set({ putInt("cache_mb", mb) }, cacheAt) }
                .hinted(getString(R.string.hint_torrent_cache))
            // What the cache takes now, and what's free on the drive; emptied at a press (all but the stream playing).
            val usedAt = rows.size
            rows += page(getString(R.string.torrent_cache_used), cacheUse?.let { (used, free) ->
                getString(R.string.torrent_cache_used_value, sizeName(used).ifEmpty { "0 MB" }, sizeName(free))
            } ?: "") { }
            rows += page(getString(R.string.torrent_clear_cache)) {
                netIo.execute {
                    val ok = Torrents.call(this, "clear_cache") != null
                    ui.post {
                        toast(if (ok) R.string.torrent_cache_cleared else R.string.torrent_disconnected)
                        if (pageShowing(title)) torrentPage(usedAt + 1)
                    }
                }
            }
            // What the TV sends while it downloads (never otherwise): 10 KB/s at least, up to no limit.
            val uploadAt = rows.size
            rows += choice(getString(R.string.torrent_upload), UPLOAD_KB.map { kb ->
                kb to if (kb == 0) getString(R.string.torrent_upload_none) else Torrents.speedName(kb * 1024L)
            }, upload, reopen = { torrentPage(uploadAt) }) { kb -> set({ putInt("upload_kb", kb) }, uploadAt) }
                .hinted(getString(R.string.hint_torrent_upload))
            // A torrent watched, kept: handed to the engine as a download of its own, in the download folder.
            val keepAt = rows.size
            rows += page(getString(R.string.torrent_keep_cache), toggle(keep)) { set({ putBoolean("keep_cache", !keep) }, keepAt) }
                .hinted(getString(R.string.hint_torrent_keep))
            rows += page(getString(R.string.torrent_uninstall)) {
                runCatching { startActivity(Intent(Intent.ACTION_DELETE, Uri.fromParts("package", Torrents.enginePackage(this), null))) }
            }
            showPage(title, rows, focus = focus.coerceAtLeast(0), top = intro, back = { renderSettings(TORRENT_ROW) })
            val row = settingsList.getChildAt(1) as? LinearLayout ?: return@post
            stateDot(row, nodes)
            watchEngine(title, row)
        }
    }
}

/** The engine's state as the status row says it: off (no answer), joining the network (no DHT nodes yet), on. */
private fun MainActivity.engineState(nodes: Long?): String = when {
    nodes == null -> getString(R.string.torrent_disconnected) + (Torrents.lastError?.let { " · " + it.take(40) } ?: "")
    nodes <= 0 -> getString(R.string.torrent_joining)
    else -> getString(R.string.torrent_connected, nodes.toInt())
}

/** The status row's dot: red off, yellow joining, green on. */
private fun MainActivity.stateDot(row: LinearLayout, nodes: Long?) {
    val color = when {
        nodes == null -> 0xFFE53935.toInt()
        nodes <= 0 -> 0xFFFDD835.toInt()
        else -> 0xFF43A047.toInt()
    }
    val dot = row.findViewWithTag<android.view.View>("engine_dot") ?: android.view.View(this).apply {
        tag = "engine_dot"
        row.addView(this, 1, LinearLayout.LayoutParams(dp(12), dp(12)).apply { marginStart = dp(10); marginEnd = dp(4) })
    }
    dot.background = android.graphics.drawable.GradientDrawable().apply { shape = android.graphics.drawable.GradientDrawable.OVAL; setColor(color) }
}

/** The status row asked again every two seconds while the engine's page is up: joining turns to on as it finds nodes. */
private fun MainActivity.watchEngine(title: String, row: LinearLayout) {
    ui.postDelayed({
        if (!pageShowing(title) || !row.isAttachedToWindow) return@postDelayed
        netIo.execute {
            val nodes = Torrents.call(this, "health")?.getLong("nodes")
            ui.post {
                if (!row.isAttachedToWindow) return@post
                (row.getChildAt(row.childCount - 1) as? android.widget.TextView)?.text = engineState(nodes)
                stateDot(row, nodes)
                watchEngine(title, row)
            }
        }
    }, 2000)
}

/**
 * The engine downloaded from this version's release and installed; Android's own box asks first, unless Zephyr TV
 * may install apps on its own (Android 12 and later, when it installed them before).
 */
private fun MainActivity.installEngine() {
    if (installingEngine) return
    if (android.os.Build.VERSION.SDK_INT >= 26 && !packageManager.canRequestPackageInstalls()) {
        toast(R.string.toast_update_permission)
        return openSettings(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:$packageName"))
    }
    installingEngine = true
    torrentPage()
    longIo.execute {
        val ok = runCatching {
            Updater.install(this, REPO, myVersion().substringBefore('+'), apk = "ZephyrTorrent.apk", pkg = Torrents.enginePackage(this), what = "torrent")
        }.onFailure { warn("torrent engine download failed ($it)") }.isSuccess
        ui.post {
            if (!ok) {
                installingEngine = false
                toast(R.string.torrent_install_failed)
            }
            if (pageShowing(getString(R.string.setting_torrent_engine))) torrentPage()
        }
    }
}

/** The engine's install came back (see installStatus): torrent streams offered from now, if it went. */
internal fun MainActivity.torrentInstalled(status: Int, why: String?) {
    installingEngine = false
    if (status != PackageInstaller.STATUS_SUCCESS) {
        warn("torrent engine install failed: $status $why")
        if (status != PackageInstaller.STATUS_FAILURE_ABORTED) toast(R.string.torrent_install_failed)
    } else {
        Torrents.refresh(this) // the streams kept already have their torrents, left out until now (see cachedStreams)
        toast(R.string.torrent_installed)
    }
    if (pageShowing(getString(R.string.setting_torrent_engine))) torrentPage()
}

/** The engine's settings as it answered ([s]), kept here for backups (K.TORRENT): the engine is another app. */
internal fun MainActivity.rememberTorrent(s: Bundle) {
    val o = org.json.JSONObject().put("cache_mb", s.getInt("cache_mb", 4096)).put("upload_kb", s.getInt("upload_kb", 10))
        .put("keep_cache", s.getBoolean("keep_cache", false))
    prefs.edit().putString(K.TORRENT, o.toString()).apply()
}

/** A backup's torrent settings (see Backup.restore), handed to the engine when it's installed: in the background. */
internal fun MainActivity.applyTorrentBackup() {
    if (torrentBackupTried || !prefs.getBoolean(K.TORRENT_PENDING, false) || Torrents.installed(this) == null) return
    torrentBackupTried = true // once a run: starting the engine brings the home screen back, which would ask again
    netIo.execute { applyTorrentBackupNow() }
}

@Volatile private var torrentBackupTried = false

/** The same, here and now (off the UI thread): once the engine took them, nothing is pending any more. */
private fun MainActivity.applyTorrentBackupNow() {
    if (!prefs.getBoolean(K.TORRENT_PENDING, false) || Torrents.installed(this) == null) return
    val o = runCatching { org.json.JSONObject(prefs.getString(K.TORRENT, null) ?: "") }.getOrNull()
        ?: return run { prefs.edit().remove(K.TORRENT_PENDING).apply() }
    val b = Bundle().apply {
        if (o.has("cache_mb")) putInt("cache_mb", o.optInt("cache_mb"))
        if (o.has("upload_kb")) putInt("upload_kb", o.optInt("upload_kb"))
        if (o.has("keep_cache")) putBoolean("keep_cache", o.optBoolean("keep_cache"))
    }
    if (Torrents.settings(this, b) != null) prefs.edit().remove(K.TORRENT_PENDING).apply()
}
