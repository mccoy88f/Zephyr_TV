package link.mccoy88f.zephyr

import link.mccoy88f.zephyr.HomeWay.*
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeWaysTest {
    @Test fun fireTvNeverAsksForTheRole() =
        assertEquals(listOf(SERVICE, ADB_HERE, ADB_COMPUTER), homeWays(HomeDevice.FIRE_TV, 28, canAsk = true))

    @Test fun googleTvSkipsTheRoleAndHasRestrictedSettings() =
        assertEquals(listOf(SERVICE, RESTRICTED, ADB_HERE, ADB_COMPUTER), homeWays(HomeDevice.GOOGLE_TV, 34, canAsk = true))

    @Test fun otherDevicesStartFromTheRoleWhereAndroidCanAsk() {
        assertEquals(listOf(ROLE, SERVICE, ADB_HERE, ADB_COMPUTER), homeWays(HomeDevice.ANDROID, 30, canAsk = true))
        assertEquals(listOf(SERVICE, ADB_HERE, ADB_COMPUTER), homeWays(HomeDevice.ANDROID, 25, canAsk = false))
    }
}
