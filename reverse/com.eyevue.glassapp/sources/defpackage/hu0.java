package defpackage;

import androidx.mediarouter.media.j;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,246:1\n1223#2,6:247\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n*L\n83#1:247,6\n*E\n"})
public final class hu0 {
    @dza
    @edf
    @u55
    public static final iu0 BasicTooltipState(boolean z, boolean z2, @dza hra hraVar) {
        return new ju0(z, z2, hraVar);
    }

    public static /* synthetic */ iu0 BasicTooltipState$default(boolean z, boolean z2, hra hraVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            hraVar = gu0.a.getGlobalMutatorMutex();
        }
        return BasicTooltipState(z, z2, hraVar);
    }

    @dza
    @rk2
    @u55
    public static final iu0 rememberBasicTooltipState(boolean z, boolean z2, @k1b hra hraVar, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            hraVar = gu0.a.getGlobalMutatorMutex();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1123859613, i, -1, "androidx.compose.foundation.rememberBasicTooltipState (BasicTooltip.kt:82)");
        }
        boolean z3 = ((((i & 112) ^ 48) > 32 && jm2Var.changed(z2)) || (i & 48) == 32) | ((((i & j.b) ^ 384) > 256 && jm2Var.changed(hraVar)) || (i & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z3 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new ju0(z, z2, hraVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        ju0 ju0Var = (ju0) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ju0Var;
    }
}
