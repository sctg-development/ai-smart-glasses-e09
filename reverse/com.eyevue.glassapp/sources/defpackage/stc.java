package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPrimitiveResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimitiveResources.android.kt\nandroidx/compose/ui/res/PrimitiveResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,82:1\n77#2:83\n77#2:84\n77#2:85\n77#2:86\n77#2:87\n*S KotlinDebug\n*F\n+ 1 PrimitiveResources.android.kt\nandroidx/compose/ui/res/PrimitiveResources_androidKt\n*L\n38#1:83\n51#1:84\n64#1:85\n77#1:86\n78#1:87\n*E\n"})
public final class stc {
    @q8d
    @rk2
    public static final boolean booleanResource(@r81 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-432394447, i2, -1, "androidx.compose.ui.res.booleanResource (PrimitiveResources.android.kt:62)");
        }
        boolean z = ((Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getBoolean(i);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return z;
    }

    @q8d
    @rk2
    public static final float dimensionResource(@z54 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(804324951, i2, -1, "androidx.compose.ui.res.dimensionResource (PrimitiveResources.android.kt:75)");
        }
        float fM5426constructorimpl = yf4.m5426constructorimpl(((Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getDimension(i) / ((cz3) jm2Var.consume(yn2.getLocalDensity())).getDensity());
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return fM5426constructorimpl;
    }

    @q8d
    @dza
    @rk2
    public static final int[] integerArrayResource(@z60 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-93991766, i2, -1, "androidx.compose.ui.res.integerArrayResource (PrimitiveResources.android.kt:49)");
        }
        int[] intArray = ((Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getIntArray(i);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return intArray;
    }

    @q8d
    @rk2
    public static final int integerResource(@kv7 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(916701108, i2, -1, "androidx.compose.ui.res.integerResource (PrimitiveResources.android.kt:36)");
        }
        int integer = ((Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources().getInteger(i);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return integer;
    }
}
