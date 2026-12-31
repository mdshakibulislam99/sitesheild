package com.siteshield.blocker.p004ui;

import androidx.compose.runtime.MutableLongState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
@DebugMetadata(m99c = "com.siteshield.blocker.ui.SiteShieldAppKt$SiteShieldApp$2$1", m100f = "SiteShieldApp.kt", m101i = {}, m102l = {320}, m103m = "invokeSuspend", m104n = {}, m105s = {})
final class SiteShieldAppKt$SiteShieldApp$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hasActiveCountdown;
    final /* synthetic */ MutableLongState $nowMs$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SiteShieldAppKt$SiteShieldApp$2$1(boolean z, MutableLongState mutableLongState, Continuation<? super SiteShieldAppKt$SiteShieldApp$2$1> continuation) {
        super(2, continuation);
        this.$hasActiveCountdown = z;
        this.$nowMs$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SiteShieldAppKt$SiteShieldApp$2$1(this.$hasActiveCountdown, this.$nowMs$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SiteShieldAppKt$SiteShieldApp$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0033 -> B:13:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            switch(r1) {
                case 0: goto L16;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L11:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r5
            goto L36
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.runtime.MutableLongState r1 = r5.$nowMs$delegate
            long r2 = java.lang.System.currentTimeMillis()
            com.siteshield.blocker.p004ui.SiteShieldAppKt.access$SiteShieldApp$lambda$24(r1, r2)
            r1 = r5
        L23:
            boolean r2 = r1.$hasActiveCountdown
            if (r2 == 0) goto L40
            r2 = r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r1.label = r3
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r0) goto L36
            return r0
        L36:
            androidx.compose.runtime.MutableLongState r2 = r1.$nowMs$delegate
            long r3 = java.lang.System.currentTimeMillis()
            com.siteshield.blocker.p004ui.SiteShieldAppKt.access$SiteShieldApp$lambda$24(r2, r3)
            goto L23
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.siteshield.blocker.p004ui.SiteShieldAppKt$SiteShieldApp$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
