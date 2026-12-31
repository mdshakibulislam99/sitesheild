package com.siteshield.blocker.p004ui;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.unit.C1774Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SiteShieldApp.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
final class SiteShieldAppKt$BlocklistTab$5$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Pair<String, String>> $lockedNotice$delegate;

    SiteShieldAppKt$BlocklistTab$5$2(MutableState<Pair<String, String>> mutableState) {
        this.$lockedNotice$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C2496@130641L23,2498@130765L70,2495@130603L301:SiteShieldApp.kt#5vm9p5");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1914934620, $changed, -1, "com.siteshield.blocker.ui.BlocklistTab.<anonymous>.<anonymous> (SiteShieldApp.kt:2495)");
            }
            $composer.startReplaceGroup(-1072294348);
            ComposerKt.sourceInformation($composer, "CC(remember):SiteShieldApp.kt#9igjgp");
            final MutableState<Pair<String, String>> mutableState = this.$lockedNotice$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.siteshield.blocker.ui.SiteShieldAppKt$BlocklistTab$5$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SiteShieldAppKt$BlocklistTab$5$2.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.Button((Function0) value$iv, null, false, RoundedCornerShapeKt.m1083RoundedCornerShape0680j_4(C1774Dp.m6419constructorimpl(10)), ButtonDefaults.INSTANCE.m1607buttonColorsro_MJ88(SiteShieldAppKt.Obsidian900, Color.INSTANCE.m3996getWhite0d7_KjU(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableSingletons$SiteShieldAppKt.INSTANCE.m6796getLambda25$app_debug(), $composer, 805306374, 486);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $lockedNotice$delegate) {
        $lockedNotice$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
