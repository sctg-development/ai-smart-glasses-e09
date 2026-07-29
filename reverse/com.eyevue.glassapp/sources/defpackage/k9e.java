package defpackage;

import androidx.compose.foundation.gestures.g;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScrollingContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollingContainer.kt\nandroidx/compose/foundation/ScrollingContainerKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,61:1\n77#2:62\n*S KotlinDebug\n*F\n+ 1 ScrollingContainer.kt\nandroidx/compose/foundation/ScrollingContainerKt\n*L\n49#1:62\n*E\n"})
public final class k9e {
    @dza
    @rk2
    @u55
    public static final e scrollingContainer(@dza e eVar, @dza h9e h9eVar, @dza xqb xqbVar, boolean z, boolean z2, @k1b cs5 cs5Var, @k1b voa voaVar, @k1b bc1 bc1Var, @k1b jm2 jm2Var, int i, int i2) {
        bc1 bc1Var2 = (i2 & 64) != 0 ? null : bc1Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1677817431, i, -1, "androidx.compose.foundation.scrollingContainer (ScrollingContainer.kt:40)");
        }
        f9e f9eVar = f9e.a;
        dtb dtbVarOverscrollEffect = f9eVar.overscrollEffect(jm2Var, 6);
        e eVarScrollable = g.scrollable(etb.overscroll(n22.clipScrollableContainer(eVar, xqbVar), dtbVarOverscrollEffect), h9eVar, xqbVar, dtbVarOverscrollEffect, z, f9eVar.reverseDirection((ti8) jm2Var.consume(yn2.getLocalLayoutDirection()), xqbVar, z2), cs5Var, voaVar, bc1Var2);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return eVarScrollable;
    }
}
