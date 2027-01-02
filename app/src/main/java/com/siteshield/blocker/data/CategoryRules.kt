package com.siteshield.blocker.data

internal data class CategorySelection(
    val category: String,
    val domains: Set<String> = emptySet(),
    val apps: Map<String, String> = emptyMap(),
    val keywords: Set<String> = emptySet(),
    val ai: Boolean = false
) {
    val web get() = domains.isNotEmpty() || keywords.isNotEmpty() || ai
    val empty get() = !web && apps.isEmpty()
    val status get() = when {
        web && apps.isNotEmpty() -> "Both"
        apps.isNotEmpty() -> "Apps only"
        domains.isNotEmpty() -> "Websites"
        keywords.isNotEmpty() -> "Keywords"
        ai -> "AI only"
        else -> "Off"
    }

    fun statusBadge(totalDomains: Int): String {
        if (empty) return "Off"
        val partialDomains = totalDomains > 0 && domains.size in 1 until totalDomains
        val base = when {
            partialDomains && apps.isNotEmpty() ->
                "${domains.size}/$totalDomains sites · ${apps.size} app${if (apps.size == 1) "" else "s"}"
            partialDomains -> "${domains.size}/$totalDomains websites"
            domains.isNotEmpty() && apps.isNotEmpty() -> "Both"
            domains.isNotEmpty() -> "Websites"
            apps.isNotEmpty() -> "${apps.size} app${if (apps.size == 1) "" else "s"}"
            keywords.isNotEmpty() -> "${keywords.size} keyword${if (keywords.size == 1) "" else "s"}"
            else -> "AI only"
        }
        return if (ai && base != "AI only") "$base + AI" else base
    }

    fun matchesScope(websites: Boolean, mobile: Boolean) =
        web == websites && apps.isNotEmpty() == mobile && !empty

    val summary get() = listOf(domains.size to "website", apps.size to "app", keywords.size to "keyword")
        .joinToString(" · ") { (count, noun) -> "$count $noun" + if (count == 1) "" else "s" }

    fun reduces(old: CategorySelection) = !domains.containsAll(old.domains) ||
        !apps.keys.containsAll(old.apps.keys) || !keywords.containsAll(old.keywords) || (!ai && old.ai)
}

internal fun selectedRules(
    category: String, sites: List<BlockedSiteEntity>, apps: List<BlockedAppEntity>,
    keywords: List<BlockedKeywordEntity>, ai: Set<String>
) = CategorySelection(
    category,
    sites.filter { it.enabled && it.packOwner == category }.map { it.domain }.toSet(),
    apps.filter { it.enabled && it.packOwner == category }.associate { it.packageName to it.name },
    keywords.filter { it.enabled && it.packOwner == category }.map { it.keyword }.toSet(),
    category in ai
)

// A category owns only the rules it activated. Never adopt or pause a separate rule.
internal fun <T> categoryChanges(
    existing: List<T>, selected: Set<String>, category: String,
    key: (T) -> String, owner: (T) -> String?, enabled: (T) -> Boolean,
    create: (String) -> T, change: (T, Boolean) -> T
): List<T> {
    val rows = existing.associateBy(key)
    val candidates = selected + existing.filter { owner(it) == category }.map(key)
    return candidates.mapNotNull { name ->
        val old = rows[name]
        if (old != null && enabled(old) && owner(old) != category) return@mapNotNull null
        change(old ?: create(name), name in selected).takeUnless { it == old }
    }
}
