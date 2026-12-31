package com.siteshield.blocker.p004ui;

import com.siteshield.blocker.data.BlockedAppEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$24$1 extends FunctionReferenceImpl implements Function1<BlockedAppEntity, Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$24$1(Object obj) {
        super(1, obj, MainViewModel.class, "toggleApp", "toggleApp(Lcom/siteshield/blocker/data/BlockedAppEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BlockedAppEntity blockedAppEntity) {
        invoke2(blockedAppEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BlockedAppEntity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainViewModel) this.receiver).toggleApp(p0);
    }
}
