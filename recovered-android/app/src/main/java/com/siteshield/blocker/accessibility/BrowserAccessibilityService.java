package com.siteshield.blocker.accessibility;

import android.accessibilityservice.AccessibilityService;
import android.content.Context;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import com.siteshield.blocker.data.AppDatabase;
import com.siteshield.blocker.data.BlockedAppEntity;
import com.siteshield.blocker.data.BlockedSiteEntity;
import com.siteshield.blocker.data.BlockerRepository;
import com.siteshield.blocker.data.ForceModePrefs;
import com.siteshield.blocker.p004ui.BlockedOverlayActivity;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: BrowserAccessibilityService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m89d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001c\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0002J \u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\rH\u0002J\u001e\u0010$\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010%\u001a\u00020\u0011H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m90d2 = {"Lcom/siteshield/blocker/accessibility/BrowserAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "repository", "Lcom/siteshield/blocker/data/BlockerRepository;", "lastRedirectTimestamp", "", "browserUrlBarIds", "", "", "", "protectedSystemPackages", "", "onServiceConnected", "", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "isLikelyBrowserPackage", "", "pkg", "isTamperScreen", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "collectNodeText", "node", "depth", "", "triggerForceLockOverlay", "title", "detail", "extractUrlFromBrowser", "candidateViewIds", "extractFallbackBrowserUrl", "onInterrupt", "onDestroy", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class BrowserAccessibilityService extends AccessibilityService {
    public static final int $stable = 8;
    private long lastRedirectTimestamp;
    private BlockerRepository repository;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private final Map<String, List<String>> browserUrlBarIds = MapsKt.mapOf(TuplesKt.m97to("com.android.chrome", CollectionsKt.listOf("com.android.chrome:id/url_bar")), TuplesKt.m97to("com.chrome.beta", CollectionsKt.listOf("com.chrome.beta:id/url_bar")), TuplesKt.m97to("com.chrome.dev", CollectionsKt.listOf("com.chrome.dev:id/url_bar")), TuplesKt.m97to("org.mozilla.firefox", CollectionsKt.listOf((Object[]) new String[]{"org.mozilla.firefox:id/mozac_browser_toolbar_url_view", "org.mozilla.firefox:id/url_bar_title"})), TuplesKt.m97to("com.sec.android.app.sbrowser", CollectionsKt.listOf("com.sec.android.app.sbrowser:id/location_bar_edit_text")), TuplesKt.m97to("com.brave.browser", CollectionsKt.listOf("com.brave.browser:id/url_bar")), TuplesKt.m97to("com.microsoft.emmx", CollectionsKt.listOf("com.microsoft.emmx:id/url_bar")), TuplesKt.m97to("com.opera.browser", CollectionsKt.listOf("com.opera.browser:id/url_field")), TuplesKt.m97to("com.opera.mini.native", CollectionsKt.listOf("com.opera.mini.native:id/url_field")), TuplesKt.m97to("com.duckduckgo.mobile.android", CollectionsKt.listOf("com.duckduckgo.mobile.android:id/omnibarTextInput")), TuplesKt.m97to("com.vivaldi.browser", CollectionsKt.listOf("com.vivaldi.browser:id/url_bar")), TuplesKt.m97to("com.kiwibrowser.browser", CollectionsKt.listOf("com.kiwibrowser.browser:id/url_bar")), TuplesKt.m97to("com.android.browser", CollectionsKt.listOf((Object[]) new String[]{"com.android.browser:id/url", "com.android.browser:id/url_bar"})), TuplesKt.m97to("com.mi.globalbrowser", CollectionsKt.listOf((Object[]) new String[]{"com.mi.globalbrowser:id/url", "com.mi.globalbrowser:id/url_bar"})), TuplesKt.m97to("com.heytap.browser", CollectionsKt.listOf((Object[]) new String[]{"com.heytap.browser:id/url_bar", "com.heytap.browser:id/search_src_text"})), TuplesKt.m97to("com.coloros.browser", CollectionsKt.listOf("com.coloros.browser:id/url_bar")), TuplesKt.m97to("com.vivo.browser", CollectionsKt.listOf("com.vivo.browser:id/url_bar")), TuplesKt.m97to("com.UCMobile.intl", CollectionsKt.listOf("com.UCMobile.intl:id/url_bar")));
    private final Set<String> protectedSystemPackages = SetsKt.setOf((Object[]) new String[]{"com.android.settings", "com.google.android.packageinstaller", "com.android.packageinstaller", "com.miui.packageinstaller", "com.oplus.appdetail", "com.samsung.android.packageinstaller"});

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        AppDatabase.Companion companion = AppDatabase.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.repository = new BlockerRepository(companion.getInstance(applicationContext));
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        CharSequence packageName;
        String pkg;
        AccessibilityNodeInfo root;
        if (event == null || (packageName = event.getPackageName()) == null || (pkg = packageName.toString()) == null || (root = getRootInActiveWindow()) == null) {
            return;
        }
        boolean lockActive = ForceModePrefs.INSTANCE.isAnyLockActive(this);
        if (this.protectedSystemPackages.contains(pkg) && lockActive && isTamperScreen(root)) {
            String lockLabel = ForceModePrefs.INSTANCE.isForceModeActive(this) ? "Force Mode" : "Hard Block";
            triggerForceLockOverlay("Uninstall & Tamper Locked", lockLabel + " is active (" + ForceModePrefs.INSTANCE.formatEffectiveLockRemaining(this) + " remaining). SiteShield cannot be uninstalled, cleared, or disabled until your timer ends.");
            return;
        }
        boolean isKnownBrowser = this.browserUrlBarIds.keySet().contains(pkg);
        boolean isLikelyBrowser = isKnownBrowser || isLikelyBrowserPackage(pkg);
        if (!Intrinsics.areEqual(pkg, getPackageName()) && !isLikelyBrowser) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C22621(pkg, null), 3, null);
            return;
        }
        List<String> list = this.browserUrlBarIds.get(pkg);
        String rawUrl = list != null ? extractUrlFromBrowser(root, list) : null;
        if (rawUrl == null && (rawUrl = extractFallbackBrowserUrl$default(this, root, 0, 2, null)) == null) {
            return;
        }
        BlockerRepository blockerRepository = this.repository;
        if (blockerRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            blockerRepository = null;
        }
        String host = blockerRepository.normalizeDomain(rawUrl);
        if (!StringsKt.isBlank(host) && StringsKt.contains$default((CharSequence) host, (CharSequence) ".", false, 2, (Object) null)) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C22632(rawUrl, host, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.accessibility.BrowserAccessibilityService$onAccessibilityEvent$1 */
    /* JADX INFO: compiled from: BrowserAccessibilityService.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.accessibility.BrowserAccessibilityService$onAccessibilityEvent$1", m100f = "BrowserAccessibilityService.kt", m101i = {1}, m102l = {95, 100}, m103m = "invokeSuspend", m104n = {"blockedApp"}, m105s = {"L$0"})
    static final class C22621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $pkg;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22621(String str, Continuation<? super C22621> continuation) {
            super(2, continuation);
            this.$pkg = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserAccessibilityService.this.new C22621(this.$pkg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0053  */
        /* JADX WARN: Code duplicated, block: B:19:0x0056  */
        /* JADX WARN: Code duplicated, block: B:21:0x0068  */
        /* JADX WARN: Code duplicated, block: B:23:0x006b  */
        /* JADX WARN: Code duplicated, block: B:25:0x0078  */
        /* JADX WARN: Code duplicated, block: B:26:0x007c  */
        /* JADX WARN: Code duplicated, block: B:29:0x008a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x008b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            BlockedAppEntity blockedApp;
            long now;
            BlockerRepository blockerRepository;
            BlockedAppEntity blockedApp2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            BlockerRepository blockerRepository2 = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BlockerRepository blockerRepository3 = BrowserAccessibilityService.this.repository;
                    if (blockerRepository3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repository");
                        blockerRepository3 = null;
                    }
                    Context applicationContext = BrowserAccessibilityService.this.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.label = 1;
                    Object objFindBlockingApp = blockerRepository3.findBlockingApp(applicationContext, this.$pkg, this);
                    if (objFindBlockingApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objFindBlockingApp;
                    blockedApp = (BlockedAppEntity) $result;
                    if (blockedApp == null) {
                        return Unit.INSTANCE;
                    }
                    now = System.currentTimeMillis();
                    if (now - BrowserAccessibilityService.this.lastRedirectTimestamp < 1200) {
                        return Unit.INSTANCE;
                    }
                    BrowserAccessibilityService.this.lastRedirectTimestamp = now;
                    blockerRepository = BrowserAccessibilityService.this.repository;
                    if (blockerRepository == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repository");
                    } else {
                        blockerRepository2 = blockerRepository;
                    }
                    this.L$0 = blockedApp;
                    this.label = 2;
                    if (blockerRepository2.recordAppIntercept(blockedApp, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    blockedApp2 = blockedApp;
                    BrowserAccessibilityService.this.performGlobalAction(2);
                    Intent blockIntent = new Intent(BrowserAccessibilityService.this.getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
                    blockIntent.addFlags(335544320);
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, blockedApp2.getName());
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, blockedApp2.getPackageName());
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, blockedApp2.getHardBlockUntilMs());
                    BrowserAccessibilityService.this.startActivity(blockIntent);
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    blockedApp = (BlockedAppEntity) $result;
                    if (blockedApp == null) {
                        return Unit.INSTANCE;
                    }
                    now = System.currentTimeMillis();
                    if (now - BrowserAccessibilityService.this.lastRedirectTimestamp < 1200) {
                        return Unit.INSTANCE;
                    }
                    BrowserAccessibilityService.this.lastRedirectTimestamp = now;
                    blockerRepository = BrowserAccessibilityService.this.repository;
                    if (blockerRepository == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repository");
                    } else {
                        blockerRepository2 = blockerRepository;
                    }
                    this.L$0 = blockedApp;
                    this.label = 2;
                    if (blockerRepository2.recordAppIntercept(blockedApp, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    blockedApp2 = blockedApp;
                    BrowserAccessibilityService.this.performGlobalAction(2);
                    Intent blockIntent2 = new Intent(BrowserAccessibilityService.this.getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
                    blockIntent2.addFlags(335544320);
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, blockedApp2.getName());
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, blockedApp2.getPackageName());
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, blockedApp2.getHardBlockUntilMs());
                    BrowserAccessibilityService.this.startActivity(blockIntent2);
                    return Unit.INSTANCE;
                case 2:
                    blockedApp2 = (BlockedAppEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    BrowserAccessibilityService.this.performGlobalAction(2);
                    Intent blockIntent3 = new Intent(BrowserAccessibilityService.this.getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
                    blockIntent3.addFlags(335544320);
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, blockedApp2.getName());
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, blockedApp2.getPackageName());
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, blockedApp2.getHardBlockUntilMs());
                    BrowserAccessibilityService.this.startActivity(blockIntent3);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.accessibility.BrowserAccessibilityService$onAccessibilityEvent$2 */
    /* JADX INFO: compiled from: BrowserAccessibilityService.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.accessibility.BrowserAccessibilityService$onAccessibilityEvent$2", m100f = "BrowserAccessibilityService.kt", m101i = {1}, m102l = {124, 129}, m103m = "invokeSuspend", m104n = {"matched"}, m105s = {"L$0"})
    static final class C22632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $host;
        final /* synthetic */ String $rawUrl;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22632(String str, String str2, Continuation<? super C22632> continuation) {
            super(2, continuation);
            this.$rawUrl = str;
            this.$host = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserAccessibilityService.this.new C22632(this.$rawUrl, this.$host, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0052  */
        /* JADX WARN: Code duplicated, block: B:19:0x0055  */
        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
        /* JADX WARN: Code duplicated, block: B:23:0x006a  */
        /* JADX WARN: Code duplicated, block: B:25:0x0077  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        /* JADX WARN: Code duplicated, block: B:29:0x0091 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x0092  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            BlockedSiteEntity matched;
            long now;
            BlockerRepository blockerRepository;
            BlockedSiteEntity matched2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            BlockerRepository blockerRepository2 = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BlockerRepository blockerRepository3 = BrowserAccessibilityService.this.repository;
                    if (blockerRepository3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repository");
                        blockerRepository3 = null;
                    }
                    Context applicationContext = BrowserAccessibilityService.this.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.label = 1;
                    Object objFindBlockingRule = blockerRepository3.findBlockingRule(applicationContext, this.$rawUrl, this);
                    if (objFindBlockingRule == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objFindBlockingRule;
                    matched = (BlockedSiteEntity) $result;
                    if (matched == null) {
                        return Unit.INSTANCE;
                    }
                    now = System.currentTimeMillis();
                    if (now - BrowserAccessibilityService.this.lastRedirectTimestamp < 1200) {
                        return Unit.INSTANCE;
                    }
                    BrowserAccessibilityService.this.lastRedirectTimestamp = now;
                    blockerRepository = BrowserAccessibilityService.this.repository;
                    if (blockerRepository == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repository");
                    } else {
                        blockerRepository2 = blockerRepository;
                    }
                    this.L$0 = matched;
                    this.label = 2;
                    if (blockerRepository2.recordQuery(this.$host, true, matched.getDomain(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    matched2 = matched;
                    BrowserAccessibilityService.this.performGlobalAction(1);
                    Intent blockIntent = new Intent(BrowserAccessibilityService.this.getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
                    String str = this.$host;
                    blockIntent.addFlags(335544320);
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, str);
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, matched2.getDomain());
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                    blockIntent.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, matched2.getHardBlockUntilMs());
                    BrowserAccessibilityService.this.startActivity(blockIntent);
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    matched = (BlockedSiteEntity) $result;
                    if (matched == null) {
                        return Unit.INSTANCE;
                    }
                    now = System.currentTimeMillis();
                    if (now - BrowserAccessibilityService.this.lastRedirectTimestamp < 1200) {
                        return Unit.INSTANCE;
                    }
                    BrowserAccessibilityService.this.lastRedirectTimestamp = now;
                    blockerRepository = BrowserAccessibilityService.this.repository;
                    if (blockerRepository == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repository");
                    } else {
                        blockerRepository2 = blockerRepository;
                    }
                    this.L$0 = matched;
                    this.label = 2;
                    if (blockerRepository2.recordQuery(this.$host, true, matched.getDomain(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    matched2 = matched;
                    BrowserAccessibilityService.this.performGlobalAction(1);
                    Intent blockIntent2 = new Intent(BrowserAccessibilityService.this.getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
                    String str2 = this.$host;
                    blockIntent2.addFlags(335544320);
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, str2);
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, matched2.getDomain());
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                    blockIntent2.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, matched2.getHardBlockUntilMs());
                    BrowserAccessibilityService.this.startActivity(blockIntent2);
                    return Unit.INSTANCE;
                case 2:
                    matched2 = (BlockedSiteEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    BrowserAccessibilityService.this.performGlobalAction(1);
                    Intent blockIntent3 = new Intent(BrowserAccessibilityService.this.getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
                    String str3 = this.$host;
                    blockIntent3.addFlags(335544320);
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, str3);
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, matched2.getDomain());
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false);
                    blockIntent3.putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, matched2.getHardBlockUntilMs());
                    BrowserAccessibilityService.this.startActivity(blockIntent3);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final boolean isLikelyBrowserPackage(String pkg) {
        String lower = pkg.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lower, (CharSequence) "browser", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "chrome", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "firefox", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "opera", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "duckduckgo", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "vivaldi", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "brave", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "kiwi", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lower, (CharSequence) "webview", false, 2, (Object) null);
    }

    private final boolean isTamperScreen(AccessibilityNodeInfo root) {
        String screenText = collectNodeText$default(this, root, 0, 2, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(screenText, "toLowerCase(...)");
        boolean referencesSiteShield = StringsKt.contains$default((CharSequence) screenText, (CharSequence) "siteshield", false, 2, (Object) null);
        boolean hasDangerousAction = StringsKt.contains$default((CharSequence) screenText, (CharSequence) "uninstall", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "deactivate", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "force stop", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "device admin", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "accessibility", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "clear data", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "clear storage", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "clear all data", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "storage & cache", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "manage space", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "delete data", false, 2, (Object) null);
        boolean isDateTimeScreen = StringsKt.contains$default((CharSequence) screenText, (CharSequence) "set time automatically", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) screenText, (CharSequence) "date & time", false, 2, (Object) null);
        return (referencesSiteShield && hasDangerousAction) || isDateTimeScreen;
    }

    static /* synthetic */ String collectNodeText$default(BrowserAccessibilityService browserAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return browserAccessibilityService.collectNodeText(accessibilityNodeInfo, i);
    }

    private final String collectNodeText(AccessibilityNodeInfo node, int depth) {
        if (node == null || depth > 8) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        CharSequence it = node.getText();
        if (it != null) {
            sb.append(it).append(' ');
        }
        CharSequence it2 = node.getContentDescription();
        if (it2 != null) {
            sb.append(it2).append(' ');
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            sb.append(collectNodeText(node.getChild(i), depth + 1));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void triggerForceLockOverlay(String title, String detail) {
        long now = System.currentTimeMillis();
        if (now - this.lastRedirectTimestamp < 1000) {
            return;
        }
        this.lastRedirectTimestamp = now;
        performGlobalAction(2);
        Intent intent = new Intent(getApplicationContext(), (Class<?>) BlockedOverlayActivity.class);
        intent.addFlags(335544320);
        intent.putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, title);
        intent.putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, detail);
        intent.putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, true);
        startActivity(intent);
    }

    private final String extractUrlFromBrowser(AccessibilityNodeInfo root, List<String> candidateViewIds) {
        String text;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfo;
        CharSequence text2;
        String string;
        Iterator<String> it = candidateViewIds.iterator();
        do {
            text = null;
            if (!it.hasNext()) {
                return null;
            }
            String viewId = it.next();
            List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = root.findAccessibilityNodeInfosByViewId(viewId);
            if (listFindAccessibilityNodeInfosByViewId != null && (accessibilityNodeInfo = (AccessibilityNodeInfo) CollectionsKt.firstOrNull((List) listFindAccessibilityNodeInfosByViewId)) != null && (text2 = accessibilityNodeInfo.getText()) != null && (string = text2.toString()) != null) {
                text = StringsKt.trim((CharSequence) string).toString();
            }
            str = text;
        } while (str == null || StringsKt.isBlank(str));
        return text;
    }

    static /* synthetic */ String extractFallbackBrowserUrl$default(BrowserAccessibilityService browserAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return browserAccessibilityService.extractFallbackBrowserUrl(accessibilityNodeInfo, i);
    }

    private final String extractFallbackBrowserUrl(AccessibilityNodeInfo node, int depth) {
        String viewId;
        String lowerCase;
        String string;
        String string2;
        if (node == null || depth > 7) {
            return null;
        }
        String viewIdResourceName = node.getViewIdResourceName();
        if (viewIdResourceName != null) {
            viewId = viewIdResourceName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(viewId, "toLowerCase(...)");
        } else {
            viewId = null;
        }
        if (viewId == null) {
            viewId = "";
        }
        CharSequence className = node.getClassName();
        if (className == null || (string2 = className.toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        String className2 = lowerCase;
        boolean looksLikeAddressBar = StringsKt.contains$default((CharSequence) viewId, (CharSequence) "url", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) viewId, (CharSequence) "address", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) viewId, (CharSequence) "omnibox", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) viewId, (CharSequence) "location_bar", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) className2, (CharSequence) "edittext", false, 2, (Object) null);
        if (looksLikeAddressBar) {
            CharSequence text = node.getText();
            String string3 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
            String candidate = string3 != null ? string3 : "";
            int length = candidate.length();
            if ((4 <= length && length < 261) && !StringsKt.contains$default((CharSequence) candidate, (CharSequence) " ", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) candidate, (CharSequence) ".", false, 2, (Object) null)) {
                return candidate;
            }
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            String found = extractFallbackBrowserUrl(node.getChild(i), depth + 1);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.app.Service
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }
}
