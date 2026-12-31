package com.siteshield.blocker.admin

import com.siteshield.blocker.accessibility.BrowserAccessibilityService
import com.siteshield.blocker.data.ForceModePrefs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ForceModeAndTamperTest {

    @Test
    fun `force mode deadline clamps to 30 days max`() {
        val now = 1_700_000_000_000L
        val maxDeadline = now + ForceModePrefs.MAX_LOCK_DURATION_MS

        // Requesting 60 days should clamp to 30 days
        val clamped = ForceModePrefs.computeClampedDeadlineMs(
            nowWallMs = now,
            currentEndsAtMs = 0L,
            durationMinutes = 60L * 1440L
        )
        assertEquals(maxDeadline, clamped)
    }

    @Test
    fun `force mode extend only increases up to 30 day ceiling`() {
        val now = 1_700_000_000_000L
        val tenDays = 10L * 24L * 60L * 60L * 1000L
        val currentEndsAt = now + tenDays

        // Extending by 25 days from 10 days remaining caps at 30 days from now
        val extended = ForceModePrefs.computeClampedDeadlineMs(
            nowWallMs = now,
            currentEndsAtMs = currentEndsAt,
            durationMinutes = 25L * 1440L
        )
        assertEquals(now + ForceModePrefs.MAX_LOCK_DURATION_MS, extended)

        // Extending by 5 days from 10 days remaining gives 15 days
        val normalExtend = ForceModePrefs.computeClampedDeadlineMs(
            nowWallMs = now,
            currentEndsAtMs = currentEndsAt,
            durationMinutes = 5L * 1440L
        )
        assertEquals(now + 15L * 24L * 60L * 60L * 1000L, normalExtend)
    }

    @Test
    fun `expiry reminder schedules 2 days before end when remaining exceeds 2 days`() {
        val lead = LockExpiryReminderWorker.REMINDER_LEAD_MS
        val fiveDays = 5L * 24L * 60L * 60L * 1000L
        val twoDays = 2L * 24L * 60L * 60L * 1000L

        assertEquals(fiveDays - lead, ForceModePrefs.computeReminderDelayMs(fiveDays, lead))
        assertNull(ForceModePrefs.computeReminderDelayMs(twoDays, lead))
        assertNull(ForceModePrefs.computeReminderDelayMs(60_000L, lead))
    }

    @Test
    fun `tamper detector matches SiteShield device admin and uninstall screens`() {
        assertTrue(
            BrowserAccessibilityService.isSiteShieldTamperText(
                listOf("Device admin app", "SiteShield", "Deactivate this admin app")
            )
        )
        assertTrue(
            BrowserAccessibilityService.isSiteShieldTamperText(
                listOf("App info", "SiteShield", "Uninstall", "Force stop")
            )
        )
        assertTrue(
            BrowserAccessibilityService.isSiteShieldTamperText(
                listOf("SiteShield", "Desactivar administrador")
            )
        )
    }

    @Test
    fun `tamper detector ignores general settings and unrelated apps`() {
        assertFalse(
            BrowserAccessibilityService.isSiteShieldTamperText(
                listOf("Network & internet", "Wi-Fi", "Connected")
            )
        )
        assertFalse(
            BrowserAccessibilityService.isSiteShieldTamperText(
                listOf("App info", "Instagram", "Uninstall", "Force stop")
            )
        )
        assertFalse(
            BrowserAccessibilityService.isSiteShieldTamperText(
                listOf("SiteShield", "Notifications", "Permissions")
            )
        )
    }
}
