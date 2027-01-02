package com.siteshield.blocker.data

import android.content.Context

internal fun pageCategoriesAfterToggle(
    selected: Set<String>,
    category: String,
    enabled: Boolean
): Set<String> = if (enabled) selected + category else selected - category

data class EngineConfigSnapshot(
    val startOnBoot: Boolean,
    val scheduleOnlyMode: Boolean,
    val customBlockMessage: String,
    val themeMode: String,
    val onboardingCompleted: Boolean,
    val focusSessionUntilMs: Long
)

object EnginePrefs {
    private const val PREFS_NAME = "siteshield_engine_prefs"
    private const val KEY_START_ON_BOOT = "start_on_boot"
    private const val KEY_SCHEDULE_ONLY = "schedule_only_mode"
    private const val KEY_CUSTOM_BLOCK_MESSAGE = "custom_block_message"
    private const val KEY_THEME_MODE = "theme_mode"
    private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
    private const val KEY_FOCUS_SESSION_UNTIL = "focus_session_until_ms"
    private const val KEY_PAGE_CATEGORIES = "page_categories"
    private const val KEY_AI_OPT_IN = "explicit_page_categories"
    private const val KEY_ADULT_PACK_ENABLED = "adult_pack_enabled"
    private const val KEY_ADULT_PACK_HARD_UNTIL = "adult_pack_hard_until_ms"
    private const val KEY_ADULT_PACK_FORCE_LOCKED = "adult_pack_force_locked"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun pageCategories(context: Context): Set<String> =
        prefs(context).let { prefs ->
            // v1.2.4 silently selected Adult. Require fresh consent for that category.
            prefs.getStringSet(KEY_AI_OPT_IN, null)?.toSet()
                ?: (prefs.getStringSet(KEY_PAGE_CATEGORIES, emptySet()).orEmpty() - "Adult")
        }

    fun setPageCategories(context: Context, categories: Set<String>) {
        prefs(context).edit().putStringSet(KEY_AI_OPT_IN, categories).apply()
    }

    fun getSnapshot(context: Context): EngineConfigSnapshot = EngineConfigSnapshot(
        startOnBoot = isStartOnBoot(context),
        scheduleOnlyMode = isScheduleOnlyMode(context),
        customBlockMessage = getCustomBlockMessage(context),
        themeMode = getThemeMode(context),
        onboardingCompleted = isOnboardingCompleted(context),
        focusSessionUntilMs = getFocusSessionUntilMs(context)
    )

    fun isStartOnBoot(context: Context): Boolean =
        prefs(context).getBoolean(KEY_START_ON_BOOT, DefaultSeedData.START_ON_BOOT)

    fun isScheduleOnlyMode(context: Context): Boolean =
        prefs(context).getBoolean(KEY_SCHEDULE_ONLY, DefaultSeedData.SCHEDULE_ONLY_MODE)

    fun getCustomBlockMessage(context: Context): String =
        prefs(context).getString(KEY_CUSTOM_BLOCK_MESSAGE, DefaultSeedData.CUSTOM_BLOCK_MESSAGE)
            ?: DefaultSeedData.CUSTOM_BLOCK_MESSAGE

    fun getThemeMode(context: Context): String =
        prefs(context).getString(KEY_THEME_MODE, DefaultSeedData.THEME_MODE)
            ?: DefaultSeedData.THEME_MODE

    fun isOnboardingCompleted(context: Context): Boolean =
        prefs(context).getBoolean(KEY_ONBOARDING_COMPLETED, false)

    fun getFocusSessionUntilMs(context: Context): Long =
        prefs(context).getLong(KEY_FOCUS_SESSION_UNTIL, 0L)

    fun getFocusSessionRemainingMs(context: Context, nowMs: Long = System.currentTimeMillis()): Long =
        (getFocusSessionUntilMs(context) - nowMs).coerceAtLeast(0L)

    fun isFocusSessionActive(context: Context, nowMs: Long = System.currentTimeMillis()): Boolean =
        getFocusSessionRemainingMs(context, nowMs) > 0L

    fun setStartOnBoot(context: Context, enabled: Boolean): EngineConfigSnapshot {
        prefs(context).edit().putBoolean(KEY_START_ON_BOOT, enabled).apply()
        return getSnapshot(context)
    }

    fun setScheduleOnlyMode(context: Context, enabled: Boolean): EngineConfigSnapshot {
        prefs(context).edit().putBoolean(KEY_SCHEDULE_ONLY, enabled).apply()
        return getSnapshot(context)
    }

    fun setCustomBlockMessage(context: Context, message: String): EngineConfigSnapshot {
        prefs(context).edit().putString(KEY_CUSTOM_BLOCK_MESSAGE, message.trim()).apply()
        return getSnapshot(context)
    }

    fun setThemeMode(context: Context, mode: String): EngineConfigSnapshot {
        val safe = if (mode in setOf("system", "light", "dark")) mode else "system"
        prefs(context).edit().putString(KEY_THEME_MODE, safe).apply()
        return getSnapshot(context)
    }

    fun setOnboardingCompleted(context: Context, completed: Boolean): EngineConfigSnapshot {
        prefs(context).edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply()
        return getSnapshot(context)
    }

    fun focusedToday(context: Context, now: Long): Long {
        val p = prefs(context)
        val midnight = dayStart(now)
        val completed = if (p.getLong("focus_day", 0) == midnight) p.getLong("focus_completed", 0) else 0L
        return completed + sessionOverlap(p.getLong("focus_start", now), getFocusSessionUntilMs(context), midnight, now)
    }

    private fun saveSession(context: Context, now: Long, until: Long) {
        prefs(context).edit()
            .putLong("focus_completed", focusedToday(context, now))
            .putLong("focus_day", dayStart(now))
            .putLong("focus_start", now)
            .putLong(KEY_FOCUS_SESSION_UNTIL, until).apply()
    }

    fun startFocusSession(context: Context, durationMinutes: Int): EngineConfigSnapshot {
        val now = System.currentTimeMillis()
        saveSession(context, now, now + durationMinutes.coerceAtLeast(1) * 60_000L)
        return getSnapshot(context)
    }

    fun endFocusSession(context: Context): EngineConfigSnapshot {
        saveSession(context, System.currentTimeMillis(), 0L)
        return getSnapshot(context)
    }

    fun isAdultPackEnabled(context: Context): Boolean =
        prefs(context).getBoolean(KEY_ADULT_PACK_ENABLED, false)

    fun setAdultPackEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_ADULT_PACK_ENABLED, enabled).apply()
    }

    fun getAdultPackHardUntilMs(context: Context): Long =
        prefs(context).getLong(KEY_ADULT_PACK_HARD_UNTIL, 0L)

    fun setAdultPackHardUntilMs(context: Context, untilMs: Long) {
        prefs(context).edit().putLong(KEY_ADULT_PACK_HARD_UNTIL, untilMs).apply()
    }

    fun isAdultPackForceLocked(context: Context): Boolean =
        prefs(context).getBoolean(KEY_ADULT_PACK_FORCE_LOCKED, false)

    fun setAdultPackForceLocked(context: Context, forceLocked: Boolean) {
        prefs(context).edit().putBoolean(KEY_ADULT_PACK_FORCE_LOCKED, forceLocked).apply()
    }
}

internal fun dayStart(now: Long): Long {
    val zone = java.time.ZoneId.systemDefault()
    return java.time.Instant.ofEpochMilli(now).atZone(zone).toLocalDate()
        .atStartOfDay(zone).toInstant().toEpochMilli()
}

internal fun sessionOverlap(start: Long, end: Long, midnight: Long, now: Long): Long =
    (minOf(end, now) - maxOf(start, midnight)).coerceAtLeast(0L)
