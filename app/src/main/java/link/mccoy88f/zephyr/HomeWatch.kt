package link.mccoy88f.zephyr

/**
 * On a Fire TV, decides for each window that opens whether Zephyr TV should cover Amazon's home screen. Fire OS never
 * hands the Home key to an accessibility service, so there this is the only way Home reaches Zephyr TV. Kept free of
 * Android classes so it can be tested off the TV. From Plume's HomeWatch, its Fire TV part.
 */
class HomeWatch(private val self: String) {
    private var settingsMayFollow = false
    private var lastJump = -JUMP_GAP_MS
    private var waiting = false
    private var launchedAt = -LAUNCH_WAIT_MS
    private var last: String? = null

    /** Amazon's home opened over Zephyr TV itself: Home pressed there, not Back out of an app. */
    var fromSelf = false
        private set

    /**
     * Zephyr TV just started an activity. Amazon's home can show before that activity does (Settings does this), and a
     * slow TV can take more than a second to open it. Until a window opens, Amazon's home is not a Home press.
     */
    fun launched(now: Long) { launchedAt = now }

    /** [KEEP]: leave any jump still waiting. Null: drop it. Otherwise: go home after this many ms. */
    fun opened(pkg: String, cls: String?, now: Long): Long? {
        // Android can report the bare frame of Amazon's home just after the home itself: the same window, not a new one.
        if (pkg in AMAZON && cls == "android.widget.FrameLayout" && now - lastJump < JUMP_GAP_MS) return KEEP
        val home = isHome(pkg, cls)
        // System windows don't show that the user left Home; a different app's does.
        if (waiting && (home || pkg == self || pkg == "android" || pkg == "com.android.systemui")) return KEEP
        waiting = false
        if (!home) {
            if (pkg != self) launchedAt = -LAUNCH_WAIT_MS // what Zephyr TV started is on screen
            // Fire OS shows its home on the way into (and out of) Amazon's Settings, then Settings on top.
            settingsMayFollow = pkg == self || pkg.startsWith(AMAZON_SETTINGS)
            last = pkg
            return null
        }
        if (now - lastJump < JUMP_GAP_MS) return KEEP // one Home press sends several of these
        lastJump = now
        fromSelf = last == self
        val sinceLaunch = now - launchedAt
        launchedAt = -LAUNCH_WAIT_MS
        // Wait for the window Zephyr TV started; jump only if none opens (the launch failed or opened nothing).
        if (sinceLaunch in 0 until LAUNCH_WAIT_MS) { waiting = true; return LAUNCH_WAIT_MS - sinceLaunch }
        if (!settingsMayFollow) return 0
        waiting = true
        return SETTINGS_WAIT_MS
    }

    fun jumped() { waiting = false }

    // Only the home screen itself: search, the store and quick settings are other windows of the same launcher.
    private fun isHome(pkg: String, cls: String?) = when (pkg) {
        AMAZON[0] -> cls?.startsWith("$pkg.ui.HomeActivity") == true // HomeActivity_vNext on current builds
        AMAZON[1] -> cls == "$pkg.Launcher"
        else -> false
    }

    companion object {
        private val AMAZON = listOf("com.amazon.tv.launcher", "com.amazon.firelauncher") // the second on older Fire OS
        private const val AMAZON_SETTINGS = "com.amazon.tv.settings"
        private const val JUMP_GAP_MS = 600L
        const val SETTINGS_WAIT_MS = 550L
        const val LAUNCH_WAIT_MS = 3_000L
        const val KEEP = -1L
    }
}
