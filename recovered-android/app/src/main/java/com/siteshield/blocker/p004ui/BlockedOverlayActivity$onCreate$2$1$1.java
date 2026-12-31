package com.siteshield.blocker.p004ui;

import androidx.compose.runtime.MutableLongState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: BlockedOverlayActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
@DebugMetadata(m99c = "com.siteshield.blocker.ui.BlockedOverlayActivity$onCreate$2$1$1", m100f = "BlockedOverlayActivity.kt", m101i = {}, m102l = {79}, m103m = "invokeSuspend", m104n = {}, m105s = {})
final class BlockedOverlayActivity$onCreate$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableLongState $nowMs$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockedOverlayActivity$onCreate$2$1$1(MutableLongState mutableLongState, Continuation<? super BlockedOverlayActivity$onCreate$2$1$1> continuation) {
        super(2, continuation);
        this.$nowMs$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockedOverlayActivity$onCreate$2$1$1(this.$nowMs$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BlockedOverlayActivity$onCreate$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        do {
            this.$nowMs$delegate.setLongValue(System.currentTimeMillis());
            this.label = 1;
        } while (DelayKt.delay(1000L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
