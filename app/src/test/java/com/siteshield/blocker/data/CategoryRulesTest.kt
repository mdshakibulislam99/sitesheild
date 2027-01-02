package com.siteshield.blocker.data

import com.siteshield.blocker.ui.categoryLocked
import com.siteshield.blocker.ui.categoryPackages
import org.junit.Assert.*
import org.junit.Test

class CategoryRulesTest {
    private val group = "Social"
    private val domain = BlockedSiteEntity(domain = "example.org", packOwner = group)
    private val manual = BlockedAppEntity(name = "Instagram", packageName = "com.instagram.android")
    private val word = BlockedKeywordEntity(keyword = "custom")

    @Test fun independentRulesStayIndependent() {
        val state = selectedRules(group, listOf(domain), listOf(manual), listOf(word), emptySet())
        assertEquals("Websites", state.status)
        assertFalse(state.ai)
        assertTrue(state.apps.isEmpty())
        assertTrue(state.keywords.isEmpty())
    }

    @Test fun onlyOwnerCanRemoveRules() {
        val owned = word.copy(keyword = "mine", packOwner = group)
        val another = word.copy(keyword = "other", packOwner = "Video")
        fun change(selected: Set<String>) = categoryChanges(listOf(word, owned, another), selected, group,
            { it.keyword }, { it.packOwner }, { it.enabled }, { BlockedKeywordEntity(keyword = it) }
        ) { row, on -> row.copy(enabled = on, packOwner = group.takeIf { on }) }
        assertEquals(listOf(owned.copy(enabled = false, packOwner = null)), change(emptySet()))
        assertEquals("new", change(setOf("mine", "other", "custom", "new")).single().keyword)
    }

    @Test fun scopeChangeAndAiRemovalNeedVerification() {
        val both = CategorySelection(group, setOf(domain.domain), mapOf("pkg" to "Name"), ai = true)
        assertEquals("Both", both.status)
        assertTrue(both.copy(ai = false).reduces(both))
        assertTrue(both.copy(apps = emptyMap()).reduces(both))
        assertTrue(both.copy(domains = emptySet()).reduces(both))
        assertFalse(both.reduces(CategorySelection(group)))
        assertEquals("AI only", CategorySelection(group, ai = true).status)
        assertEquals("Keywords", CategorySelection(group, keywords = setOf("filter")).status)
    }

    @Test fun scopeRequiresMatchingSelections() {
        val webOnly = CategorySelection(group, domains = setOf("example.org"))
        assertFalse(webOnly.matchesScope(true, true))
        assertTrue(webOnly.matchesScope(true, false))
        assertFalse(CategorySelection(group).matchesScope(false, false))
        val appOnly = CategorySelection(group, apps = mapOf("pkg" to "App"))
        assertTrue(appOnly.matchesScope(false, true))
        assertFalse(appOnly.matchesScope(true, true))
        assertTrue(appOnly.copy(ai = true).matchesScope(true, true))
        assertTrue(appOnly.summary.contains("1 app ·"))
    }

    @Test fun unrelatedAppsAreNotSuggested() {
        assertTrue(manual.packageName in categoryPackages.getValue(group))
        assertFalse(manual.packageName in categoryPackages.getValue("Short Video"))
        assertFalse("com.google.android.youtube" in categoryPackages.getValue("Short Video"))
        assertTrue(categoryPackages["Adult"].isNullOrEmpty())
    }

    @Test fun categoryLockCoversAppsAndKeywordsUntilExpiry() {
        fun locked(now: Long, force: Boolean = false) = categoryLocked(group, emptyList(),
            listOf(manual.copy(packOwner = group, hardBlockUntilMs = 5)),
            listOf(word.copy(packOwner = group, hardBlockUntilMs = 10, forceLocked = true)), now, force)
        assertTrue(locked(4))
        assertTrue(locked(6))
        assertFalse(locked(10))
        assertTrue(locked(11, true))
    }

    @Test fun partialStatusBadgeFormatsCountsClearly() {
        val allDomains = (1..16).map { "site$it.com" }.toSet()
        val partialDomains = allDomains.take(12).toSet()
        assertEquals("Off", CategorySelection(group).statusBadge(16))
        assertEquals("12/16 websites", CategorySelection(group, domains = partialDomains).statusBadge(16))
        assertEquals("12/16 websites + AI", CategorySelection(group, domains = partialDomains, ai = true).statusBadge(16))
        assertEquals("12/16 sites · 2 apps", CategorySelection(
            group, domains = partialDomains, apps = mapOf("a" to "A", "b" to "B")
        ).statusBadge(16))
        assertEquals("Websites", CategorySelection(group, domains = allDomains).statusBadge(16))
        assertEquals("Both + AI", CategorySelection(
            group, domains = allDomains, apps = mapOf("a" to "A"), ai = true
        ).statusBadge(16))
    }
}
