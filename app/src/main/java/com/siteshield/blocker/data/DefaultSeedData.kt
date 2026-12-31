package com.siteshield.blocker.data

/**
 * Generated from your current SiteShield configuration.
 * Any domains, native apps, keywords, schedules, and settings you edited in the web workspace are synced here.
 */
object DefaultSeedData {
    const val START_ON_BOOT: Boolean = true
    const val SCHEDULE_ONLY_MODE: Boolean = false
    const val CUSTOM_BLOCK_MESSAGE: String = "Stay focused. Your future self will thank you."
    const val THEME_MODE: String = "system"
    const val STRICT_MODE_ENABLED: Boolean = false
    const val STRICT_MODE_PIN: String = "2580"
    const val FORCE_MODE_DEFAULT_MINUTES: Long = 10080L
    const val FORCE_MODE_RECOVERY_NOTE: String = "Staying focused and reclaiming my time and clarity."
    const val FINGERPRINT_APP_LOCK_ENABLED: Boolean = false
    const val REQUIRE_FINGERPRINT_FOR_FORCE_MODE: Boolean = true
    const val REQUIRE_FINGERPRINT_FOR_SETTINGS: Boolean = true
    const val ALLOW_DEVICE_CREDENTIAL_FALLBACK: Boolean = true
    const val LOCK_ON_BACKGROUND: Boolean = true
    const val INITIAL_STREAK_DAYS: Int = 0
    const val BEST_STREAK_DAYS: Int = 0
    const val STREAK_GOAL_DAYS: Int = 30

    val initialBlockedSites: List<BlockedSiteEntity> = listOf(
        BlockedSiteEntity(
            domain = "youtube.com",
            category = "Video",
            enabled = false,
            includeSubdomains = true,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedSiteEntity(
            domain = "tiktok.com",
            category = "Short Video",
            enabled = false,
            includeSubdomains = true,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedSiteEntity(
            domain = "instagram.com",
            category = "Social",
            enabled = false,
            includeSubdomains = true,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedSiteEntity(
            domain = "reddit.com",
            category = "News",
            enabled = false,
            includeSubdomains = true,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedSiteEntity(
            domain = "x.com",
            category = "Social",
            enabled = false,
            includeSubdomains = true,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedSiteEntity(
            domain = "twitch.tv",
            category = "Gaming",
            enabled = false,
            includeSubdomains = true,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        )
    )

    val initialBlockedApps: List<BlockedAppEntity> = listOf(
        BlockedAppEntity(
            name = "Instagram",
            packageName = "com.instagram.android",
            category = "Social",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "TikTok",
            packageName = "com.zhiliaoapp.musically",
            category = "Short Video",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "YouTube",
            packageName = "com.google.android.youtube",
            category = "Video",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "X (Twitter)",
            packageName = "com.twitter.android",
            category = "Social",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "Reddit",
            packageName = "com.reddit.frontpage",
            category = "Social",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "Facebook",
            packageName = "com.facebook.katana",
            category = "Social",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "Snapchat",
            packageName = "com.snapchat.android",
            category = "Social",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        ),
        BlockedAppEntity(
            name = "Twitch",
            packageName = "tv.twitch.android.app",
            category = "Gaming",
            enabled = false,
            forceLocked = false,
            hardBlockUntilMs = 0L,
            dailyLimitMinutes = 0,
            usedMinutesToday = 0
        )
    )

    val initialKeywords: List<BlockedKeywordEntity> = listOf(
        BlockedKeywordEntity(
            keyword = "shorts",
            enabled = false,
            forceLocked = false
        ),
        BlockedKeywordEntity(
            keyword = "reels",
            enabled = false,
            forceLocked = false
        ),
        BlockedKeywordEntity(
            keyword = "betting",
            enabled = false,
            forceLocked = false
        ),
        BlockedKeywordEntity(
            keyword = "casino",
            enabled = false,
            forceLocked = false
        )
    )

    val initialSchedules: List<ScheduleRuleEntity> = listOf(
        ScheduleRuleEntity(
            name = "Deep Work Hours",
            enabled = false,
            daysCsv = "1,2,3,4,5",
            startTime = "09:00",
            endTime = "17:30",
            categoriesCsv = "Social,Short Video,Video,Gaming",
            customDomainsCsv = ""
        ),
        ScheduleRuleEntity(
            name = "Night Wind-Down",
            enabled = false,
            daysCsv = "0,1,2,3,4,5,6",
            startTime = "22:30",
            endTime = "07:00",
            categoriesCsv = "",
            customDomainsCsv = ""
        ),
        ScheduleRuleEntity(
            name = "Morning Focus Block",
            enabled = false,
            daysCsv = "0,6",
            startTime = "08:00",
            endTime = "12:00",
            categoriesCsv = "News,Social",
            customDomainsCsv = ""
        )
    )
}
