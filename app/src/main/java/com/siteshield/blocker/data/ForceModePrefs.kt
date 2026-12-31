package com.siteshield.blocker.data

import android.content.Context
import android.os.SystemClock
import android.provider.Settings

object ForceModePrefs {
    const val MAX_LOCK_DAYS = 30
    const val MAX_LOCK_MINUTES = MAX_LOCK_DAYS * 1440
    const val MAX_LOCK_DURATION_MS = MAX_LOCK_DAYS.toLong() * 24L * 60L * 60L * 1000L

    private const val PREFS_NAME = "siteshield_force_mode"
    private const val KEY_ENDS_AT_WALL = "ends_at_wall"
    private const val KEY_MIN_BOOT_ELAPSED_TARGET = "min_boot_elapsed_target"
    private const val KEY_FORCE_BOOT_COUNT = "force_boot_count"
    private const val KEY_HARD_BLOCK_ENDS_AT_WALL = "hard_block_ends_at_wall"
    private const val KEY_HARD_BLOCK_MONO_TARGET = "hard_block_mono_target"
    private const val KEY_HARD_BLOCK_BOOT_COUNT = "hard_block_boot_count"
    private const val KEY_RECOVERY_NOTE = "recovery_note"

    private fun getBootCount(context: Context): Int = try {
        Settings.Global.getInt(context.contentResolver, Settings.Global.BOOT_COUNT, -1)
    } catch (_: Exception) {
        -1
    }

    /**
     * Re-anchors monotonic targets after a device reboot so elapsedRealtime() reset to 0
     * never inflates remaining lock durations, while preserving same-boot clock-tamper defense.
     */
    fun reconcileAfterBoot(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val currentBoot = getBootCount(context)
        val nowWall = System.currentTimeMillis()
        val nowMono = SystemClock.elapsedRealtime()
        val editor = prefs.edit()
        var changed = false

        val forceSavedBoot = prefs.getInt(KEY_FORCE_BOOT_COUNT, -1)
        val forceEndsAt = prefs.getLong(KEY_ENDS_AT_WALL, 0L)
        if (forceEndsAt > 0L && forceSavedBoot != currentBoot) {
            val remaining = (forceEndsAt - nowWall).coerceAtLeast(0L)
            editor.putLong(KEY_MIN_BOOT_ELAPSED_TARGET, if (remaining > 0L) nowMono + remaining else 0L)
            editor.putInt(KEY_FORCE_BOOT_COUNT, currentBoot)
            changed = true
        }

        val hardSavedBoot = prefs.getInt(KEY_HARD_BLOCK_BOOT_COUNT, -1)
        val hardEndsAt = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L)
        if (hardEndsAt > 0L && hardSavedBoot != currentBoot) {
            val remaining = (hardEndsAt - nowWall).coerceAtLeast(0L)
            editor.putLong(KEY_HARD_BLOCK_MONO_TARGET, if (remaining > 0L) nowMono + remaining else 0L)
            editor.putInt(KEY_HARD_BLOCK_BOOT_COUNT, currentBoot)
            changed = true
        }

        if (changed) editor.apply()
    }

    /**
     * Computes the new lock deadline in epoch millis, never shortening an existing deadline
     * and clamping to [MAX_LOCK_DURATION_MS] (30 days) from [nowWallMs].
     */
    internal fun computeClampedDeadlineMs(
        nowWallMs: Long,
        currentEndsAtMs: Long,
        durationMinutes: Long
    ): Long {
        val durationMs = durationMinutes.coerceAtLeast(1L) * 60_000L
        val maxEndsAt = nowWallMs + MAX_LOCK_DURATION_MS
        return (maxOf(currentEndsAtMs, nowWallMs) + durationMs).coerceAtMost(maxEndsAt)
    }

    /**
     * Returns the delay in millis before showing the 2-day expiry reminder,
     * or null if remaining time is already <= [leadMs].
     */
    internal fun computeReminderDelayMs(remainingMs: Long, leadMs: Long): Long? {
        return if (remainingMs <= leadMs) null else remainingMs - leadMs
    }

    /**
     * Starts or extends Force Mode. Duration can ONLY be increased while active, never shortened,
     * and total remaining duration is capped at 30 days from now.
     */
    fun activateOrExtend(context: Context, durationMinutes: Long, recoveryNote: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val nowWall = System.currentTimeMillis()
        val currentEndsAt = prefs.getLong(KEY_ENDS_AT_WALL, 0L)
        val newEndsAt = computeClampedDeadlineMs(nowWall, currentEndsAt, durationMinutes)

        // Monotonic floor prevents bypassing by changing system clock forward within the same boot
        val remainingFromNow = newEndsAt - nowWall
        val monotonicTarget = SystemClock.elapsedRealtime() + remainingFromNow

        prefs.edit()
            .putLong(KEY_ENDS_AT_WALL, newEndsAt)
            .putLong(KEY_MIN_BOOT_ELAPSED_TARGET, monotonicTarget)
            .putInt(KEY_FORCE_BOOT_COUNT, getBootCount(context))
            .putString(KEY_RECOVERY_NOTE, recoveryNote)
            .apply()
        com.siteshield.blocker.admin.LockExpiryReminderWorker.schedule(context)
    }

    fun activateForceMode(context: Context, durationMinutes: Long, recoveryNote: String) {
        activateOrExtend(context, durationMinutes, recoveryNote)
    }

    fun extendForceMode(context: Context, extraMinutes: Long) {
        activateOrExtend(context, extraMinutes, getRecoveryNote(context))
    }

    /**
     * Registers an active per-site or per-app Hard Block anti-uninstall floor (capped at 30 days).
     * While any Hard Block is active, SiteShield cannot be uninstalled or stopped.
     */
    fun registerHardBlockLockUntil(context: Context, untilWallMs: Long) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val nowWall = System.currentTimeMillis()
        val clampedUntil = untilWallMs.coerceAtMost(nowWall + MAX_LOCK_DURATION_MS)
        if (clampedUntil <= nowWall) return
        val currentBoot = getBootCount(context)
        val savedBoot = prefs.getInt(KEY_HARD_BLOCK_BOOT_COUNT, -1)
        val existingWall = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L)
        val nextWall = maxOf(existingWall, clampedUntil).coerceAtMost(nowWall + MAX_LOCK_DURATION_MS)
        val existingMono = if (savedBoot != -1 && savedBoot == currentBoot) {
            prefs.getLong(KEY_HARD_BLOCK_MONO_TARGET, 0L)
        } else {
            0L
        }
        val candidateMono = SystemClock.elapsedRealtime() + (nextWall - nowWall).coerceAtLeast(0L)
        val nextMono = maxOf(existingMono, candidateMono)

        prefs.edit()
            .putLong(KEY_HARD_BLOCK_ENDS_AT_WALL, nextWall)
            .putLong(KEY_HARD_BLOCK_MONO_TARGET, nextMono)
            .putInt(KEY_HARD_BLOCK_BOOT_COUNT, currentBoot)
            .apply()
        com.siteshield.blocker.admin.LockExpiryReminderWorker.schedule(context)
    }

    fun getRemainingMillis(context: Context): Long {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val endsAtWall = prefs.getLong(KEY_ENDS_AT_WALL, 0L)
        if (endsAtWall <= 0L) return 0L

        val wallRemaining = endsAtWall - System.currentTimeMillis()
        val monoTarget = prefs.getLong(KEY_MIN_BOOT_ELAPSED_TARGET, 0L)
        val savedBoot = prefs.getInt(KEY_FORCE_BOOT_COUNT, -1)
        val sameBoot = savedBoot != -1 && savedBoot == getBootCount(context)
        val monoRemaining = if (sameBoot && monoTarget > 0L) {
            monoTarget - SystemClock.elapsedRealtime()
        } else {
            0L
        }
        return maxOf(wallRemaining, monoRemaining).coerceAtLeast(0L)
    }

    fun getHardBlockRemainingMillis(context: Context): Long {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val endsAtWall = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L)
        if (endsAtWall <= 0L) return 0L

        val wallRemaining = endsAtWall - System.currentTimeMillis()
        val monoTarget = prefs.getLong(KEY_HARD_BLOCK_MONO_TARGET, 0L)
        val savedBoot = prefs.getInt(KEY_HARD_BLOCK_BOOT_COUNT, -1)
        val sameBoot = savedBoot != -1 && savedBoot == getBootCount(context)
        val monoRemaining = if (sameBoot && monoTarget > 0L) {
            monoTarget - SystemClock.elapsedRealtime()
        } else {
            0L
        }
        return maxOf(wallRemaining, monoRemaining).coerceAtLeast(0L)
    }

    fun isForceModeActive(context: Context): Boolean = getRemainingMillis(context) > 0L

    fun isHardBlockLockActive(context: Context): Boolean = getHardBlockRemainingMillis(context) > 0L

    fun isAnyLockActive(context: Context): Boolean =
        isForceModeActive(context) || isHardBlockLockActive(context)

    /**
     * Clears expired Force Mode / Hard Block timestamps once ALL active locks have ended.
     * Returns true when a previously active lock period has just finished so Device Admin can auto-release.
     */
    fun clearExpiredLocksIfEnded(context: Context): Boolean {
        if (isAnyLockActive(context)) return false
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val hadForce = prefs.getLong(KEY_ENDS_AT_WALL, 0L) > 0L
        val hadHard = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L) > 0L
        if (!hadForce && !hadHard) return false
        prefs.edit()
            .putLong(KEY_ENDS_AT_WALL, 0L)
            .putLong(KEY_MIN_BOOT_ELAPSED_TARGET, 0L)
            .putLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L)
            .putLong(KEY_HARD_BLOCK_MONO_TARGET, 0L)
            .apply()
        return true
    }

    fun getEffectiveLockRemainingMillis(context: Context): Long =
        maxOf(getRemainingMillis(context), getHardBlockRemainingMillis(context))

    fun getRecoveryNote(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_RECOVERY_NOTE, DefaultSeedData.FORCE_MODE_RECOVERY_NOTE)
            ?: DefaultSeedData.FORCE_MODE_RECOVERY_NOTE
    }

    fun formatMillis(ms: Long): String {
        if (ms <= 0L) return "00:00:00"
        val totalSec = ms / 1000
        val days = totalSec / 86400
        val hours = (totalSec % 86400) / 3600
        val mins = (totalSec % 3600) / 60
        val secs = totalSec % 60
        return if (days > 0) {
            String.format("%dd %02dh %02dm", days, hours, mins)
        } else {
            String.format("%02d:%02d:%02d", hours, mins, secs)
        }
    }

    fun formatRemaining(context: Context): String = formatMillis(getRemainingMillis(context))

    fun formatEffectiveLockRemaining(context: Context): String =
        formatMillis(getEffectiveLockRemainingMillis(context))
}
