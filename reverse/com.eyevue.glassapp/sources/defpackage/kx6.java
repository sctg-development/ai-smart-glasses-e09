package defpackage;

import androidx.compose.ui.graphics.c;
import androidx.compose.ui.graphics.d;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nGraphicsLayerScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerScope.kt\nandroidx/compose/ui/graphics/GraphicsLayerScopeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,464:1\n77#2:465\n1223#3,6:466\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerScope.kt\nandroidx/compose/ui/graphics/GraphicsLayerScopeKt\n*L\n258#1:465\n259#1:466,6\n*E\n"})
public final class kx6 {
    public static final float a = 8.0f;
    public static final long b = e92.b.m1610getBlack0d7_KjU();

    @dza
    public static final c GraphicsLayerScope() {
        return new d();
    }

    public static final long getDefaultShadowColor() {
        return b;
    }

    @dza
    @rk2
    @cl2(index = -1)
    public static final gx6 rememberGraphicsLayer(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(158092365, i, -1, "androidx.compose.ui.graphics.rememberGraphicsLayer (GraphicsLayerScope.kt:256)");
        }
        ex6 ex6Var = (ex6) jm2Var.consume(yn2.getLocalGraphicsContext());
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new fx6(ex6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        gx6 graphicsLayer = ((fx6) objRememberedValue).getGraphicsLayer();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return graphicsLayer;
    }
}
