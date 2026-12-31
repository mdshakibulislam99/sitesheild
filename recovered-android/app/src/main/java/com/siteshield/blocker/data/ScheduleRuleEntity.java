package com.siteshield.blocker.data;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006("}, m90d2 = {"Lcom/siteshield/blocker/data/ScheduleRuleEntity;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "", "enabled", "", "daysCsv", "startTime", "endTime", "categoriesCsv", "customDomainsCsv", "<init>", "(JLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getEnabled", "()Z", "getDaysCsv", "getStartTime", "getEndTime", "getCategoriesCsv", "getCustomDomainsCsv", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class ScheduleRuleEntity {
    public static final int $stable = 0;
    private final String categoriesCsv;
    private final String customDomainsCsv;
    private final String daysCsv;
    private final boolean enabled;
    private final String endTime;
    private final long id;
    private final String name;
    private final String startTime;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDaysCsv() {
        return this.daysCsv;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCategoriesCsv() {
        return this.categoriesCsv;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCustomDomainsCsv() {
        return this.customDomainsCsv;
    }

    public final ScheduleRuleEntity copy(long id, String name, boolean enabled, String daysCsv, String startTime, String endTime, String categoriesCsv, String customDomainsCsv) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(daysCsv, "daysCsv");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(categoriesCsv, "categoriesCsv");
        Intrinsics.checkNotNullParameter(customDomainsCsv, "customDomainsCsv");
        return new ScheduleRuleEntity(id, name, enabled, daysCsv, startTime, endTime, categoriesCsv, customDomainsCsv);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduleRuleEntity)) {
            return false;
        }
        ScheduleRuleEntity scheduleRuleEntity = (ScheduleRuleEntity) other;
        return this.id == scheduleRuleEntity.id && Intrinsics.areEqual(this.name, scheduleRuleEntity.name) && this.enabled == scheduleRuleEntity.enabled && Intrinsics.areEqual(this.daysCsv, scheduleRuleEntity.daysCsv) && Intrinsics.areEqual(this.startTime, scheduleRuleEntity.startTime) && Intrinsics.areEqual(this.endTime, scheduleRuleEntity.endTime) && Intrinsics.areEqual(this.categoriesCsv, scheduleRuleEntity.categoriesCsv) && Intrinsics.areEqual(this.customDomainsCsv, scheduleRuleEntity.customDomainsCsv);
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.daysCsv.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.categoriesCsv.hashCode()) * 31) + this.customDomainsCsv.hashCode();
    }

    public String toString() {
        return "ScheduleRuleEntity(id=" + this.id + ", name=" + this.name + ", enabled=" + this.enabled + ", daysCsv=" + this.daysCsv + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", categoriesCsv=" + this.categoriesCsv + ", customDomainsCsv=" + this.customDomainsCsv + ")";
    }

    public ScheduleRuleEntity(long id, String name, boolean enabled, String daysCsv, String startTime, String endTime, String categoriesCsv, String customDomainsCsv) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(daysCsv, "daysCsv");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(categoriesCsv, "categoriesCsv");
        Intrinsics.checkNotNullParameter(customDomainsCsv, "customDomainsCsv");
        this.id = id;
        this.name = name;
        this.enabled = enabled;
        this.daysCsv = daysCsv;
        this.startTime = startTime;
        this.endTime = endTime;
        this.categoriesCsv = categoriesCsv;
        this.customDomainsCsv = customDomainsCsv;
    }

    public /* synthetic */ ScheduleRuleEntity(long j, String str, boolean z, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, (i & 4) != 0 ? true : z, str2, str3, str4, (i & 64) != 0 ? "" : str5, (i & 128) != 0 ? "" : str6);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getDaysCsv() {
        return this.daysCsv;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getCategoriesCsv() {
        return this.categoriesCsv;
    }

    public final String getCustomDomainsCsv() {
        return this.customDomainsCsv;
    }
}
