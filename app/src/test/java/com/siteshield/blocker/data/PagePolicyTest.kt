package com.siteshield.blocker.data

import org.junit.Assert.*
import org.junit.Test

class PagePolicyTest {
    private val selected = setOf("Gaming", "Adult")
    private fun allowed(
        rules: List<BlockedSiteEntity> = emptyList(),
        schedules: List<ScheduleRuleEntity>? = null
    ) = pageCategoriesForVisit("news.example.com", selected, rules, schedules)

    @Test fun doNotOverrideLocalExceptions() {
        val site = BlockedSiteEntity(domain = "example.com", dailyLimitMinutes = 30)
        assertTrue(allowed(listOf(site)).isEmpty())
        assertTrue(allowed(listOf(site.copy(enabled = false))).isEmpty())
        assertEquals(selected, allowed(listOf(site.copy(includeSubdomains = false))))
        assertTrue(pageCategoriesForVisit("example.com", emptySet(), emptyList(), null).isEmpty())
    }

    @Test fun respectScheduleCoverage() {
        val active = ScheduleRuleEntity(name = "work", daysCsv = "1", startTime = "08:00", endTime = "16:00")
        assertTrue(allowed(schedules = emptyList()).isEmpty())
        assertEquals(selected, allowed(schedules = listOf(active)))
        assertEquals(setOf("Gaming"), allowed(schedules = listOf(active.copy(categoriesCsv = "Gaming,Video"))))
        assertTrue(allowed(schedules = listOf(active.copy(customDomainsCsv = "example.com"))).isEmpty())
    }

    @Test fun togglingOnePageCategoryPreservesTheOthers() {
        assertEquals(
            setOf("Gaming", "Adult"),
            pageCategoriesAfterToggle(setOf("Gaming"), "Adult", true)
        )
        assertEquals(
            setOf("Gaming"),
            pageCategoriesAfterToggle(setOf("Gaming", "Adult"), "Adult", false)
        )
    }

    @Test fun selectedAdultCategoryAppliesToAnUnlistedHost() {
        assertEquals(
            setOf("Adult"),
            pageCategoriesForVisit("unlisted.example", setOf("Adult"), emptyList(), null)
        )
    }
}
