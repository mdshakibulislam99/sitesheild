package com.siteshield.blocker.usage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InstalledAppsProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m89d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m90d2 = {"Lcom/siteshield/blocker/usage/InstalledAppsProvider;", "", "<init>", "()V", "loadLaunchableApps", "", "Lcom/siteshield/blocker/usage/InstalledAppInfo;", "context", "Landroid/content/Context;", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class InstalledAppsProvider {
    public static final int $stable = 0;
    public static final InstalledAppsProvider INSTANCE = new InstalledAppsProvider();

    private InstalledAppsProvider() {
    }

    public final List<InstalledAppInfo> loadLaunchableApps(Context context) {
        InstalledAppInfo installedAppInfo;
        String pkg;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        PackageManager pm = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(pm, "getPackageManager(...)");
        Intent mainIntent = new Intent("android.intent.action.MAIN", (Uri) null);
        mainIntent.addCategory("android.intent.category.LAUNCHER");
        Iterable iterableQueryIntentActivities = pm.queryIntentActivities(mainIntent, 0);
        Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
        Iterable $this$mapNotNull$iv = iterableQueryIntentActivities;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ResolveInfo info = (ResolveInfo) element$iv$iv$iv;
            ActivityInfo activityInfo = info.activityInfo;
            if (activityInfo == null || (pkg = activityInfo.packageName) == null) {
                installedAppInfo = null;
            } else {
                mainIntent = mainIntent;
                if (Intrinsics.areEqual(pkg, context.getPackageName())) {
                    pm = pm;
                    installedAppInfo = null;
                } else {
                    CharSequence charSequenceLoadLabel = info.loadLabel(pm);
                    String label = (charSequenceLoadLabel == null || (string = charSequenceLoadLabel.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
                    if (label == null) {
                        label = "";
                    }
                    if (StringsKt.isBlank(label)) {
                        pm = pm;
                        installedAppInfo = null;
                    } else {
                        pm = pm;
                        installedAppInfo = new InstalledAppInfo(label, pkg);
                    }
                }
            }
            if (installedAppInfo != null) {
                destination$iv$iv.add(installedAppInfo);
            }
            mainIntent = mainIntent;
            pm = pm;
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            InstalledAppInfo it = (InstalledAppInfo) e$iv;
            if (set$iv.add(it.getPackageName())) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        ArrayList $this$sortedBy$iv = $this$distinctBy$iv2;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.siteshield.blocker.usage.InstalledAppsProvider$loadLaunchableApps$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                InstalledAppInfo it2 = (InstalledAppInfo) t;
                String lowerCase = it2.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                InstalledAppInfo it3 = (InstalledAppInfo) t2;
                String lowerCase2 = it3.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
    }
}
