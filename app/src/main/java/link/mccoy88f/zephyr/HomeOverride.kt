package link.mccoy88f.zephyr

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent

/**
 * Google TV's launcher has to stay enabled (disabling it boot-loops the TV), so we take the Home key before
 * the system sees it and open our home directly; Google TV never flashes up. Holding Home still opens the
 * Google TV dashboard. Covering Google TV whenever it shows stays as the fallback for anything else that
 * opens it (e.g. Back out of the last app).
 *
 * Taking Home means filtering every key: Android hands each one to [onKeyEvent] and waits for the answer, on
 * Zephyr TV's main thread. Where that makes the remote lag, Direct remote keys ([K.DIRECT_KEYS]) turns the
 * filter off: keys go straight to the system, and Home is caught by covering Google TV (it shows for a moment).
 *
 * On a Fire TV covering Amazon's home is the only way: Fire OS keeps the Home key to itself (see [HomeWatch]).
 */
class HomeOverride : AccessibilityService() {
    private val adultRelock = AdultRelock()
    private val handler = Handler(Looper.getMainLooper())
    private val fire by lazy { isFireTv(this) }
    private val watch by lazy { HomeWatch(packageName) }
    private val jump = Runnable { watch.jumped(); goHome(cover = !watch.fromSelf) }

    override fun onServiceConnected() {
        running = this
        applyKeyFilter()
        if (fire) HomeAlarm.engage(this)
        // It runs all the time, the home screen not: standby locks 18+ again while an app is in front too.
        registerReceiver(adultRelock, AdultRelock.FILTER)
    }

    /**
     * Filters the keys (Home taken at once) unless Direct remote keys is on. The XML starts unfiltered. On a Fire TV
     * filtering gives nothing; there the service hears which app every window belongs to, not only Google TV's:
     * another app opening over Amazon's home means Home wasn't where the user was going.
     */
    fun applyKeyFilter() {
        val direct = fire || getSharedPreferences(K.FILE, MODE_PRIVATE).getBoolean(K.DIRECT_KEYS, false)
        val info = serviceInfo ?: return
        val flag = AccessibilityServiceInfo.FLAG_REQUEST_FILTER_KEY_EVENTS
        serviceInfo = info.apply { if (fire) packageNames = null; flags = if (direct) flags and flag.inv() else flags or flag }
    }

    /**
     * Turned off from Android's Accessibility settings: the app mustn't turn it back on (see ensureHomeService).
     * Unbinding also comes with a force-stop or an update, though, and those kill the process right after: the
     * choice is written a moment later, so only an unbind the process outlives counts as the user's.
     */
    override fun onUnbind(intent: Intent?): Boolean {
        running = null
        handler.removeCallbacks(jump)
        runCatching { unregisterReceiver(adultRelock) }
        val app = applicationContext
        Handler(Looper.getMainLooper()).postDelayed({
            if (running == null) {
                app.getSharedPreferences(K.FILE, MODE_PRIVATE).edit().putBoolean(K.HOME_OFF, true).apply()
                HomeAlarm.release(app)
            }
        }, UNBIND_GRACE_MS)
        return super.onUnbind(intent)
    }

    override fun onKeyEvent(e: KeyEvent): Boolean {
        if (e.keyCode != KeyEvent.KEYCODE_HOME) return false
        // Decided on release, by how long it was held: this TV's remote doesn't reliably send key repeats.
        if (e.action == KeyEvent.ACTION_UP && !e.isCanceled) {
            if (e.eventTime - e.downTime < LONG_PRESS_MS) goHome(cover = false) else performGlobalAction(GLOBAL_ACTION_NOTIFICATIONS)
        }
        return true
    }

    /** Back for the phone's remote when another app is in front. */
    fun goBack() = performGlobalAction(GLOBAL_ACTION_BACK)

    /** Zephyr TV starts an activity: on a Fire TV, Amazon's home may show before it (see [HomeWatch.launched]). */
    fun launched() { if (fire) watch.launched(SystemClock.uptimeMillis()) }

    override fun onAccessibilityEvent(e: AccessibilityEvent) {
        if (fire) return fireWindow(e)
        if (e.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED && e.packageName == GOOGLE_TV &&
            e.className?.contains("dashboard", ignoreCase = true) != true
        ) goHome(cover = true)
    }

    private fun fireWindow(e: AccessibilityEvent) {
        if (e.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val after = watch.opened(e.packageName?.toString() ?: return, e.className?.toString(), SystemClock.uptimeMillis())
        if (after == HomeWatch.KEEP) return // the waiting jump stays
        handler.removeCallbacks(jump) // any other window opening means Home wasn't where we were going
        after?.let { handler.postDelayed(jump, it) }
    }

    // Marked as Home so the setup check can tell it from Zephyr TV being opened from the apps list. [cover]: Google TV
    // showed up by itself (Back out of an app), not the Home key: the home screen stays where it was (see onNewIntent).
    private fun goHome(cover: Boolean) {
        val home = Intent(this, MainActivity::class.java).addCategory(Intent.CATEGORY_HOME)
            .putExtra(COVER, cover).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (!HomeAlarm.start(this, home)) startActivity(home)
    }

    override fun onInterrupt() {}

    companion object {
        /** The bound service, so Zephyr TV's switch can turn it off without any permission. */
        var running: HomeOverride? = null
            private set
        const val GOOGLE_TV = "com.google.android.apps.tv.launcherx"
        private const val LONG_PRESS_MS = 500L
        private const val UNBIND_GRACE_MS = 3000L // a force-stop or an update has killed the process by then
        const val COVER = "link.mccoy88f.zephyr.COVER"
    }
}
