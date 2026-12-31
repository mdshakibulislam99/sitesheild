package com.siteshield.blocker.data;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
@DebugMetadata(m99c = "com.siteshield.blocker.data.AppDatabase$Companion$getInstance$1$instance$1$onCreate$1", m100f = "AppDatabase.kt", m101i = {0, 1, 2}, m102l = {MotionEventCompat.AXIS_GENERIC_12, MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_14, MotionEventCompat.AXIS_GENERIC_15}, m103m = "invokeSuspend", m104n = {"dao", "dao", "dao"}, m105s = {"L$0", "L$0", "L$0"})
final class AppDatabase$Companion$getInstance$1$instance$1$onCreate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppDatabase$Companion$getInstance$1$instance$1$onCreate$1(Context context, Continuation<? super AppDatabase$Companion$getInstance$1$instance$1$onCreate$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppDatabase$Companion$getInstance$1$instance$1$onCreate$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppDatabase$Companion$getInstance$1$instance$1$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        BlockedSiteDao dao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                dao = AppDatabase.INSTANCE.getInstance(this.$context).blockedSiteDao();
                this.L$0 = dao;
                this.label = 1;
                if (dao.insertAllSites(DefaultSeedData.INSTANCE.getInitialBlockedSites(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = dao;
                this.label = 2;
                if (dao.insertAllApps(DefaultSeedData.INSTANCE.getInitialBlockedApps(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = dao;
                this.label = 3;
                if (dao.insertAllKeywords(DefaultSeedData.INSTANCE.getInitialKeywords(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = null;
                this.label = 4;
                if (dao.insertSchedules(DefaultSeedData.INSTANCE.getInitialSchedules(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                dao = (BlockedSiteDao) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = dao;
                this.label = 2;
                if (dao.insertAllApps(DefaultSeedData.INSTANCE.getInitialBlockedApps(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = dao;
                this.label = 3;
                if (dao.insertAllKeywords(DefaultSeedData.INSTANCE.getInitialKeywords(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = null;
                this.label = 4;
                if (dao.insertSchedules(DefaultSeedData.INSTANCE.getInitialSchedules(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                dao = (BlockedSiteDao) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = dao;
                this.label = 3;
                if (dao.insertAllKeywords(DefaultSeedData.INSTANCE.getInitialKeywords(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = null;
                this.label = 4;
                if (dao.insertSchedules(DefaultSeedData.INSTANCE.getInitialSchedules(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                dao = (BlockedSiteDao) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = null;
                this.label = 4;
                if (dao.insertSchedules(DefaultSeedData.INSTANCE.getInitialSchedules(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
