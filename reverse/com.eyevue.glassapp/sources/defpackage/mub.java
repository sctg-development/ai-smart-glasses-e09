package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPagerBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerBeyondBoundsModifier.kt\nandroidx/compose/foundation/pager/PagerBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,52:1\n1223#2,6:53\n*S KotlinDebug\n*F\n+ 1 PagerBeyondBoundsModifier.kt\nandroidx/compose/foundation/pager/PagerBeyondBoundsModifierKt\n*L\n27#1:53,6\n*E\n"})
public final class mub {
    @dza
    @rk2
    public static final tm8 rememberPagerBeyondBoundsState(@dza kvb kvbVar, int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(373558254, i2, -1, "androidx.compose.foundation.pager.rememberPagerBeyondBoundsState (PagerBeyondBoundsModifier.kt:25)");
        }
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(kvbVar)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(i)) || (i2 & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new nub(kvbVar, i);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        nub nubVar = (nub) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return nubVar;
    }
}
