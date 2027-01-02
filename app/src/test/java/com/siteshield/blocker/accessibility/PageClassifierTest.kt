package com.siteshield.blocker.accessibility

import org.junit.Assert.*
import org.junit.Test

class PageClassifierTest {
    private val classifier = PageClassifier { java.io.File("src/main/assets/page_ai", it).inputStream() }
    @org.junit.After fun close() = classifier.close()

    private fun classify(title: String, vararg labels: String) =
        classifier.classify(PageSample(title, labels.toList(), labels.toSet()))

    @Test fun unavailableModelNeverFallsBackToAutomaticKeywordBlocking() {
        val failed = PageClassifier { throw java.io.IOException("absent") }
        assertNull(failed.classify(PageSample("Online store", listOf("In stock", "Add to cart"), setOf("Add to cart"))))
    }

    @Test fun transformerHandlesUnlistedHeadingsAndRejectsIrrelevantTitles() {
        val labels = listOf("In stock", "Select size", "Add to cart")
        val page = PageSample("Winter clothing boutique", labels, setOf("Add to cart"))
        assertEquals("Shopping", classifier.classify(page))
        assertNull(classifier.classify(page.copy(title = "Today's weather forecast")))
        assertNull(classifier.classify(page.copy(title = "Local school winter clothing boutique")))
    }

    @Test fun independentEvidenceForEachCategory() {
        assertEquals("Gambling", classify("Live Casino", "Live Roulette", "Deposit now", "Blackjack tables"))
        assertEquals("Adult", classify("Free adult videos", "HD porn", "Watch full adult movie"))
        assertEquals("Social", classify("Community feed", "Suggested friends", "Create post"))
        assertEquals("Video", classify("Watch movies", "Popular movies", "Trending shows", "Watch now"))
        assertEquals("Short Video", classify("Trending reels", "More reels", "Next reel"))
        assertEquals("Gaming", classify("Free online games", "Racing games", "Play now"))
        assertEquals("Shopping", classify("Online store", "In stock", "Add to cart"))
    }

    @Test fun wordsRepetitionOrSingleAdCannotBlock() {
        assertNull(classify("Watch movies", "Popular movies", "Watch now"))
        assertNull(classify("Sports betting", "Live odds", "Place bet"))
        assertNull(classify("Casino", "Casino", "Casino"))
        assertNull(classify("Online casino", "Free spins", "Free spins", "FREE SPINS!"))
        assertNull(classify("Online casino", "Free spins claim bonus", "Sign up"))
        assertNull(classify("Weather today", "Live casino", "Live roulette", "Deposit now"))
        assertNull(classify("Adult videos", "Watch porn", "Watch porn"))
        assertNull(classify("Online casino", "Free spins", "Reclaim bonus"))
        assertNull(classify("Live casino", "Live roulette", "No deposit now required", "Blackjack tables"))
    }

    @Test fun sensitiveOrAmbiguousPagesStayOpen() {
        for (context in listOf("Gambling addiction recovery", "School resources", "News",
                "Patient portal", "How to play", "Research", "Search results", "Sign in")) {
            assertNull(classify("Sports betting", "Live odds", "Place bet", context))
        }
        assertNull(classify("Sports betting", "Live odds", "Place bet", "Statistics probability mathematics course"))
        assertNull(classify("Online store", "Free shipping", "Add to cart", "Medicine prescription pharmacy supplies"))
        assertNull(classify("Live casino online games", "Live roulette", "Deposit now", "Arcade games", "Play now"))
    }

    @Test fun sameTitleAndHostDoNotReuseOldDecision() {
        val cache = PageCache(classifier)
        val first = PageSample("Sports betting", listOf("Live odds", "Bet slip", "Place bet"), setOf("Place bet"))
        assertEquals("Gambling", cache.classify(first, 1000))
        assertNull(cache.classify(first.copy(clickable = emptySet()), 1005))
        assertNull(cache.classify(first.copy(labels = first.labels + "Recovery"), 1010))
        assertNull(cache.classify(first.copy(labels = emptyList()), 1020))
    }

    @Test fun skipPrivateAndUncertainLocations() {
        assertTrue(eligibleAddress("example.com/films", "example.com"))
        assertFalse(eligibleAddress("https://mail.example.com", "mail.example.com"))
        assertFalse(eligibleAddress("example.com/search?q=casino", "example.com"))
        assertFalse(eligibleAddress("https://example.com@other.com", "example.com"))
        assertFalse(eligibleAddress("web.whatsapp.com", "web.whatsapp.com"))
        assertFalse(eligibleAddress("example.gov.uk", "example.gov.uk"))
        assertFalse(eligibleAddress("example.edu", "example.edu"))
        assertFalse(eligibleAddress("example.com is typed text", "example.com"))
    }
}
