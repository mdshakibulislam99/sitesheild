package com.siteshield.blocker.accessibility

import org.junit.Assert.assertNull
import org.junit.Test

class PageSafetyTest {
    private val classifier = PageClassifier { java.io.File("src/main/assets/page_ai", it).inputStream() }
    @org.junit.After fun close() = classifier.close()

    @Test fun sensitiveContextOverridesStrongCommercialSignals() {
        val scenarios = listOf(
            listOf("Online store", "In stock", "Add to cart"),
            listOf("Sports betting", "Live odds", "Bet slip", "Place bet"),
            listOf("Watch movies", "Popular movies", "Trending shows", "Watch now"),
            listOf("Community feed", "Suggested friends", "Create post"),
            listOf("Trending reels", "More reels", "Next reel"),
            listOf("Free online games", "Racing games", "Play now"),
            listOf("Free adult videos", "HD porn", "Watch full adult movie")
        )
        val contexts = listOf("University resources", "School portal", "Health information", "Clinic hours",
            "Emergency response", "Hospital directory", "Addiction counseling", "Recovery program",
            "News desk", "Government services", "Online banking", "Patient portal", "Medical records",
            "Research results", "Search results", "Privacy protection", "Legal information", "Public library",
            "Customer support", "Developer documentation", "Fraud warning", "Sign in", "Parental controls",
            "Safety tips", "Pharmacy services")
        for (scenario in scenarios) for (context in contexts) {
            val sample = PageSample(scenario.first(), scenario.drop(1), setOf(scenario.last()))
            assertNull(context, classifier.classify(sample.copy(labels = sample.labels + context)))
            assertNull(context, classifier.classify(sample.copy(title = context + " " + sample.title)))
        }
    }
}
