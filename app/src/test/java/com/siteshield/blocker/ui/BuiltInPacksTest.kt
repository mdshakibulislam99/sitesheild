package com.siteshield.blocker.ui

import com.siteshield.blocker.data.*
import org.junit.Assert.*
import org.junit.Test

class BuiltInPacksTest {
    @Test fun everyPackCyclesWithActualSeedRules() {
        for (pack in BUILT_IN_PACKS) {
            val sites = DefaultSeedData.initialBlockedSites.associateBy { it.domain }.toMutableMap()
            val filters = DefaultSeedData.initialKeywords.associateBy { it.keyword }.toMutableMap()
            val domains = (pack.domains + sites.values.filter { it.category == pack.category }.map { it.domain }).distinct()
            for (on in listOf(true, false, true, false)) {
                val changes = packChanges(domains, pack.category, pack.keywords, sites, filters, on, 100L, false)
                changes.sites.forEach { sites[it.domain] = it }
                changes.keywords.forEach { filters[it.keyword] = it }
                val state = packState(domains, pack.keywords, sites, filters, 100L, false)
                assertEquals(pack.name, if (on) "On" else "Off", state.status)
                assertEquals(pack.name, on, state.canTurnOff)
                assertTrue(pack.name, domains.all { sites[it]?.enabled == on })
                assertTrue(pack.name, pack.keywords.all { filters[it]?.enabled == on })
            }
        }
    }

    @Test fun builtInPacksDoNotShareRules() {
        val domains = BUILT_IN_PACKS.flatMap { it.domains }
        val keywords = BUILT_IN_PACKS.flatMap { it.keywords }
        assertEquals(domains.size, domains.distinct().size)
        assertEquals(keywords.size, keywords.distinct().size)
    }
}
