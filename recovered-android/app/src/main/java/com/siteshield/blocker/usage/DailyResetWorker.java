package com.siteshield.blocker.usage;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.siteshield.blocker.data.AppDatabase;
import com.siteshield.blocker.data.BlockerRepository;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DailyResetWorker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m89d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\f"}, m90d2 = {"Lcom/siteshield/blocker/usage/DailyResetWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class DailyResetWorker extends CoroutineWorker {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String WORK_NAME = "siteshield_midnight_allowance_reset";

    /* JADX INFO: renamed from: com.siteshield.blocker.usage.DailyResetWorker$doWork$1 */
    /* JADX INFO: compiled from: DailyResetWorker.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.usage.DailyResetWorker", m100f = "DailyResetWorker.kt", m101i = {}, m102l = {21}, m103m = "doWork", m104n = {}, m105s = {})
    static final class C24281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C24281(Continuation<? super C24281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DailyResetWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyResetWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        C24281 c24281;
        if (continuation instanceof C24281) {
            c24281 = (C24281) continuation;
            if ((c24281.label & Integer.MIN_VALUE) != 0) {
                c24281.label -= Integer.MIN_VALUE;
            } else {
                c24281 = new C24281(continuation);
            }
        } else {
            c24281 = new C24281(continuation);
        }
        Object $result = c24281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c24281.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppDatabase.Companion companion = AppDatabase.INSTANCE;
                Context applicationContext = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                BlockerRepository repository = new BlockerRepository(companion.getInstance(applicationContext));
                c24281.label = 1;
                if (repository.resetDailyUsageCounters(c24281) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }

    /* JADX INFO: compiled from: DailyResetWorker.kt */
    @Metadata(m89d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m90d2 = {"Lcom/siteshield/blocker/usage/DailyResetWorker$Companion;", "", "<init>", "()V", "WORK_NAME", "", "enqueue", "", "context", "Landroid/content/Context;", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void enqueue(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Calendar now = Calendar.getInstance();
            Calendar nextMidnight = Calendar.getInstance();
            nextMidnight.add(6, 1);
            nextMidnight.set(11, 0);
            nextMidnight.set(12, 1);
            nextMidnight.set(13, 0);
            nextMidnight.set(14, 0);
            long initialDelayMs = RangesKt.coerceAtLeast(nextMidnight.getTimeInMillis() - now.getTimeInMillis(), 60000L);
            TimeUnit repeatIntervalTimeUnit$iv = TimeUnit.HOURS;
            PeriodicWorkRequest request = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) DailyResetWorker.class, 24L, repeatIntervalTimeUnit$iv).setInitialDelay(initialDelayMs, TimeUnit.MILLISECONDS).build();
            WorkManager.Companion companion = WorkManager.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.getInstance(applicationContext).enqueueUniquePeriodicWork(DailyResetWorker.WORK_NAME, ExistingPeriodicWorkPolicy.KEEP, request);
        }
    }
}
