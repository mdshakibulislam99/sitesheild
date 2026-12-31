package com.siteshield.blocker.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ForceModePrefs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u001e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0015J\u0016\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0015J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0015J\u000e\u0010'\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, m90d2 = {"Lcom/siteshield/blocker/data/ForceModePrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_ENDS_AT_WALL", "KEY_MIN_BOOT_ELAPSED_TARGET", "KEY_FORCE_BOOT_COUNT", "KEY_HARD_BLOCK_ENDS_AT_WALL", "KEY_HARD_BLOCK_MONO_TARGET", "KEY_HARD_BLOCK_BOOT_COUNT", "KEY_RECOVERY_NOTE", "getBootCount", "", "context", "Landroid/content/Context;", "reconcileAfterBoot", "", "activateOrExtend", "durationMinutes", "", "recoveryNote", "activateForceMode", "extendForceMode", "extraMinutes", "registerHardBlockLockUntil", "untilWallMs", "getRemainingMillis", "getHardBlockRemainingMillis", "isForceModeActive", "", "isHardBlockLockActive", "isAnyLockActive", "clearExpiredLocksIfEnded", "getEffectiveLockRemainingMillis", "getRecoveryNote", "formatMillis", "ms", "formatRemaining", "formatEffectiveLockRemaining", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class ForceModePrefs {
    public static final int $stable = 0;
    public static final ForceModePrefs INSTANCE = new ForceModePrefs();
    private static final String KEY_ENDS_AT_WALL = "ends_at_wall";
    private static final String KEY_FORCE_BOOT_COUNT = "force_boot_count";
    private static final String KEY_HARD_BLOCK_BOOT_COUNT = "hard_block_boot_count";
    private static final String KEY_HARD_BLOCK_ENDS_AT_WALL = "hard_block_ends_at_wall";
    private static final String KEY_HARD_BLOCK_MONO_TARGET = "hard_block_mono_target";
    private static final String KEY_MIN_BOOT_ELAPSED_TARGET = "min_boot_elapsed_target";
    private static final String KEY_RECOVERY_NOTE = "recovery_note";
    private static final String PREFS_NAME = "siteshield_force_mode";

    private ForceModePrefs() {
    }

    private final int getBootCount(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "boot_count", -1);
        } catch (Exception e) {
            return -1;
        }
    }

    public final void reconcileAfterBoot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        int currentBoot = getBootCount(context);
        long nowWall = System.currentTimeMillis();
        long nowMono = SystemClock.elapsedRealtime();
        SharedPreferences.Editor editor = prefs.edit();
        boolean changed = false;
        int forceSavedBoot = prefs.getInt(KEY_FORCE_BOOT_COUNT, -1);
        long forceEndsAt = prefs.getLong(KEY_ENDS_AT_WALL, 0L);
        if (forceEndsAt > 0 && forceSavedBoot != currentBoot) {
            long remaining = RangesKt.coerceAtLeast(forceEndsAt - nowWall, 0L);
            editor.putLong(KEY_MIN_BOOT_ELAPSED_TARGET, remaining > 0 ? nowMono + remaining : 0L);
            editor.putInt(KEY_FORCE_BOOT_COUNT, currentBoot);
            changed = true;
        }
        int hardSavedBoot = prefs.getInt(KEY_HARD_BLOCK_BOOT_COUNT, -1);
        long hardEndsAt = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L);
        if (hardEndsAt > 0 && hardSavedBoot != currentBoot) {
            long remaining2 = RangesKt.coerceAtLeast(hardEndsAt - nowWall, 0L);
            editor.putLong(KEY_HARD_BLOCK_MONO_TARGET, remaining2 > 0 ? nowMono + remaining2 : 0L);
            editor.putInt(KEY_HARD_BLOCK_BOOT_COUNT, currentBoot);
            changed = true;
        }
        if (changed) {
            editor.apply();
        }
    }

    public final void activateOrExtend(Context context, long durationMinutes, String recoveryNote) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recoveryNote, "recoveryNote");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        long nowWall = System.currentTimeMillis();
        long durationMs = 60000 * durationMinutes;
        long currentEndsAt = prefs.getLong(KEY_ENDS_AT_WALL, 0L);
        long newEndsAt = Math.max(currentEndsAt, nowWall) + durationMs;
        long remainingFromNow = newEndsAt - nowWall;
        long monotonicTarget = SystemClock.elapsedRealtime() + remainingFromNow;
        prefs.edit().putLong(KEY_ENDS_AT_WALL, newEndsAt).putLong(KEY_MIN_BOOT_ELAPSED_TARGET, monotonicTarget).putInt(KEY_FORCE_BOOT_COUNT, getBootCount(context)).putString(KEY_RECOVERY_NOTE, recoveryNote).apply();
    }

    public final void activateForceMode(Context context, long durationMinutes, String recoveryNote) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recoveryNote, "recoveryNote");
        activateOrExtend(context, durationMinutes, recoveryNote);
    }

    public final void extendForceMode(Context context, long extraMinutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        activateOrExtend(context, extraMinutes, getRecoveryNote(context));
    }

    public final void registerHardBlockLockUntil(Context context, long untilWallMs) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        long nowWall = System.currentTimeMillis();
        if (untilWallMs <= nowWall) {
            return;
        }
        int currentBoot = getBootCount(context);
        int savedBoot = prefs.getInt(KEY_HARD_BLOCK_BOOT_COUNT, -1);
        long existingWall = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L);
        long nextWall = Math.max(existingWall, untilWallMs);
        if (savedBoot != -1 && savedBoot == currentBoot) {
            j = prefs.getLong(KEY_HARD_BLOCK_MONO_TARGET, 0L);
        } else {
            j = 0;
        }
        long existingMono = j;
        long candidateMono = SystemClock.elapsedRealtime() + RangesKt.coerceAtLeast(nextWall - nowWall, 0L);
        long nextMono = Math.max(existingMono, candidateMono);
        prefs.edit().putLong(KEY_HARD_BLOCK_ENDS_AT_WALL, nextWall).putLong(KEY_HARD_BLOCK_MONO_TARGET, nextMono).putInt(KEY_HARD_BLOCK_BOOT_COUNT, currentBoot).apply();
    }

    public final long getRemainingMillis(Context context) {
        long monoRemaining;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean sameBoot = false;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        long endsAtWall = prefs.getLong(KEY_ENDS_AT_WALL, 0L);
        if (endsAtWall <= 0) {
            return 0L;
        }
        long wallRemaining = endsAtWall - System.currentTimeMillis();
        long monoTarget = prefs.getLong(KEY_MIN_BOOT_ELAPSED_TARGET, 0L);
        int savedBoot = prefs.getInt(KEY_FORCE_BOOT_COUNT, -1);
        if (savedBoot != -1 && savedBoot == getBootCount(context)) {
            sameBoot = true;
        }
        if (sameBoot && monoTarget > 0) {
            monoRemaining = monoTarget - SystemClock.elapsedRealtime();
        } else {
            monoRemaining = 0;
        }
        return RangesKt.coerceAtLeast(Math.max(wallRemaining, monoRemaining), 0L);
    }

    public final long getHardBlockRemainingMillis(Context context) {
        long monoRemaining;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean sameBoot = false;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        long endsAtWall = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L);
        if (endsAtWall <= 0) {
            return 0L;
        }
        long wallRemaining = endsAtWall - System.currentTimeMillis();
        long monoTarget = prefs.getLong(KEY_HARD_BLOCK_MONO_TARGET, 0L);
        int savedBoot = prefs.getInt(KEY_HARD_BLOCK_BOOT_COUNT, -1);
        if (savedBoot != -1 && savedBoot == getBootCount(context)) {
            sameBoot = true;
        }
        if (sameBoot && monoTarget > 0) {
            monoRemaining = monoTarget - SystemClock.elapsedRealtime();
        } else {
            monoRemaining = 0;
        }
        return RangesKt.coerceAtLeast(Math.max(wallRemaining, monoRemaining), 0L);
    }

    public final boolean isForceModeActive(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getRemainingMillis(context) > 0;
    }

    public final boolean isHardBlockLockActive(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getHardBlockRemainingMillis(context) > 0;
    }

    public final boolean isAnyLockActive(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isForceModeActive(context) || isHardBlockLockActive(context);
    }

    public final boolean clearExpiredLocksIfEnded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isAnyLockActive(context)) {
            return false;
        }
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        boolean hadForce = prefs.getLong(KEY_ENDS_AT_WALL, 0L) > 0;
        boolean hadHard = prefs.getLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L) > 0;
        if (!hadForce && !hadHard) {
            return false;
        }
        prefs.edit().putLong(KEY_ENDS_AT_WALL, 0L).putLong(KEY_MIN_BOOT_ELAPSED_TARGET, 0L).putLong(KEY_HARD_BLOCK_ENDS_AT_WALL, 0L).putLong(KEY_HARD_BLOCK_MONO_TARGET, 0L).apply();
        return true;
    }

    public final long getEffectiveLockRemainingMillis(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Math.max(getRemainingMillis(context), getHardBlockRemainingMillis(context));
    }

    public final String getRecoveryNote(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        String string = prefs.getString(KEY_RECOVERY_NOTE, DefaultSeedData.FORCE_MODE_RECOVERY_NOTE);
        return string == null ? DefaultSeedData.FORCE_MODE_RECOVERY_NOTE : string;
    }

    public final String formatMillis(long ms) {
        if (ms <= 0) {
            return "00:00:00";
        }
        long totalSec = ms / ((long) 1000);
        long j = 86400;
        long days = totalSec / j;
        long j2 = 3600;
        long hours = (totalSec % j) / j2;
        long j3 = 60;
        long mins = (totalSec % j2) / j3;
        long secs = totalSec % j3;
        if (days > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%dd %02dh %02dm", Arrays.copyOf(new Object[]{Long.valueOf(days), Long.valueOf(hours), Long.valueOf(mins)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(mins), Long.valueOf(secs)}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final String formatRemaining(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return formatMillis(getRemainingMillis(context));
    }

    public final String formatEffectiveLockRemaining(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return formatMillis(getEffectiveLockRemainingMillis(context));
    }
}
