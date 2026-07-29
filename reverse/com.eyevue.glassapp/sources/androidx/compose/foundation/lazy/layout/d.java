package androidx.compose.foundation.lazy.layout;

import defpackage.an8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.jm2;
import defpackage.k1b;
import defpackage.on8;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final float estimatedLazyMaxScrollOffset(int i, int i2, boolean z) {
        return z ? estimatedLazyScrollOffset(i, i2) + 100 : estimatedLazyScrollOffset(i, i2);
    }

    public static final float estimatedLazyScrollOffset(int i, int i2) {
        return i2 + (i * 500);
    }

    @dza
    @rk2
    public static final androidx.compose.ui.e lazyLayoutSemantics(@dza androidx.compose.ui.e eVar, @dza dm6<? extends an8> dm6Var, @dza on8 on8Var, @dza xqb xqbVar, boolean z, boolean z2, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1070136913, i, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutSemantics (LazyLayoutSemantics.kt:46)");
        }
        androidx.compose.ui.e eVarThen = eVar.then(new LazyLayoutSemanticsModifier(dm6Var, on8Var, xqbVar, z, z2));
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return eVarThen;
    }
}
