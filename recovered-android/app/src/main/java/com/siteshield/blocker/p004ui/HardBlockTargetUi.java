package com.siteshield.blocker.p004ui;

import com.siteshield.blocker.data.BlockedAppEntity;
import com.siteshield.blocker.data.BlockedSiteEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m89d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, m90d2 = {"Lcom/siteshield/blocker/ui/HardBlockTargetUi;", "", "isApp", "", "label", "", "sublabel", "site", "Lcom/siteshield/blocker/data/BlockedSiteEntity;", "app", "Lcom/siteshield/blocker/data/BlockedAppEntity;", "pack", "Lcom/siteshield/blocker/ui/BuiltInCategoryPack;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/siteshield/blocker/data/BlockedSiteEntity;Lcom/siteshield/blocker/data/BlockedAppEntity;Lcom/siteshield/blocker/ui/BuiltInCategoryPack;)V", "()Z", "getLabel", "()Ljava/lang/String;", "getSublabel", "getSite", "()Lcom/siteshield/blocker/data/BlockedSiteEntity;", "getApp", "()Lcom/siteshield/blocker/data/BlockedAppEntity;", "getPack", "()Lcom/siteshield/blocker/ui/BuiltInCategoryPack;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
final /* data */ class HardBlockTargetUi {
    private final BlockedAppEntity app;
    private final boolean isApp;
    private final String label;
    private final BuiltInCategoryPack pack;
    private final BlockedSiteEntity site;
    private final String sublabel;

    public static /* synthetic */ HardBlockTargetUi copy$default(HardBlockTargetUi hardBlockTargetUi, boolean z, String str, String str2, BlockedSiteEntity blockedSiteEntity, BlockedAppEntity blockedAppEntity, BuiltInCategoryPack builtInCategoryPack, int i, Object obj) {
        if ((i & 1) != 0) {
            z = hardBlockTargetUi.isApp;
        }
        if ((i & 2) != 0) {
            str = hardBlockTargetUi.label;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = hardBlockTargetUi.sublabel;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            blockedSiteEntity = hardBlockTargetUi.site;
        }
        BlockedSiteEntity blockedSiteEntity2 = blockedSiteEntity;
        if ((i & 16) != 0) {
            blockedAppEntity = hardBlockTargetUi.app;
        }
        BlockedAppEntity blockedAppEntity2 = blockedAppEntity;
        if ((i & 32) != 0) {
            builtInCategoryPack = hardBlockTargetUi.pack;
        }
        return hardBlockTargetUi.copy(z, str3, str4, blockedSiteEntity2, blockedAppEntity2, builtInCategoryPack);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsApp() {
        return this.isApp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSublabel() {
        return this.sublabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BlockedSiteEntity getSite() {
        return this.site;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BlockedAppEntity getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BuiltInCategoryPack getPack() {
        return this.pack;
    }

    public final HardBlockTargetUi copy(boolean isApp, String label, String sublabel, BlockedSiteEntity site, BlockedAppEntity app, BuiltInCategoryPack pack) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sublabel, "sublabel");
        return new HardBlockTargetUi(isApp, label, sublabel, site, app, pack);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HardBlockTargetUi)) {
            return false;
        }
        HardBlockTargetUi hardBlockTargetUi = (HardBlockTargetUi) other;
        return this.isApp == hardBlockTargetUi.isApp && Intrinsics.areEqual(this.label, hardBlockTargetUi.label) && Intrinsics.areEqual(this.sublabel, hardBlockTargetUi.sublabel) && Intrinsics.areEqual(this.site, hardBlockTargetUi.site) && Intrinsics.areEqual(this.app, hardBlockTargetUi.app) && Intrinsics.areEqual(this.pack, hardBlockTargetUi.pack);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.isApp) * 31) + this.label.hashCode()) * 31) + this.sublabel.hashCode()) * 31) + (this.site == null ? 0 : this.site.hashCode())) * 31) + (this.app == null ? 0 : this.app.hashCode())) * 31) + (this.pack != null ? this.pack.hashCode() : 0);
    }

    public String toString() {
        return "HardBlockTargetUi(isApp=" + this.isApp + ", label=" + this.label + ", sublabel=" + this.sublabel + ", site=" + this.site + ", app=" + this.app + ", pack=" + this.pack + ")";
    }

    public HardBlockTargetUi(boolean isApp, String label, String sublabel, BlockedSiteEntity site, BlockedAppEntity app, BuiltInCategoryPack pack) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(sublabel, "sublabel");
        this.isApp = isApp;
        this.label = label;
        this.sublabel = sublabel;
        this.site = site;
        this.app = app;
        this.pack = pack;
    }

    public /* synthetic */ HardBlockTargetUi(boolean z, String str, String str2, BlockedSiteEntity blockedSiteEntity, BlockedAppEntity blockedAppEntity, BuiltInCategoryPack builtInCategoryPack, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, (i & 8) != 0 ? null : blockedSiteEntity, (i & 16) != 0 ? null : blockedAppEntity, (i & 32) != 0 ? null : builtInCategoryPack);
    }

    public final boolean isApp() {
        return this.isApp;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSublabel() {
        return this.sublabel;
    }

    public final BlockedSiteEntity getSite() {
        return this.site;
    }

    public final BlockedAppEntity getApp() {
        return this.app;
    }

    public final BuiltInCategoryPack getPack() {
        return this.pack;
    }
}
