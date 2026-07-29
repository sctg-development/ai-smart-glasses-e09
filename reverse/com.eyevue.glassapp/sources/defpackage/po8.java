package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSemantics.kt\nandroidx/compose/foundation/lazy/LazyListSemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,32:1\n1223#2,6:33\n*S KotlinDebug\n*F\n+ 1 LazyListSemantics.kt\nandroidx/compose/foundation/lazy/LazyListSemanticsKt\n*L\n28#1:33,6\n*E\n"})
public final class po8 {
    @dza
    @rk2
    public static final on8 rememberLazyListSemanticState(@dza ro8 ro8Var, boolean z, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(596174919, i, -1, "androidx.compose.foundation.lazy.rememberLazyListSemanticState (LazyListSemantics.kt:26)");
        }
        boolean z2 = ((((i & 14) ^ 6) > 4 && jm2Var.changed(ro8Var)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(z)) || (i & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = qn8.LazyLayoutSemanticState(ro8Var, z);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        on8 on8Var = (on8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return on8Var;
    }
}
