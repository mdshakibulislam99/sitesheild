package com.siteshield.blocker.data

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class StreakSnapshot(
    val currentDays: Int,
    val bestDays: Int,
    val goalDays: Int,
    val checkedInToday: Boolean
)

object StreakPrefs {
    private const val PREFS_NAME = "siteshield_recovery_streak"
    private const val KEY_CURRENT = "current_days"
    private const val KEY_BEST = "best_days"
    private const val KEY_GOAL = "goal_days"
    private const val KEY_LAST_DATE = "last_checkin_date"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun getSnapshot(context: Context): StreakSnapshot {
        val p = prefs(context)
        val current = p.getInt(KEY_CURRENT, DefaultSeedData.INITIAL_STREAK_DAYS)
        val best = p.getInt(KEY_BEST, DefaultSeedData.BEST_STREAK_DAYS)
        val goal = p.getInt(KEY_GOAL, DefaultSeedData.STREAK_GOAL_DAYS)
        val last = p.getString(KEY_LAST_DATE, "") ?: ""
        return StreakSnapshot(
            currentDays = if (last == todayKey() || last == java.time.LocalDate.now().minusDays(1).toString()) current else 0,
            bestDays = maxOf(best, current),
            goalDays = goal,
            checkedInToday = last == todayKey()
        )
    }

    fun checkInToday(context: Context): StreakSnapshot {
        val today = todayKey()
        val p = prefs(context)
        val last = p.getString(KEY_LAST_DATE, "") ?: ""
        if (last == today) return getSnapshot(context)

        val nextCurrent = getSnapshot(context).currentDays + 1
        val nextBest = maxOf(p.getInt(KEY_BEST, DefaultSeedData.BEST_STREAK_DAYS), nextCurrent)
        p.edit()
            .putInt(KEY_CURRENT, nextCurrent)
            .putInt(KEY_BEST, nextBest)
            .putString(KEY_LAST_DATE, today)
            .apply()
        return getSnapshot(context)
    }
}
