package com.siteshield.blocker.p004ui;

import com.siteshield.blocker.data.BlockedSiteEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$22$1 extends FunctionReferenceImpl implements Function1<BlockedSiteEntity, Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$22$1(Object obj) {
        super(1, obj, MainViewModel.class, "deleteSite", "deleteSite(Lcom/siteshield/blocker/data/BlockedSiteEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BlockedSiteEntity blockedSiteEntity) {
        invoke2(blockedSiteEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BlockedSiteEntity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainViewModel) this.receiver).deleteSite(p0);
    }
}
