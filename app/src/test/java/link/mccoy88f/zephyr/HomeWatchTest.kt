package link.mccoy88f.zephyr

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeWatchTest {
    private val self = "link.mccoy88f.zephyr"
    private val amazon = "com.amazon.tv.launcher"
    private val home = "$amazon.ui.HomeActivity_vNext"
    private val settings = "com.amazon.tv.settings.v2"
    private val w = HomeWatch(self)

    @Test fun homeFromAnAppJumpsAtOnceAndOnce() {
        assertNull(w.opened("com.netflix.ninja", "Player", 1_000))
        assertEquals(0L, w.opened(amazon, home, 2_000))
        assertFalse(w.fromSelf)
        assertEquals(HomeWatch.KEEP, w.opened(amazon, "android.widget.FrameLayout", 2_001))
        assertEquals(HomeWatch.KEEP, w.opened(amazon, home, 2_200))
        assertEquals(0L, w.opened(amazon, home, 3_000))
    }

    @Test fun theOldLauncherCounts() =
        assertEquals(0L, w.opened("com.amazon.firelauncher", "com.amazon.firelauncher.Launcher", 1_000))

    @Test fun otherScreensOfTheLauncherAreLeftAlone() {
        assertNull(w.opened(amazon, "$amazon.ui.QuickSettingsActivity", 1_000))
        assertNull(w.opened(amazon, null, 2_000))
        assertNull(w.opened("com.google.android.apps.tv.launcherx", "Home", 3_000))
    }

    @Test fun homePressedInZephyrWaitsForSettingsThenJumps() {
        w.opened(self, "$self.MainActivity", 1_000)
        assertEquals(HomeWatch.SETTINGS_WAIT_MS, w.opened(amazon, home, 2_000))
        assertTrue(w.fromSelf)
        assertEquals(HomeWatch.KEEP, w.opened(amazon, home, 2_100))
        assertEquals(HomeWatch.KEEP, w.opened("com.android.systemui", "Panel", 2_200))
        w.jumped()
        assertEquals(HomeWatch.SETTINGS_WAIT_MS, w.opened(amazon, home, 3_000))
    }

    @Test fun settingsOnTopOfAmazonsHomeDropsTheJump() {
        w.opened(self, "$self.MainActivity", 1_000)
        assertEquals(HomeWatch.SETTINGS_WAIT_MS, w.opened(amazon, home, 2_000))
        assertNull(w.opened(settings, "Settings", 2_200))
    }

    @Test fun aLaunchFromZephyrWaitsForItsWindow() {
        w.opened(self, "$self.MainActivity", 1_000)
        w.launched(1_100)
        assertEquals(HomeWatch.LAUNCH_WAIT_MS - 100, w.opened(amazon, home, 1_200))
        assertNull(w.opened(settings, "Settings", 2_600))
    }

    @Test fun anOldLaunchDoesNotDelayHome() {
        w.launched(1_000)
        assertNull(w.opened("com.netflix.ninja", "Player", 1_400))
        assertEquals(0L, w.opened(amazon, home, 2_000))
    }
}
