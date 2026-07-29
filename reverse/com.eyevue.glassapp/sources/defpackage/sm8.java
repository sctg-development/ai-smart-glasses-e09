package defpackage;

import androidx.compose.ui.e;
import androidx.mediarouter.media.j;
import androidx.profileinstaller.d;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutBeyondBoundsModifierLocal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutBeyondBoundsModifierLocal.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,176:1\n1223#2,6:177\n*S KotlinDebug\n*F\n+ 1 LazyLayoutBeyondBoundsModifierLocal.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierLocalKt\n*L\n55#1:177,6\n*E\n"})
public final class sm8 {
    @dza
    @rk2
    public static final e lazyLayoutBeyondBoundsModifier(@dza e eVar, @dza tm8 tm8Var, @dza qm8 qm8Var, boolean z, @dza ti8 ti8Var, @dza xqb xqbVar, boolean z2, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1331498025, i, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutBeyondBoundsModifier (LazyLayoutBeyondBoundsModifierLocal.kt:51)");
        }
        if (z2) {
            jm2Var.startReplaceGroup(-1890632411);
            boolean z3 = ((((i & 112) ^ 48) > 32 && jm2Var.changed(tm8Var)) || (i & 48) == 32) | ((((i & j.b) ^ 384) > 256 && jm2Var.changed(qm8Var)) || (i & 384) == 256) | ((((i & 7168) ^ gu1.l) > 2048 && jm2Var.changed(z)) || (i & gu1.l) == 2048) | ((((57344 & i) ^ CpioConstants.C_ISBLK) > 16384 && jm2Var.changed(ti8Var)) || (i & CpioConstants.C_ISBLK) == 16384) | ((((458752 & i) ^ d.c.k) > 131072 && jm2Var.changed(xqbVar)) || (i & d.c.k) == 131072);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (z3 || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new rm8(tm8Var, qm8Var, z, ti8Var, xqbVar);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            eVar = eVar.then((rm8) objRememberedValue);
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(-1890658823);
            jm2Var.endReplaceGroup();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unsupportedDirection() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}
