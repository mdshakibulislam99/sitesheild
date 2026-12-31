package com.siteshield.blocker.usage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.siteshield.blocker.C2261R;
import com.siteshield.blocker.MainActivity;
import com.siteshield.blocker.data.AppDatabase;
import com.siteshield.blocker.data.BlockerRepository;
import com.siteshield.blocker.data.ForceModePrefs;
import com.siteshield.blocker.p004ui.BlockedOverlayActivity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: UsageGuardService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m89d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0002J*\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u000bH\u0002J\b\u0010\u001f\u001a\u00020\u000fH\u0002J\b\u0010 \u001a\u00020\u000fH\u0016J\b\u0010!\u001a\u00020\u000fH\u0002J\b\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m90d2 = {"Lcom/siteshield/blocker/usage/UsageGuardService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "monitorJob", "Lkotlinx/coroutines/Job;", "repository", "Lcom/siteshield/blocker/data/BlockerRepository;", "lastBlockedTimestamp", "", "currentForegroundPkg", "", "onCreate", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "startGuard", "launchOverlay", "host", "rule", "isForceTamper", "", "itemHardBlockUntilMs", "stopGuard", "onDestroy", "createNotificationChannel", "buildNotification", "Landroid/app/Notification;", "Companion", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class UsageGuardService extends Service {
    public static final String ACTION_START = "com.siteshield.blocker.START_USAGE_GUARD";
    public static final String ACTION_STOP = "com.siteshield.blocker.STOP_USAGE_GUARD";
    private static final String CHANNEL_ID = "siteshield_usage_guard_channel";
    private static final int NOTIFICATION_ID = 1002;
    private String currentForegroundPkg;
    private long lastBlockedTimestamp;
    private Job monitorJob;
    private BlockerRepository repository;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MutableStateFlow<Boolean> _isRunning = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isRunning = FlowKt.asStateFlow(_isRunning);

    /* JADX INFO: compiled from: UsageGuardService.kt */
    @Metadata(m89d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m90d2 = {"Lcom/siteshield/blocker/usage/UsageGuardService$Companion;", "", "<init>", "()V", "ACTION_START", "", "ACTION_STOP", "CHANNEL_ID", "NOTIFICATION_ID", "", "_isRunning", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isRunning", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StateFlow<Boolean> isRunning() {
            return UsageGuardService.isRunning;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        AppDatabase.Companion companion = AppDatabase.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.repository = new BlockerRepository(companion.getInstance(applicationContext));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case 676653007:
                    if (action.equals(ACTION_STOP)) {
                        ForceModePrefs forceModePrefs = ForceModePrefs.INSTANCE;
                        Context applicationContext = getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        if (forceModePrefs.isAnyLockActive(applicationContext)) {
                            return 1;
                        }
                        stopGuard();
                        return 2;
                    }
                    break;
            }
        }
        startGuard();
        return 1;
    }

    private final void startGuard() {
        if (_isRunning.getValue().booleanValue()) {
            return;
        }
        if (!UsageTracker.INSTANCE.hasUsageAccessPermission(this)) {
            stopSelf();
            return;
        }
        createNotificationChannel();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1002, buildNotification(), 1073741824);
        } else {
            startForeground(1002, buildNotification());
        }
        _isRunning.setValue(true);
        this.monitorJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C24291(null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.usage.UsageGuardService$startGuard$1 */
    /* JADX INFO: compiled from: UsageGuardService.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.usage.UsageGuardService$startGuard$1", m100f = "UsageGuardService.kt", m101i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, m102l = {124, WorkQueueKt.MASK, 138}, m103m = "invokeSuspend", m104n = {"$this$launch", "usm", NotificationCompat.CATEGORY_EVENT, "lastQueryEnd", "now", "$this$launch", "usm", NotificationCompat.CATEGORY_EVENT, "blockedApp", "lastQueryEnd", "$this$launch", "usm", NotificationCompat.CATEGORY_EVENT, "lastQueryEnd"}, m105s = {"L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class C24291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C24291(Continuation<? super C24291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24291 c24291 = UsageGuardService.this.new C24291(continuation);
            c24291.L$0 = obj;
            return c24291;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C24291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:84|22|23|88|24|(4:27|(3:91|29|94)(1:93)|92|25)|90|30|(1:36)(1:35)|(1:65)(4:40|(1:42)|43|(1:45)(4:46|86|47|(1:62)(4:51|(1:53)|54|(1:56)(4:57|78|58|59))))|71|(1:73)(6:74|75|18|(1:20)|76|77)) */
        /* JADX WARN: Can't wrap try/catch for region: R(4:46|86|47|(1:62)(4:51|(1:53)|54|(1:56)(4:57|78|58|59))) */
        /* JADX WARN: Can't wrap try/catch for region: R(4:57|78|58|59) */
        /* JADX WARN: Code duplicated, block: B:20:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:73:0x01ec A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:74:0x01ed  */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x01b9, code lost:
        
            r6 = r1;
            r7 = r9;
            r9 = r11;
            r10 = r12;
            r11 = r13;
            r12 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x01c8, code lost:
        
            r6 = r26;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01ed -> B:75:0x01f2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 520
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.siteshield.blocker.usage.UsageGuardService.C24291.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static /* synthetic */ void launchOverlay$default(UsageGuardService usageGuardService, String str, String str2, boolean z, long j, int i, Object obj) {
        long j2;
        if ((i & 8) == 0) {
            j2 = j;
        } else {
            j2 = 0;
        }
        usageGuardService.launchOverlay(str, str2, z, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchOverlay(String host, String rule, boolean isForceTamper, long itemHardBlockUntilMs) {
        Intent blockIntent = new Intent(getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
        blockIntent.addFlags(872546304);
        blockIntent.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, host);
        blockIntent.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, rule);
        blockIntent.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, isForceTamper);
        blockIntent.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, itemHardBlockUntilMs);
        startActivity(blockIntent);
    }

    private final void stopGuard() {
        _isRunning.setValue(false);
        Job job = this.monitorJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        stopForeground(1);
        stopSelf();
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopGuard();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "SiteShield App & Force Guard", 2);
        channel.setDescription("Blocks listed apps and guards Force Mode without using VPN");
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(channel);
    }

    private final Notification buildNotification() {
        PendingIntent openIntent = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        Notification notificationBuild = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("SiteShield Protection Active").setContentText("App & Force Guard running (VPN-free)").setSmallIcon(C2261R.drawable.ic_stat_siteshield).setOngoing(true).setContentIntent(openIntent).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }
}
