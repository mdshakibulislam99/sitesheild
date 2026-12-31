package com.siteshield.blocker.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class BlockedScreenStateTest {
    @Test
    fun describesEveryBlockSourceWithoutExposingKeywordDetails() {
        assertEquals(
            "This website is blocked according to your focus rules.",
            blockedScreenCopy(BlockedItemKind.WEBSITE, false, false).description
        )
        assertEquals(
            "This page matches a keyword blocked by your focus rules.",
            blockedScreenCopy(BlockedItemKind.KEYWORD, false, false).description
        )
        assertEquals(
            "This app is blocked according to your focus rules.",
            blockedScreenCopy(BlockedItemKind.APP, false, false).description
        )
    }

    @Test
    fun showsPermanentOrTemporaryStatusInsteadOfADeadline() {
        assertEquals(
            "Permanently blocked",
            blockedScreenCopy(BlockedItemKind.WEBSITE, true, true).status
        )
        assertEquals(
            "Temporarily blocked",
            blockedScreenCopy(BlockedItemKind.APP, false, true).status
        )
    }

    @Test
    fun forceLockedItemsArePermanentOnlyAfterAnyTimedHardBlockEnds() {
        assertEquals(true, isPermanentlyForceBlocked(true, 0L, 10L))
        assertEquals(false, isPermanentlyForceBlocked(true, 11L, 10L))
        assertEquals(false, isPermanentlyForceBlocked(false, 0L, 10L))
    }

    @Test fun onlyTheMatchedItemControlsItsCountdown() {
        for (kind in listOf(BlockedItemKind.APP, BlockedItemKind.WEBSITE, BlockedItemKind.KEYWORD)) {
            assertEquals(200L, blockDeadline(kind, false, 200, 900, 100))
            assertEquals(0L, blockDeadline(kind, false, 200, 900, 200))
            assertEquals(0L, blockDeadline(kind, false, 0, 900, 100))
            assertEquals(0L, blockDeadline(kind, true, 200, 900, 100))
        }
        assertEquals(900L, blockDeadline(BlockedItemKind.FORCE_MODE, false, 200, 900, 100))
    }
}
