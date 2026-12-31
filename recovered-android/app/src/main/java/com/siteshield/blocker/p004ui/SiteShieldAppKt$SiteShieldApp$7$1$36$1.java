package com.siteshield.blocker.p004ui;

import com.siteshield.blocker.data.ScheduleRuleEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$36$1 extends FunctionReferenceImpl implements Function1<ScheduleRuleEntity, Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$36$1(Object obj) {
        super(1, obj, MainViewModel.class, "updateCustomSchedule", "updateCustomSchedule(Lcom/siteshield/blocker/data/ScheduleRuleEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ScheduleRuleEntity scheduleRuleEntity) {
        invoke2(scheduleRuleEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ScheduleRuleEntity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainViewModel) this.receiver).updateCustomSchedule(p0);
    }
}
