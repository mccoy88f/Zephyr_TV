package link.mccoy88f.zephyr

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SyncMergeTest {
    private fun e(at: Long, name: String = "x") = JSONObject().put("at", at).put("name", name)
    private fun merge(base: Map<String, JSONObject>, local: Map<String, JSONObject>, remote: Map<String, JSONObject>) =
        SyncMerge.merge(base, local, remote, SyncMerge::newer)

    @Test fun firstSyncIsTheUnion() {
        val out = merge(emptyMap(), mapOf("a" to e(1)), mapOf("b" to e(2)))
        assertEquals(setOf("a", "b"), out.keys)
    }

    @Test fun removedOnOneSideStaysRemoved() {
        val base = mapOf("a" to e(1), "b" to e(2))
        // "a" unmarked here, "b" unmarked on another TV: neither comes back.
        val out = merge(base, mapOf("b" to e(2)), mapOf("a" to e(1)))
        assertTrue(out.isEmpty())
    }

    @Test fun changedOnOneSideWins() {
        val base = mapOf("a" to e(1))
        assertEquals(5L, merge(base, mapOf("a" to e(1)), mapOf("a" to e(5))).getValue("a").getLong("at"))
        assertEquals(7L, merge(base, mapOf("a" to e(7)), mapOf("a" to e(1))).getValue("a").getLong("at"))
    }

    @Test fun changedOnBothSidesTheNewerWins() {
        val base = mapOf("a" to e(1))
        assertEquals(9L, merge(base, mapOf("a" to e(9)), mapOf("a" to e(4))).getValue("a").getLong("at"))
        assertEquals(9L, merge(base, mapOf("a" to e(4)), mapOf("a" to e(9))).getValue("a").getLong("at"))
    }

    @Test fun removedThereButChangedHereIsKept() {
        val base = mapOf("a" to e(1))
        assertEquals(setOf("a"), merge(base, mapOf("a" to e(3)), emptyMap()).keys)
    }

    @Test fun sameContentWhateverTheOrder() {
        val a = JSONObject("""{"x":1,"y":{"b":2,"a":"s"}}""")
        val b = JSONObject("""{"y":{"a":"s","b":2},"x":1}""")
        assertTrue(SyncMerge.same(a, b))
    }

    @Test fun settingsFirstSyncTakesTheAccounts() {
        val out = SyncMerge.merge(emptyMap(), mapOf("theme" to JSONObject().put("s", "light")), mapOf("theme" to JSONObject().put("s", "dark")), { _, r -> r })
        assertEquals("dark", out.getValue("theme").getString("s"))
    }

    @Test fun mergedConfigurationsJoinTheirLists() {
        val local = mapOf(
            K.ADDONS to JSONObject().put("s", "https://a/manifest.json\nhttps://b/manifest.json"),
            K.ADDONS_OFF to JSONObject().put("set", org.json.JSONArray(listOf("x"))),
            "theme" to JSONObject().put("s", "light"),
            "only_here" to JSONObject().put("b", true),
        )
        val remote = mapOf(
            K.ADDONS to JSONObject().put("s", "https://c/manifest.json\nhttps://a/manifest.json"),
            K.ADDONS_OFF to JSONObject().put("set", org.json.JSONArray(listOf("y"))),
            "theme" to JSONObject().put("s", "dark"),
        )
        val out = SyncMerge.mergeSettings(local, remote)
        assertEquals("https://c/manifest.json\nhttps://a/manifest.json\nhttps://b/manifest.json", out.getValue(K.ADDONS).getString("s"))
        assertEquals(2, out.getValue(K.ADDONS_OFF).getJSONArray("set").length())
        assertEquals("dark", out.getValue("theme").getString("s")) // the account's wins
        assertTrue(out.getValue("only_here").getBoolean("b")) // this TV's own stays
    }

    @Test fun extensionsPluginsAndTheir18PlusMarksAreSynced() {
        for (k in listOf(K.EXT_ORDER, K.EXT_OFF, K.EXT_ADULT, K.EXT_OPTIONS, K.EXT_SOURCES, K.NUVIO_REPOS, K.NUVIO_ADULT,
                K.NUVIO_OPTIONS, K.NUVIO_ORDER, K.ADULT_ADDONS)) assertTrue(k, k in Sync.KEYS)
        assertTrue(K.TORRENT !in Sync.KEYS) // in backups, each TV's own
    }

    @Test fun listsNewToBothSidesAreJoinedNotReplaced() {
        // Two TVs that kept their extensions to themselves until now: neither loses any, nor any 18+ mark.
        val local = mapOf(K.EXT_ORDER to JSONObject().put("s", "a\nb"), K.EXT_ADULT to JSONObject().put("set", org.json.JSONArray(listOf("b"))),
            "theme" to JSONObject().put("s", "light"))
        val remote = mapOf(K.EXT_ORDER to JSONObject().put("s", "c\na"), K.EXT_ADULT to JSONObject().put("set", org.json.JSONArray(listOf("c"))),
            "theme" to JSONObject().put("s", "dark"))
        val base = mapOf("theme" to JSONObject().put("s", "blue"))
        val out = SyncMerge.merge(base, local, remote, { l, _ -> l }, SyncMerge::join)
        assertEquals("c\na\nb", out.getValue(K.EXT_ORDER).getString("s"))
        assertEquals(2, out.getValue(K.EXT_ADULT).getJSONArray("set").length())
        assertEquals("light", out.getValue("theme").getString("s")) // not a list: as before
    }

    @Test fun anExtensionRemovedElsewhereGoesHereToo() {
        val base = mapOf(K.EXT_ORDER to JSONObject().put("s", "a\nb"))
        val out = SyncMerge.merge(base, base, mapOf(K.EXT_ORDER to JSONObject().put("s", "a")), { l, _ -> l }, SyncMerge::join)
        assertEquals("a", out.getValue(K.EXT_ORDER).getString("s"))
    }
}
