package com.siteshield.blocker.data

import org.junit.Assert.*
import org.junit.Test

class DomainCandidatesTest {
    @Test fun candidatesIncludeOnlyWholeLabelsAndWwwVariants() {
        val names = domainCandidates("www.M.Example.org")
        assertTrue(names.containsAll(listOf("www.m.example.org", "m.example.org",
            "example.org", "www.example.org", "org")))
        assertFalse("ample.org" in names)
        assertEquals(names.distinct(), names)
    }

    @Test fun candidatesCoverExistingMatcher() {
        for (host in listOf("example.com", "www.example.com", "m.example.com", "a.b.example.com")) {
            val candidates = domainCandidates(host)
            for (domain in listOf("example.com", "www.example.com", "b.example.com", "www.b.example.com", "m.example.com", "com")) {
                val rule = domain.removePrefix("www.")
                if (host == rule || host.removePrefix("www.") == rule || host.endsWith(".$rule")) {
                    assertTrue("$host should consider $domain", domain in candidates)
                }
            }
        }
    }
}
