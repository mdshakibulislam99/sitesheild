package com.siteshield.blocker.data;

import androidx.core.view.InputDeviceCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: DefaultSeedData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0019¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001c¨\u0006&"}, m90d2 = {"Lcom/siteshield/blocker/data/DefaultSeedData;", "", "<init>", "()V", "START_ON_BOOT", "", "SCHEDULE_ONLY_MODE", "CUSTOM_BLOCK_MESSAGE", "", "THEME_MODE", "STRICT_MODE_ENABLED", "STRICT_MODE_PIN", "FORCE_MODE_DEFAULT_MINUTES", "", "FORCE_MODE_RECOVERY_NOTE", "FINGERPRINT_APP_LOCK_ENABLED", "REQUIRE_FINGERPRINT_FOR_FORCE_MODE", "REQUIRE_FINGERPRINT_FOR_SETTINGS", "ALLOW_DEVICE_CREDENTIAL_FALLBACK", "LOCK_ON_BACKGROUND", "INITIAL_STREAK_DAYS", "", "BEST_STREAK_DAYS", "STREAK_GOAL_DAYS", "initialBlockedSites", "", "Lcom/siteshield/blocker/data/BlockedSiteEntity;", "getInitialBlockedSites", "()Ljava/util/List;", "initialBlockedApps", "Lcom/siteshield/blocker/data/BlockedAppEntity;", "getInitialBlockedApps", "initialKeywords", "Lcom/siteshield/blocker/data/BlockedKeywordEntity;", "getInitialKeywords", "initialSchedules", "Lcom/siteshield/blocker/data/ScheduleRuleEntity;", "getInitialSchedules", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class DefaultSeedData {
    public static final boolean ALLOW_DEVICE_CREDENTIAL_FALLBACK = true;
    public static final int BEST_STREAK_DAYS = 14;
    public static final String CUSTOM_BLOCK_MESSAGE = "Stay focused. Your future self will thank you.";
    public static final boolean FINGERPRINT_APP_LOCK_ENABLED = true;
    public static final long FORCE_MODE_DEFAULT_MINUTES = 10080;
    public static final String FORCE_MODE_RECOVERY_NOTE = "Staying focused and reclaiming my time and clarity.";
    public static final int INITIAL_STREAK_DAYS = 5;
    public static final boolean LOCK_ON_BACKGROUND = true;
    public static final boolean REQUIRE_FINGERPRINT_FOR_FORCE_MODE = true;
    public static final boolean REQUIRE_FINGERPRINT_FOR_SETTINGS = true;
    public static final boolean SCHEDULE_ONLY_MODE = false;
    public static final boolean START_ON_BOOT = true;
    public static final int STREAK_GOAL_DAYS = 30;
    public static final boolean STRICT_MODE_ENABLED = false;
    public static final String STRICT_MODE_PIN = "2580";
    public static final String THEME_MODE = "system";
    public static final DefaultSeedData INSTANCE = new DefaultSeedData();
    private static final List<BlockedSiteEntity> initialBlockedSites = CollectionsKt.listOf((Object[]) new BlockedSiteEntity[]{new BlockedSiteEntity(0, "youtube.com", "Video", true, true, true, 0, 15, 15, 0, 0, 1537, null), new BlockedSiteEntity(0, "tiktok.com", "Short Video", true, true, true, 0, 0, 0, 0, 0, 1537, null), new BlockedSiteEntity(0, "instagram.com", "Social", true, true, true, 0, 0, 0, 0, 0, 1537, null), new BlockedSiteEntity(0, "reddit.com", "News", true, true, false, 0, 20, 8, 0, 0, 1537, null), new BlockedSiteEntity(0, "x.com", "Social", true, true, false, 0, 0, 0, 0, 0, 1537, null), new BlockedSiteEntity(0, "twitch.tv", "Gaming", false, true, false, 0, 0, 0, 0, 0, 1537, null)});
    private static final List<BlockedAppEntity> initialBlockedApps = CollectionsKt.listOf((Object[]) new BlockedAppEntity[]{new BlockedAppEntity(0, "Instagram", "com.instagram.android", "Social", true, true, 0, 0, 0, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "TikTok", "com.zhiliaoapp.musically", "Short Video", true, true, 0, 0, 0, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "YouTube", "com.google.android.youtube", "Video", true, false, 0, 15, 10, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "X (Twitter)", "com.twitter.android", "Social", true, false, 0, 0, 0, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "Reddit", "com.reddit.frontpage", "Social", false, false, 0, 15, 4, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "Facebook", "com.facebook.katana", "Social", false, false, 0, 0, 0, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "Snapchat", "com.snapchat.android", "Social", false, false, 0, 0, 0, 0, InputDeviceCompat.SOURCE_DPAD, null), new BlockedAppEntity(0, "Twitch", "tv.twitch.android.app", "Gaming", false, false, 0, 0, 0, 0, InputDeviceCompat.SOURCE_DPAD, null)});
    private static final List<BlockedKeywordEntity> initialKeywords = CollectionsKt.listOf((Object[]) new BlockedKeywordEntity[]{new BlockedKeywordEntity(0, "shorts", true, true, 0, 17, null), new BlockedKeywordEntity(0, "reels", true, true, 0, 17, null), new BlockedKeywordEntity(0, "betting", true, false, 0, 17, null), new BlockedKeywordEntity(0, "casino", true, false, 0, 17, null)});
    private static final List<ScheduleRuleEntity> initialSchedules = CollectionsKt.listOf((Object[]) new ScheduleRuleEntity[]{new ScheduleRuleEntity(0, "Deep Work Hours", true, "1,2,3,4,5", "09:00", "17:30", "Social,Short Video,Video,Gaming", "", 1, null), new ScheduleRuleEntity(0, "Night Wind-Down", true, "0,1,2,3,4,5,6", "22:30", "07:00", "", "", 1, null), new ScheduleRuleEntity(0, "Morning Focus Block", false, "0,6", "08:00", "12:00", "News,Social", "", 1, null)});
    public static final int $stable = 8;

    private DefaultSeedData() {
    }

    public final List<BlockedSiteEntity> getInitialBlockedSites() {
        return initialBlockedSites;
    }

    public final List<BlockedAppEntity> getInitialBlockedApps() {
        return initialBlockedApps;
    }

    public final List<BlockedKeywordEntity> getInitialKeywords() {
        return initialKeywords;
    }

    public final List<ScheduleRuleEntity> getInitialSchedules() {
        return initialSchedules;
    }
}
