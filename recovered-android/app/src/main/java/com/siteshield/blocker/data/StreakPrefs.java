package com.siteshield.blocker.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreakPrefs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m90d2 = {"Lcom/siteshield/blocker/data/StreakPrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_CURRENT", "KEY_BEST", "KEY_GOAL", "KEY_LAST_DATE", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "todayKey", "getSnapshot", "Lcom/siteshield/blocker/data/StreakSnapshot;", "checkInToday", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class StreakPrefs {
    public static final int $stable = 0;
    public static final StreakPrefs INSTANCE = new StreakPrefs();
    private static final String KEY_BEST = "best_days";
    private static final String KEY_CURRENT = "current_days";
    private static final String KEY_GOAL = "goal_days";
    private static final String KEY_LAST_DATE = "last_checkin_date";
    private static final String PREFS_NAME = "siteshield_recovery_streak";

    private StreakPrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
    }

    private final String todayKey() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final StreakSnapshot getSnapshot(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences p = prefs(context);
        int current = p.getInt(KEY_CURRENT, 5);
        int best = p.getInt(KEY_BEST, 14);
        int goal = p.getInt(KEY_GOAL, 30);
        String string = p.getString(KEY_LAST_DATE, "");
        String last = string != null ? string : "";
        return new StreakSnapshot(current, Math.max(best, current), goal, Intrinsics.areEqual(last, todayKey()));
    }

    public final StreakSnapshot checkInToday(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String today = todayKey();
        SharedPreferences p = prefs(context);
        String string = p.getString(KEY_LAST_DATE, "");
        String last = string != null ? string : "";
        if (Intrinsics.areEqual(last, today)) {
            return getSnapshot(context);
        }
        int nextCurrent = p.getInt(KEY_CURRENT, 5) + 1;
        int nextBest = Math.max(p.getInt(KEY_BEST, 14), nextCurrent);
        p.edit().putInt(KEY_CURRENT, nextCurrent).putInt(KEY_BEST, nextBest).putString(KEY_LAST_DATE, today).apply();
        return getSnapshot(context);
    }
}
