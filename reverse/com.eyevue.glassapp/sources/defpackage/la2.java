package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nColorResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorResources.android.kt\nandroidx/compose/ui/res/ColorResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,54:1\n77#2:55\n*S KotlinDebug\n*F\n+ 1 ColorResources.android.kt\nandroidx/compose/ui/res/ColorResources_androidKt\n*L\n38#1:55\n*E\n"})
public final class la2 {
    @q8d
    @rk2
    public static final long colorResource(@ba2 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1777644873, i2, -1, "androidx.compose.ui.res.colorResource (ColorResources.android.kt:36)");
        }
        long jM1011getColorWaAFU9c = ca2.a.m1011getColorWaAFU9c((Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext()), i);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jM1011getColorWaAFU9c;
    }
}
