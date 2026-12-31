package com.siteshield.blocker.data;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\rHÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006/"}, m90d2 = {"Lcom/siteshield/blocker/data/BlockedAppEntity;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "", "packageName", "category", "enabled", "", "forceLocked", "hardBlockUntilMs", "dailyLimitMinutes", "", "usedMinutesToday", "blockedLaunches", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZJIIJ)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getPackageName", "getCategory", "getEnabled", "()Z", "getForceLocked", "getHardBlockUntilMs", "getDailyLimitMinutes", "()I", "getUsedMinutesToday", "getBlockedLaunches", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class BlockedAppEntity {
    public static final int $stable = 0;
    private final long blockedLaunches;
    private final String category;
    private final int dailyLimitMinutes;
    private final boolean enabled;
    private final boolean forceLocked;
    private final long hardBlockUntilMs;
    private final long id;
    private final String name;
    private final String packageName;
    private final int usedMinutesToday;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getBlockedLaunches() {
        return this.blockedLaunches;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getForceLocked() {
        return this.forceLocked;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getHardBlockUntilMs() {
        return this.hardBlockUntilMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDailyLimitMinutes() {
        return this.dailyLimitMinutes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUsedMinutesToday() {
        return this.usedMinutesToday;
    }

    public final BlockedAppEntity copy(long id, String name, String packageName, String category, boolean enabled, boolean forceLocked, long hardBlockUntilMs, int dailyLimitMinutes, int usedMinutesToday, long blockedLaunches) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(category, "category");
        return new BlockedAppEntity(id, name, packageName, category, enabled, forceLocked, hardBlockUntilMs, dailyLimitMinutes, usedMinutesToday, blockedLaunches);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockedAppEntity)) {
            return false;
        }
        BlockedAppEntity blockedAppEntity = (BlockedAppEntity) other;
        return this.id == blockedAppEntity.id && Intrinsics.areEqual(this.name, blockedAppEntity.name) && Intrinsics.areEqual(this.packageName, blockedAppEntity.packageName) && Intrinsics.areEqual(this.category, blockedAppEntity.category) && this.enabled == blockedAppEntity.enabled && this.forceLocked == blockedAppEntity.forceLocked && this.hardBlockUntilMs == blockedAppEntity.hardBlockUntilMs && this.dailyLimitMinutes == blockedAppEntity.dailyLimitMinutes && this.usedMinutesToday == blockedAppEntity.usedMinutesToday && this.blockedLaunches == blockedAppEntity.blockedLaunches;
    }

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.category.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.forceLocked)) * 31) + Long.hashCode(this.hardBlockUntilMs)) * 31) + Integer.hashCode(this.dailyLimitMinutes)) * 31) + Integer.hashCode(this.usedMinutesToday)) * 31) + Long.hashCode(this.blockedLaunches);
    }

    public String toString() {
        return "BlockedAppEntity(id=" + this.id + ", name=" + this.name + ", packageName=" + this.packageName + ", category=" + this.category + ", enabled=" + this.enabled + ", forceLocked=" + this.forceLocked + ", hardBlockUntilMs=" + this.hardBlockUntilMs + ", dailyLimitMinutes=" + this.dailyLimitMinutes + ", usedMinutesToday=" + this.usedMinutesToday + ", blockedLaunches=" + this.blockedLaunches + ")";
    }

    public BlockedAppEntity(long id, String name, String packageName, String category, boolean enabled, boolean forceLocked, long hardBlockUntilMs, int dailyLimitMinutes, int usedMinutesToday, long blockedLaunches) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(category, "category");
        this.id = id;
        this.name = name;
        this.packageName = packageName;
        this.category = category;
        this.enabled = enabled;
        this.forceLocked = forceLocked;
        this.hardBlockUntilMs = hardBlockUntilMs;
        this.dailyLimitMinutes = dailyLimitMinutes;
        this.usedMinutesToday = usedMinutesToday;
        this.blockedLaunches = blockedLaunches;
    }

    public /* synthetic */ BlockedAppEntity(long j, String str, String str2, String str3, boolean z, boolean z2, long j2, int i, int i2, long j3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, str, str2, (i3 & 8) != 0 ? "Social" : str3, (i3 & 16) != 0 ? true : z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? 0L : j2, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? 0L : j3);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getCategory() {
        return this.category;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getForceLocked() {
        return this.forceLocked;
    }

    public final long getHardBlockUntilMs() {
        return this.hardBlockUntilMs;
    }

    public final int getDailyLimitMinutes() {
        return this.dailyLimitMinutes;
    }

    public final int getUsedMinutesToday() {
        return this.usedMinutesToday;
    }

    public final long getBlockedLaunches() {
        return this.blockedLaunches;
    }
}
