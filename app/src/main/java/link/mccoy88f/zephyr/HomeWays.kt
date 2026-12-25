package link.mccoy88f.zephyr

import android.content.Context
import android.content.pm.PackageManager

/** The kinds of device the Home setup tells apart, by how each lets another app be the home screen. */
enum class HomeDevice {
    /** Fire OS keeps Amazon's home and its Home key; Zephyr TV can only cover it (see [HomeWatch]). */
    FIRE_TV,
    /** Google TV takes another home app's role but still opens its own launcher: only the Home service works. */
    GOOGLE_TV,
    /** Other Android TVs, boxes, phones and tablets: the home app can be chosen. */
    ANDROID,
}

/** The ways to make Home open Zephyr TV, the easiest first. */
enum class HomeWay {
    /** Android's own question: which app is the home screen. */
    ROLE,
    /** The Home service, switched on in the Accessibility settings. */
    SERVICE,
    /** Android 13+: "Allow restricted settings" in App info, for a switch that is greyed out. */
    RESTRICTED,
    /** ADB from this device to itself: only debugging has to be on (see [LocalAdb]). */
    ADB_HERE,
    /** ADB from a computer or a phone. */
    ADB_COMPUTER,
}

/** The ways worth trying on [device], in order. [canAsk]: Android can ask for the home app role. */
fun homeWays(device: HomeDevice, sdk: Int, canAsk: Boolean): List<HomeWay> = listOfNotNull(
    HomeWay.ROLE.takeIf { device == HomeDevice.ANDROID && canAsk },
    HomeWay.SERVICE,
    HomeWay.RESTRICTED.takeIf { sdk >= 33 },
    HomeWay.ADB_HERE,
    HomeWay.ADB_COMPUTER,
)

fun isFireTv(c: Context) = c.packageManager.hasSystemFeature("amazon.hardware.fire_tv")

fun homeDevice(c: Context): HomeDevice = when {
    isFireTv(c) -> HomeDevice.FIRE_TV
    googleTvLauncher(c) -> HomeDevice.GOOGLE_TV
    else -> HomeDevice.ANDROID
}

/** Google TV's launcher is there and not disabled. */
private fun googleTvLauncher(c: Context) = try {
    c.packageManager.getApplicationInfo(HomeOverride.GOOGLE_TV, 0).enabled
} catch (_: PackageManager.NameNotFoundException) {
    false
}
