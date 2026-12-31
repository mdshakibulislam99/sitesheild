package com.siteshield.blocker.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, m90d2 = {"Lcom/siteshield/blocker/data/BlockedKeywordEntity;", "", "id", "", "keyword", "", "enabled", "", "forceLocked", "matchedHits", "<init>", "(JLjava/lang/String;ZZJ)V", "getId", "()J", "getKeyword", "()Ljava/lang/String;", "getEnabled", "()Z", "getForceLocked", "getMatchedHits", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class BlockedKeywordEntity {
    public static final int $stable = 0;
    private final boolean enabled;
    private final boolean forceLocked;
    private final long id;
    private final String keyword;
    private final long matchedHits;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKeyword() {
        return this.keyword;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getForceLocked() {
        return this.forceLocked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMatchedHits() {
        return this.matchedHits;
    }

    public final BlockedKeywordEntity copy(long id, String keyword, boolean enabled, boolean forceLocked, long matchedHits) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return new BlockedKeywordEntity(id, keyword, enabled, forceLocked, matchedHits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockedKeywordEntity)) {
            return false;
        }
        BlockedKeywordEntity blockedKeywordEntity = (BlockedKeywordEntity) other;
        return this.id == blockedKeywordEntity.id && Intrinsics.areEqual(this.keyword, blockedKeywordEntity.keyword) && this.enabled == blockedKeywordEntity.enabled && this.forceLocked == blockedKeywordEntity.forceLocked && this.matchedHits == blockedKeywordEntity.matchedHits;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.keyword.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.forceLocked)) * 31) + Long.hashCode(this.matchedHits);
    }

    public String toString() {
        return "BlockedKeywordEntity(id=" + this.id + ", keyword=" + this.keyword + ", enabled=" + this.enabled + ", forceLocked=" + this.forceLocked + ", matchedHits=" + this.matchedHits + ")";
    }

    public BlockedKeywordEntity(long id, String keyword, boolean enabled, boolean forceLocked, long matchedHits) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.id = id;
        this.keyword = keyword;
        this.enabled = enabled;
        this.forceLocked = forceLocked;
        this.matchedHits = matchedHits;
    }

    public /* synthetic */ BlockedKeywordEntity(long j, String str, boolean z, boolean z2, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? 0L : j2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getForceLocked() {
        return this.forceLocked;
    }

    public final long getMatchedHits() {
        return this.matchedHits;
    }
}
