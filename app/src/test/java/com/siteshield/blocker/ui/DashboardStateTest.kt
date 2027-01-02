package com.siteshield.blocker.ui

import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.DnsLogEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardStateTest {
    @Test fun offlineDetectionShowsItsCategory() {
        val log = DnsLogEntity(domain = "example.org", blocked = true, matchedRule = "Page category · Gaming")
        assertEquals("Gaming", log.asRecentBlock(emptyList(), emptyList()).category)
    }

    @Test fun eachGuardContributesToTheProtectionLabel() {
        assertEquals(ProtectionStatus.Paused, protectionStatus(false, false))
        assertEquals(ProtectionStatus.Partial, protectionStatus(false, true))
        assertEquals(ProtectionStatus.Partial, protectionStatus(true, false))
        assertEquals(ProtectionStatus.Protected, protectionStatus(true, true))
    }

    @Test fun builtInPackSitesAreGroupedAndDoNotAppearInTheIndividualList() {
        val groupedSites = BUILT_IN_PACKS.flatMap { pack ->
            listOfNotNull(
                pack.domains.firstOrNull()?.let { BlockedSiteEntity(domain = it, category = "Custom") },
                BlockedSiteEntity(domain = "${pack.id}.custom.example", category = pack.category)
            )
        }
        val customSite = BlockedSiteEntity(domain = "custom.example", category = "Custom")

        assertEquals(listOf(customSite), individualBlockedSites(groupedSites + customSite))
    }

    @Test fun countdownShowsTheLastFractionOfASecondAndStopsAtZero() {
        assertEquals("02:00:00", focusCountdown(7_200_000))
        assertEquals("00:12:00", focusCountdown(719_990))
        assertEquals("00:00:01", focusCountdown(1))
        assertEquals("00:00:00", focusCountdown(0))
        assertEquals("00:00:00", focusCountdown(-1_000))
    }

    @Test fun subdomainUsesParentRuleCategoryAndRetainsTheVisitedHost() {
        val log = DnsLogEntity(domain = "m.example.org", blocked = true, matchedRule = "example.org", timestamp = 5)
        val sites = listOf(BlockedSiteEntity(domain = "example.org", category = "News"))
        assertEquals(RecentBlock("m.example.org", "News", 5), log.asRecentBlock(sites, emptyList()))
        assertEquals("Blocked", log.asRecentBlock(emptyList(), emptyList()).category)
    }

    @Test fun keywordBlockDoesNotExposeTheKeywordOrUseASiteCategory() {
        val log = DnsLogEntity(domain = "example.org", blocked = true, matchedRule = "keyword:test", timestamp = 7)
        val sites = listOf(BlockedSiteEntity(domain = "example.org", category = "News"))
        assertEquals(RecentBlock("example.org", "Keyword", 7), log.asRecentBlock(sites, emptyList()))
    }

    @Test fun appBlockUsesTheAppNameAndCategory() {
        val log = DnsLogEntity(domain = "org.example", blocked = true, matchedRule = "Example", timestamp = 9)
        val apps = listOf(BlockedAppEntity(packageName = "org.example", name = "Example", category = "Video"))
        assertEquals(RecentBlock("Example", "Video", 9), log.asRecentBlock(emptyList(), apps))
    }

    @Test fun hardBlocksAppearInExpiryOrderAndDisappearIndividually() {
        val sites = listOf(
            BlockedSiteEntity(domain = "ordinary.org"),
            BlockedSiteEntity(domain = "pack.org", category = "Social", hardBlockUntilMs = 300)
        )
        val apps = listOf(BlockedAppEntity(name = "Example", packageName = "org.example", hardBlockUntilMs = 200))
        val locks = timedHardBlocks(sites, apps)
        val website = ActiveLock("pack.org", "Website", 300)
        assertEquals(listOf(ActiveLock("Example", "App", 200), website), locks.activeAt(199))
        assertEquals(listOf(website), locks.activeAt(200))
        assertEquals(emptyList<ActiveLock>(), locks.activeAt(300))
        assertEquals(listOf(website), timedHardBlocks(sites, emptyList()).activeAt(199))
    }
}
