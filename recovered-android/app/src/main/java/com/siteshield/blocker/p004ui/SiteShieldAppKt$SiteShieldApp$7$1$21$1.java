package com.siteshield.blocker.p004ui;

import com.siteshield.blocker.data.BlockedSiteEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$21$1 extends FunctionReferenceImpl implements Function2<BlockedSiteEntity, Integer, Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$21$1(Object obj) {
        super(2, obj, MainViewModel.class, "setSiteDailyLimit", "setSiteDailyLimit(Lcom/siteshield/blocker/data/BlockedSiteEntity;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(BlockedSiteEntity blockedSiteEntity, Integer num) {
        invoke(blockedSiteEntity, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BlockedSiteEntity p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainViewModel) this.receiver).setSiteDailyLimit(p0, p1);
    }
}
