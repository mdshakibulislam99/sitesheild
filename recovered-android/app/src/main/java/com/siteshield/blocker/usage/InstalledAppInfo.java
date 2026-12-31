package com.siteshield.blocker.usage;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstalledAppsProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m89d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m90d2 = {"Lcom/siteshield/blocker/usage/InstalledAppInfo;", "", HintConstants.AUTOFILL_HINT_NAME, "", "packageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getPackageName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class InstalledAppInfo {
    public static final int $stable = 0;
    private final String name;
    private final String packageName;

    public static /* synthetic */ InstalledAppInfo copy$default(InstalledAppInfo installedAppInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = installedAppInfo.name;
        }
        if ((i & 2) != 0) {
            str2 = installedAppInfo.packageName;
        }
        return installedAppInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public final InstalledAppInfo copy(String name, String packageName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new InstalledAppInfo(name, packageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstalledAppInfo)) {
            return false;
        }
        InstalledAppInfo installedAppInfo = (InstalledAppInfo) other;
        return Intrinsics.areEqual(this.name, installedAppInfo.name) && Intrinsics.areEqual(this.packageName, installedAppInfo.packageName);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.packageName.hashCode();
    }

    public String toString() {
        return "InstalledAppInfo(name=" + this.name + ", packageName=" + this.packageName + ")";
    }

    public InstalledAppInfo(String name, String packageName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.name = name;
        this.packageName = packageName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }
}
