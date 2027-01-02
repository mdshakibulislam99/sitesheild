package com.siteshield.blocker.accessibility

import java.io.InputStream

private fun String.hasAny(phrases: List<String>) = phrases.any { " $it " in " $this " }

internal data class PageSample(val title: String, val labels: List<String>, val clickable: Set<String>)

/** A neural score alone never authorizes blocking. */
internal class PageClassifier(private val open: (String) -> InputStream) : AutoCloseable {
    private var model: PageModel? = null
    private var unavailable = false

    private val separators = Regex("[^\\p{L}\\p{N}]+")
    private fun clean(value: String) = value.lowercase().replace(separators, " ").trim()

    private data class Profile(
        val category: String, val titles: String, val features: String, val actions: String
    ) {
        val headings = titles.split('|')
        val details = features.split('|')
        val controls = actions.split('|')
        fun matches(labels: List<String>, clickable: Set<String>): Boolean =
            labels.any { detail ->
                detail.hasAny(details) && labels.any { action ->
                    action != detail && !action.contains(detail) && !detail.contains(action) &&
                        action in clickable && action in controls
                }
            }
    }

    companion object {
        private val profiles = listOf(
            Profile("Gambling", "online casino|live casino|sports betting|online sportsbook|real money poker",
                "live roulette|blackjack tables|live odds|poker tables|horse racing odds|free spins|slot games|bet slip|deposit bonus",
                "place bet|place your bets|bet now|deposit now|claim bonus|play for real money|place wager"),
            Profile("Adult", "porn videos|adult videos|xxx videos|live sex cams|porn movies",
                "porn categories|xxx movies|explicit video clips|adult channels|live sex shows|hd porn|porn stars",
                "watch porn|play xxx video|watch full adult movie|start private show|join private show|watch adult videos"),
            Profile("Gaming", "online games|browser games|free arcade games",
                "multiplayer games|arcade games|racing games|puzzle games|adventure games|action games",
                "play now|start game|join game|play game"),
            Profile("Shopping", "online store|online shopping|shop online|shopping cart",
                "free shipping|in stock|product details|delivery options|select size|sale price|shipping options",
                "add to cart|buy now|proceed to checkout|add to bag"),
            Profile("Video", "stream movies|watch movies|tv shows online|watch series online",
                "popular movies|trending shows|full episodes|more like this|featured movies|new episodes",
                "play episode|watch now|start watching|play movie"),
            Profile("Short Video", "short videos|trending reels|viral shorts",
                "original sound|trending sounds|more reels|popular sounds|viral audio",
                "use this sound|next reel|next short|remix this reel"),
            Profile("Social", "social network|community feed|social feed",
                "friend requests|suggested friends|people you may know|mutual friends|suggested connections",
                "create post|add friend|share post|send friend request")
        )
        val categories = profiles.map { it.category }.toSet()
    }

    private val protectedContext = (
        "help|support|addiction|recovery|counseling|counselling|treatment|therapy|prevention|" +
        "health|medical|clinic|hospital|emergency|helpline|hotline|crisis|education|school|" +
        "university|research|study|news|report|article|wiki|review|guide|how to|tutorial|" +
        "explained|explains|warning|risks|scam|fraud|blocker|parental controls|safety|" +
        "pharmacy|prescription|medicine|library|lessons|course|classroom|legal|regulation|" +
        "documentation|developer|protection|protecting|avoid|quit|stop|prevent|parents|charity|" +
        "search results|inbox|messages|chat|sign in|log in|banking|patient portal|government"
    ).split('|')

    @Synchronized
    fun classify(page: PageSample): String? {
        if (unavailable) return null
        val title = clean(page.title)
        if (title.length !in 3..140 || title.none { it in 'a'..'z' }) return null
        val labels = page.labels.map(::clean).filter { it.isNotBlank() }.distinct()
        if (title.hasAny(protectedContext) || labels.any { it.hasAny(protectedContext) }) return null
        val short = labels.filter { it.length <= 80 && !title.contains(it) && !it.contains(title) }
        val clickable = page.clickable.map(::clean).toSet()
        val match = profiles.singleOrNull { it.matches(short, clickable) } ?: return null
        if (profiles.any { it != match && title.hasAny(it.headings) }) return null
        val hasHeading = title.hasAny(match.headings)
        // Common live scores and movie recommendations also appear on editorial pages.
        val required = if (!hasHeading || match.category in setOf("Gambling", "Video")) 2 else 1
        val details = short.filter { it.hasAny(match.details) }
        if (details.size < required || match.details.count { phrase ->
                details.any { " $phrase " in " $it " }
            } < required) return null
        if (!hasHeading && title.split(' ').distinct().size < 3) return null
        // Preserve document order. Never promote ad controls ahead of the page context.
        val ordered = (listOf(title) + labels).distinct()
        return try {
            val network = model ?: PageModel(open).also { model = it }
            val score = network.score(ordered.joinToString(" "), match.category)
            if (!(score >= 0.90)) return null
            // Unfamiliar headings require a separate semantic check without the commercial labels.
            if (!hasHeading && !(network.score(title, match.category) >= 0.90)) return null
            match.category
        } catch (_: Exception) {
            unavailable = true
            null
        } catch (_: LinkageError) {
            unavailable = true
            null
        }
    }

    @Synchronized
    override fun close() {
        unavailable = true
        model?.close()
        model = null
    }
}
