package com.siteshield.blocker.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BlockedScreenRequestTest {
    @Test
    fun activityStartingPreventsTheDelayedFallback() {
        val requestId = BlockedScreenRequest.begin()

        assertTrue(BlockedScreenRequest.activityStarted(requestId))
        assertFalse(BlockedScreenRequest.shouldShowFallback(requestId))
    }

    @Test
    fun dismissingFallbackPreventsItFromReappearing() {
        val requestId = BlockedScreenRequest.begin()

        assertTrue(BlockedScreenRequest.shouldShowFallback(requestId))
        BlockedScreenRequest.dismiss(requestId)

        assertFalse(BlockedScreenRequest.shouldShowFallback(requestId))
        assertFalse(BlockedScreenRequest.activityStarted(requestId))
    }
}
