package com.siteshield.blocker.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BlockScreenDismissalTest {
    @Test
    fun suppressesTheCurrentSourceUntilForegroundLeavesIt() {
        BlockScreenDismissal.returningToSource("blocked.browser", "siteshield")

        assertTrue(BlockScreenDismissal.shouldSuppress("blocked.browser", "siteshield"))
        assertFalse(BlockScreenDismissal.shouldSuppress("siteshield", "siteshield"))
        assertTrue(BlockScreenDismissal.shouldSuppress("blocked.browser", "siteshield"))
        assertFalse(BlockScreenDismissal.shouldSuppress("launcher", "siteshield"))
        assertFalse(BlockScreenDismissal.shouldSuppress("blocked.browser", "siteshield"))
    }

}
