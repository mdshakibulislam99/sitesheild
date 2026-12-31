package com.siteshield.blocker;

import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver;
import com.siteshield.blocker.data.ForceModePrefs;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
@DebugMetadata(m99c = "com.siteshield.blocker.MainActivity$onCreate$1$2$1", m100f = "MainActivity.kt", m101i = {}, m102l = {113}, m103m = "invokeSuspend", m104n = {}, m105s = {})
final class MainActivity$onCreate$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $needsLockTicker;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$1$2$1(boolean z, MainActivity mainActivity, Continuation<? super MainActivity$onCreate$1$2$1> continuation) {
        super(2, continuation);
        this.$needsLockTicker = z;
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$onCreate$1$2$1(this.$needsLockTicker, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (this.$needsLockTicker) {
            if (ShieldDeviceAdminReceiver.INSTANCE.syncAutoReleaseIfUnlocked(this.this$0)) {
                this.this$0.deviceAdminActive.setValue(Boxing.boxBoolean(ShieldDeviceAdminReceiver.INSTANCE.isAdminActive(this.this$0)));
            }
            boolean nextForce = ForceModePrefs.INSTANCE.isForceModeActive(this.this$0);
            if (((Boolean) this.this$0.forceModeActive.getValue()).booleanValue() != nextForce) {
                this.this$0.forceModeActive.setValue(Boxing.boxBoolean(nextForce));
            }
            String nextForceRem = ForceModePrefs.INSTANCE.formatRemaining(this.this$0);
            if (!Intrinsics.areEqual(this.this$0.forceRemainingText.getValue(), nextForceRem)) {
                this.this$0.forceRemainingText.setValue(nextForceRem);
            }
            boolean nextHard = ForceModePrefs.INSTANCE.isHardBlockLockActive(this.this$0);
            if (((Boolean) this.this$0.hardBlockAntiUninstallActive.getValue()).booleanValue() != nextHard) {
                this.this$0.hardBlockAntiUninstallActive.setValue(Boxing.boxBoolean(nextHard));
            }
            String nextEffRem = ForceModePrefs.INSTANCE.formatEffectiveLockRemaining(this.this$0);
            if (!Intrinsics.areEqual(this.this$0.effectiveLockRemainingText.getValue(), nextEffRem)) {
                this.this$0.effectiveLockRemainingText.setValue(nextEffRem);
            }
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
