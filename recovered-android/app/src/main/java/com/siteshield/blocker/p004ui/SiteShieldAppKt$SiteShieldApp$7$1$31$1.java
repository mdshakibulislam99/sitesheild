package com.siteshield.blocker.p004ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
/* synthetic */ class SiteShieldAppKt$SiteShieldApp$7$1$31$1 extends FunctionReferenceImpl implements Function4<List<? extends String>, String, List<? extends String>, Boolean, Unit> {
    SiteShieldAppKt$SiteShieldApp$7$1$31$1(Object obj) {
        super(4, obj, MainViewModel.class, "toggleCategoryPack", "toggleCategoryPack(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list, String str, List<? extends String> list2, Boolean bool) {
        invoke((List<String>) list, str, (List<String>) list2, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<String> p0, String p1, List<String> p2, boolean p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((MainViewModel) this.receiver).toggleCategoryPack(p0, p1, p2, p3);
    }
}
