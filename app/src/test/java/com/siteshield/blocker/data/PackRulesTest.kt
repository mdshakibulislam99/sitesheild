package com.siteshield.blocker.data

import org.junit.Assert.*
import org.junit.Test

class PackRulesTest {
    private val domains = listOf("one.test", "two.test")
    private val names = listOf("example")
    private val sites = mutableMapOf<String, BlockedSiteEntity>()
    private val keywords = mutableMapOf<String, BlockedKeywordEntity>()
    private var now = 100L
    private var force = false
    private fun state() = packState(domains, names, sites, keywords, now, force)

    private fun change(enable: Boolean, until: Long? = null): PackChanges {
        val changes = packChanges(domains, "Gaming", names, sites, keywords, enable, now, force, until)
        changes.sites.forEach { sites[it.domain] = it }
        changes.keywords.forEach { keywords[it.keyword] = it }
        return changes
    }

    @Test fun turnOffAfterHardBlockExpires() {
        change(true, 200L)
        assertEquals("Locked", state().status)
        assertFalse(state().canTurnOff)
        change(false)
        assertTrue(state().allOn)
        now = 200L
        assertTrue(state().canTurnOff)
        assertTrue(sites.getValue("one.test").canPause(now, force))
        change(false)
        assertEquals("Off", state().status)
        assertFalse(keywords.getValue("example").enabled)
    }

    @Test fun repeatedCyclesReactivateExistingPausedKeywordsWithoutLosingHistory() {
        keywords["example"] = BlockedKeywordEntity(id = 4, keyword = "example", enabled = false, matchedHits = 8)
        repeat(3) {
            change(true)
            assertEquals("On", state().status)
            assertTrue(change(true).keywords.isEmpty())
            assertEquals(8, keywords.getValue("example").matchedHits)
            assertEquals(4L, keywords.getValue("example").id)
            change(false)
            assertEquals("Off", state().status)
        }
    }

    @Test fun partialPackCanBeTurnedOffEvenWhenOnlyAKeywordRemains() {
        keywords["example"] = BlockedKeywordEntity(keyword = "example")
        assertEquals("1 of 3", state().status)
        assertFalse(state().isOff)
        assertTrue(state().canTurnOff)
        change(false)
        assertEquals("Off", state().status)
        assertTrue(state().isOff)
    }

    @Test fun activeTimersRemainImmutableAndUnlockedSitesCanStillPause() {
        sites["one.test"] = BlockedSiteEntity(domain = "one.test", hardBlockUntilMs = 300)
        change(true)
        assertTrue(state().canTurnOff)
        change(false)
        assertEquals(1, state().enabled)
        assertFalse(state().canTurnOff)
        change(true, 500L)
        assertEquals(300L, sites.getValue("one.test").hardBlockUntilMs)
        assertEquals(500L, sites.getValue("two.test").hardBlockUntilMs)
        assertEquals(300L, state().hardUntil)
    }

    @Test fun forceProtectionOnlyAppliesToMarkedRulesWhileActive() {
        change(true, 200L)
        now = 201L
        force = true
        assertFalse(state().canTurnOff)
        change(false)
        assertTrue(state().allOn)
        sites["two.test"] = BlockedSiteEntity(domain = "two.test")
        change(false)
        assertEquals(2, state().enabled)
        assertTrue(keywords.getValue("example").enabled)
        force = false
        change(false)
        assertEquals("Off", state().status)
    }

    @Test fun preserveLimitsAndUnrelatedRules() {
        val original = BlockedSiteEntity(id = 6, domain = "one.test", dailyLimitMinutes = 9, usedMinutesToday = 4)
        sites["one.test"] = original
        sites["other.test"] = original.copy(domain = "other.test")
        change(false)
        assertTrue(sites.getValue("other.test").enabled)
        change(true)
        assertEquals(original, sites["one.test"])
    }

    @Test fun scheduleGapDoesNotLeakUnrelatedLocksOrKeywords() {
        change(true, 200L)
        val candidates = sites.values.toList()
        assertNull(activeHardRule("someone.test", candidates, now))
        assertEquals("one.test", activeHardRule("sub.one.test", candidates, now)?.domain)
        assertNull(activeHardRule("one.test", candidates, 200L))
        assertFalse(keywordChecksActive(true, false, emptyList()))
        assertTrue(keywordChecksActive(true, true, emptyList()))
        assertTrue(keywordChecksActive(false, false, emptyList()))
    }
}
