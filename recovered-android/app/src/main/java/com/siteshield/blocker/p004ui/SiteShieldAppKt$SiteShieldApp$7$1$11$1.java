package com.siteshield.blocker.p004ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$11$1 extends FunctionReferenceImpl implements Function0<Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$11$1(Object obj) {
        super(0, obj, MainViewModel.class, "checkInRecoveryStreak", "checkInRecoveryStreak()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MainViewModel) this.receiver).checkInRecoveryStreak();
    }
}
