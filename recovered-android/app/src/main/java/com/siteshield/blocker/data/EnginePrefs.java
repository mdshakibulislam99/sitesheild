package com.siteshield.blocker.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EnginePrefs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001bJ\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001bJ\u0016\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0015J\u0016\u0010!\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0015J\u0016\u0010\"\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005J\u0016\u0010$\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0005J\u0016\u0010&\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0015J\u0016\u0010(\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, m90d2 = {"Lcom/siteshield/blocker/data/EnginePrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_START_ON_BOOT", "KEY_SCHEDULE_ONLY", "KEY_CUSTOM_BLOCK_MESSAGE", "KEY_THEME_MODE", "KEY_ONBOARDING_COMPLETED", "KEY_FOCUS_SESSION_UNTIL", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "getSnapshot", "Lcom/siteshield/blocker/data/EngineConfigSnapshot;", "isStartOnBoot", "", "isScheduleOnlyMode", "getCustomBlockMessage", "getThemeMode", "isOnboardingCompleted", "getFocusSessionUntilMs", "", "getFocusSessionRemainingMs", "nowMs", "isFocusSessionActive", "setStartOnBoot", "enabled", "setScheduleOnlyMode", "setCustomBlockMessage", "message", "setThemeMode", "mode", "setOnboardingCompleted", "completed", "startFocusSession", "durationMinutes", "", "endFocusSession", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class EnginePrefs {
    public static final int $stable = 0;
    public static final EnginePrefs INSTANCE = new EnginePrefs();
    private static final String KEY_CUSTOM_BLOCK_MESSAGE = "custom_block_message";
    private static final String KEY_FOCUS_SESSION_UNTIL = "focus_session_until_ms";
    private static final String KEY_ONBOARDING_COMPLETED = "onboarding_completed";
    private static final String KEY_SCHEDULE_ONLY = "schedule_only_mode";
    private static final String KEY_START_ON_BOOT = "start_on_boot";
    private static final String KEY_THEME_MODE = "theme_mode";
    private static final String PREFS_NAME = "siteshield_engine_prefs";

    private EnginePrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
    }

    public final EngineConfigSnapshot getSnapshot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new EngineConfigSnapshot(isStartOnBoot(context), isScheduleOnlyMode(context), getCustomBlockMessage(context), getThemeMode(context), isOnboardingCompleted(context), getFocusSessionUntilMs(context));
    }

    public final boolean isStartOnBoot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_START_ON_BOOT, true);
    }

    public final boolean isScheduleOnlyMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_SCHEDULE_ONLY, false);
    }

    public final String getCustomBlockMessage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString(KEY_CUSTOM_BLOCK_MESSAGE, DefaultSeedData.CUSTOM_BLOCK_MESSAGE);
        return string == null ? DefaultSeedData.CUSTOM_BLOCK_MESSAGE : string;
    }

    public final String getThemeMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString(KEY_THEME_MODE, DefaultSeedData.THEME_MODE);
        return string == null ? DefaultSeedData.THEME_MODE : string;
    }

    public final boolean isOnboardingCompleted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_ONBOARDING_COMPLETED, false);
    }

    public final long getFocusSessionUntilMs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getLong(KEY_FOCUS_SESSION_UNTIL, 0L);
    }

    public static /* synthetic */ long getFocusSessionRemainingMs$default(EnginePrefs enginePrefs, Context context, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return enginePrefs.getFocusSessionRemainingMs(context, j);
    }

    public final long getFocusSessionRemainingMs(Context context, long nowMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceAtLeast(getFocusSessionUntilMs(context) - nowMs, 0L);
    }

    public static /* synthetic */ boolean isFocusSessionActive$default(EnginePrefs enginePrefs, Context context, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return enginePrefs.isFocusSessionActive(context, j);
    }

    public final boolean isFocusSessionActive(Context context, long nowMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getFocusSessionRemainingMs(context, nowMs) > 0;
    }

    public final EngineConfigSnapshot setStartOnBoot(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_START_ON_BOOT, enabled).apply();
        return getSnapshot(context);
    }

    public final EngineConfigSnapshot setScheduleOnlyMode(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_SCHEDULE_ONLY, enabled).apply();
        return getSnapshot(context);
    }

    public final EngineConfigSnapshot setCustomBlockMessage(Context context, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        prefs(context).edit().putString(KEY_CUSTOM_BLOCK_MESSAGE, StringsKt.trim((CharSequence) message).toString()).apply();
        return getSnapshot(context);
    }

    public final EngineConfigSnapshot setThemeMode(Context context, String mode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        String str = DefaultSeedData.THEME_MODE;
        if (SetsKt.setOf((Object[]) new String[]{DefaultSeedData.THEME_MODE, "light", "dark"}).contains(mode)) {
            str = mode;
        }
        String safe = str;
        prefs(context).edit().putString(KEY_THEME_MODE, safe).apply();
        return getSnapshot(context);
    }

    public final EngineConfigSnapshot setOnboardingCompleted(Context context, boolean completed) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply();
        return getSnapshot(context);
    }

    public final EngineConfigSnapshot startFocusSession(Context context, int durationMinutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        long until = System.currentTimeMillis() + (((long) RangesKt.coerceAtLeast(durationMinutes, 1)) * 60000);
        prefs(context).edit().putLong(KEY_FOCUS_SESSION_UNTIL, until).apply();
        return getSnapshot(context);
    }

    public final EngineConfigSnapshot endFocusSession(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putLong(KEY_FOCUS_SESSION_UNTIL, 0L).apply();
        return getSnapshot(context);
    }
}
