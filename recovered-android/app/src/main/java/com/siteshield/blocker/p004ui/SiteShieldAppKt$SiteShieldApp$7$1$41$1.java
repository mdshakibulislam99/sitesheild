package com.siteshield.blocker.p004ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$41$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$41$1(Object obj) {
        super(1, obj, MainViewModel.class, "setScheduleOnlyMode", "setScheduleOnlyMode(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean p0) {
        ((MainViewModel) this.receiver).setScheduleOnlyMode(p0);
    }
}
