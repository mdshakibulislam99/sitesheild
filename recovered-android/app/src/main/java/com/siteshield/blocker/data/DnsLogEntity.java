package com.siteshield.blocker.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, m90d2 = {"Lcom/siteshield/blocker/data/DnsLogEntity;", "", "id", "", "domain", "", "blocked", "", "matchedRule", "timestamp", "<init>", "(JLjava/lang/String;ZLjava/lang/String;J)V", "getId", "()J", "getDomain", "()Ljava/lang/String;", "getBlocked", "()Z", "getMatchedRule", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class DnsLogEntity {
    public static final int $stable = 0;
    private final boolean blocked;
    private final String domain;
    private final long id;
    private final String matchedRule;
    private final long timestamp;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getBlocked() {
        return this.blocked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMatchedRule() {
        return this.matchedRule;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final DnsLogEntity copy(long id, String domain, boolean blocked, String matchedRule, long timestamp) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        return new DnsLogEntity(id, domain, blocked, matchedRule, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsLogEntity)) {
            return false;
        }
        DnsLogEntity dnsLogEntity = (DnsLogEntity) other;
        return this.id == dnsLogEntity.id && Intrinsics.areEqual(this.domain, dnsLogEntity.domain) && this.blocked == dnsLogEntity.blocked && Intrinsics.areEqual(this.matchedRule, dnsLogEntity.matchedRule) && this.timestamp == dnsLogEntity.timestamp;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.domain.hashCode()) * 31) + Boolean.hashCode(this.blocked)) * 31) + (this.matchedRule == null ? 0 : this.matchedRule.hashCode())) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "DnsLogEntity(id=" + this.id + ", domain=" + this.domain + ", blocked=" + this.blocked + ", matchedRule=" + this.matchedRule + ", timestamp=" + this.timestamp + ")";
    }

    public DnsLogEntity(long id, String domain, boolean blocked, String matchedRule, long timestamp) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.id = id;
        this.domain = domain;
        this.blocked = blocked;
        this.matchedRule = matchedRule;
        this.timestamp = timestamp;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DnsLogEntity(long j, String str, boolean z, String str2, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j3;
        long jCurrentTimeMillis;
        if ((i & 1) == 0) {
            j3 = j;
        } else {
            j3 = 0;
        }
        if ((i & 16) == 0) {
            jCurrentTimeMillis = j2;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this(j3, str, z, str2, jCurrentTimeMillis);
    }

    public final long getId() {
        return this.id;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final boolean getBlocked() {
        return this.blocked;
    }

    public final String getMatchedRule() {
        return this.matchedRule;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
