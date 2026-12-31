package com.siteshield.blocker.usage;

import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UsageTracker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m89d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, m90d2 = {"Lcom/siteshield/blocker/usage/UsageTracker;", "", "<init>", "()V", "hasUsageAccessPermission", "", "context", "Landroid/content/Context;", "isBatteryUnrestricted", "openUsageAccessSettings", "", "openBatteryOptimizationSettings", "getMinutesUsedToday", "", "packageName", "", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class UsageTracker {
    public static final int $stable = 0;
    public static final UsageTracker INSTANCE = new UsageTracker();

    private UsageTracker() {
    }

    public final boolean hasUsageAccessPermission(Context context) {
        int mode;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("appops");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
        AppOpsManager appOps = (AppOpsManager) systemService;
        if (Build.VERSION.SDK_INT >= 29) {
            mode = appOps.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName());
        } else {
            mode = appOps.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName());
        }
        return mode == 0;
    }

    public final boolean isBatteryUnrestricted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager pm = (PowerManager) systemService;
        return pm.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public final void openUsageAccessSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public final void openBatteryOptimizationSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            Intent $this$openBatteryOptimizationSettings_u24lambda_u242 = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            $this$openBatteryOptimizationSettings_u24lambda_u242.addFlags(268435456);
            context.startActivity($this$openBatteryOptimizationSettings_u24lambda_u242);
        }
    }

    public final int getMinutesUsedToday(Context context, String packageName) {
        long totalMs;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!hasUsageAccessPermission(context)) {
            return 0;
        }
        Object systemService = context.getSystemService("usagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
        UsageStatsManager manager = (UsageStatsManager) systemService;
        Calendar $this$getMinutesUsedToday_u24lambda_u243 = Calendar.getInstance();
        $this$getMinutesUsedToday_u24lambda_u243.set(11, 0);
        $this$getMinutesUsedToday_u24lambda_u243.set(12, 0);
        $this$getMinutesUsedToday_u24lambda_u243.set(13, 0);
        $this$getMinutesUsedToday_u24lambda_u243.set(14, 0);
        long startOfDay = $this$getMinutesUsedToday_u24lambda_u243.getTimeInMillis();
        long now = System.currentTimeMillis();
        Iterable iterableQueryUsageStats = manager.queryUsageStats(0, startOfDay, now);
        if (iterableQueryUsageStats != null) {
            Iterable $this$filter$iv = iterableQueryUsageStats;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                UsageStats it = (UsageStats) element$iv$iv;
                UsageStatsManager manager2 = manager;
                if (StringsKt.equals(it.getPackageName(), packageName, true)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                manager = manager2;
            }
            totalMs = 0;
            for (UsageStats it2 : (List) destination$iv$iv) {
                totalMs += it2.getTotalTimeInForeground();
            }
        } else {
            totalMs = 0;
        }
        return (int) (totalMs / 60000);
    }
}
