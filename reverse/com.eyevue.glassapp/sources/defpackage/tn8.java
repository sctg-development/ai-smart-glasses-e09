package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,54:1\n1223#2,6:55\n*S KotlinDebug\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n*L\n28#1:55,6\n*E\n"})
public final class tn8 {
    @dza
    @rk2
    public static final tm8 rememberLazyListBeyondBoundsState(@dza ro8 ro8Var, int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1877443446, i2, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:26)");
        }
        boolean z = ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(ro8Var)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && jm2Var.changed(i)) || (i2 & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new un8(ro8Var, i);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        un8 un8Var = (un8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return un8Var;
    }
}
