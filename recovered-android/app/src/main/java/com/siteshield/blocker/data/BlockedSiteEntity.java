package com.siteshield.blocker.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003Jw\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\rHÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00062"}, m90d2 = {"Lcom/siteshield/blocker/data/BlockedSiteEntity;", "", "id", "", "domain", "", "category", "enabled", "", "includeSubdomains", "forceLocked", "hardBlockUntilMs", "dailyLimitMinutes", "", "usedMinutesToday", "blockedHits", "createdAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;ZZZJIIJJ)V", "getId", "()J", "getDomain", "()Ljava/lang/String;", "getCategory", "getEnabled", "()Z", "getIncludeSubdomains", "getForceLocked", "getHardBlockUntilMs", "getDailyLimitMinutes", "()I", "getUsedMinutesToday", "getBlockedHits", "getCreatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class BlockedSiteEntity {
    public static final int $stable = 0;
    private final long blockedHits;
    private final String category;
    private final long createdAt;
    private final int dailyLimitMinutes;
    private final String domain;
    private final boolean enabled;
    private final boolean forceLocked;
    private final long hardBlockUntilMs;
    private final long id;
    private final boolean includeSubdomains;
    private final int usedMinutesToday;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getBlockedHits() {
        return this.blockedHits;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIncludeSubdomains() {
        return this.includeSubdomains;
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

    public final BlockedSiteEntity copy(long id, String domain, String category, boolean enabled, boolean includeSubdomains, boolean forceLocked, long hardBlockUntilMs, int dailyLimitMinutes, int usedMinutesToday, long blockedHits, long createdAt) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(category, "category");
        return new BlockedSiteEntity(id, domain, category, enabled, includeSubdomains, forceLocked, hardBlockUntilMs, dailyLimitMinutes, usedMinutesToday, blockedHits, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockedSiteEntity)) {
            return false;
        }
        BlockedSiteEntity blockedSiteEntity = (BlockedSiteEntity) other;
        return this.id == blockedSiteEntity.id && Intrinsics.areEqual(this.domain, blockedSiteEntity.domain) && Intrinsics.areEqual(this.category, blockedSiteEntity.category) && this.enabled == blockedSiteEntity.enabled && this.includeSubdomains == blockedSiteEntity.includeSubdomains && this.forceLocked == blockedSiteEntity.forceLocked && this.hardBlockUntilMs == blockedSiteEntity.hardBlockUntilMs && this.dailyLimitMinutes == blockedSiteEntity.dailyLimitMinutes && this.usedMinutesToday == blockedSiteEntity.usedMinutesToday && this.blockedHits == blockedSiteEntity.blockedHits && this.createdAt == blockedSiteEntity.createdAt;
    }

    public int hashCode() {
        return (((((((((((((((((((Long.hashCode(this.id) * 31) + this.domain.hashCode()) * 31) + this.category.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.includeSubdomains)) * 31) + Boolean.hashCode(this.forceLocked)) * 31) + Long.hashCode(this.hardBlockUntilMs)) * 31) + Integer.hashCode(this.dailyLimitMinutes)) * 31) + Integer.hashCode(this.usedMinutesToday)) * 31) + Long.hashCode(this.blockedHits)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "BlockedSiteEntity(id=" + this.id + ", domain=" + this.domain + ", category=" + this.category + ", enabled=" + this.enabled + ", includeSubdomains=" + this.includeSubdomains + ", forceLocked=" + this.forceLocked + ", hardBlockUntilMs=" + this.hardBlockUntilMs + ", dailyLimitMinutes=" + this.dailyLimitMinutes + ", usedMinutesToday=" + this.usedMinutesToday + ", blockedHits=" + this.blockedHits + ", createdAt=" + this.createdAt + ")";
    }

    public BlockedSiteEntity(long id, String domain, String category, boolean enabled, boolean includeSubdomains, boolean forceLocked, long hardBlockUntilMs, int dailyLimitMinutes, int usedMinutesToday, long blockedHits, long createdAt) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(category, "category");
        this.id = id;
        this.domain = domain;
        this.category = category;
        this.enabled = enabled;
        this.includeSubdomains = includeSubdomains;
        this.forceLocked = forceLocked;
        this.hardBlockUntilMs = hardBlockUntilMs;
        this.dailyLimitMinutes = dailyLimitMinutes;
        this.usedMinutesToday = usedMinutesToday;
        this.blockedHits = blockedHits;
        this.createdAt = createdAt;
    }

    public /* synthetic */ BlockedSiteEntity(long j, String str, String str2, boolean z, boolean z2, boolean z3, long j2, int i, int i2, long j3, long j4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, str, (i3 & 4) != 0 ? "Custom" : str2, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? true : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? 0L : j2, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? 0L : j3, (i3 & 1024) != 0 ? System.currentTimeMillis() : j4);
    }

    public final long getId() {
        return this.id;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getCategory() {
        return this.category;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getIncludeSubdomains() {
        return this.includeSubdomains;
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

    public final long getBlockedHits() {
        return this.blockedHits;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
