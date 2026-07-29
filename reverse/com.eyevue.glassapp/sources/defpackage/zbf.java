package defpackage;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSplineBasedFloatDecayAnimationSpec.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplineBasedFloatDecayAnimationSpec.android.kt\nandroidx/compose/animation/SplineBasedFloatDecayAnimationSpec_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,49:1\n77#2:50\n1223#3,6:51\n*S KotlinDebug\n*F\n+ 1 SplineBasedFloatDecayAnimationSpec.android.kt\nandroidx/compose/animation/SplineBasedFloatDecayAnimationSpec_androidKt\n*L\n44#1:50\n45#1:51,6\n*E\n"})
public final class zbf {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final float getPlatformFlingScrollFriction() {
        return a;
    }

    @dza
    @rk2
    public static final <T> ij3<T> rememberSplineBasedDecay(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(904445851, i, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        cz3 cz3Var = (cz3) jm2Var.consume(yn2.getLocalDensity());
        boolean zChanged = jm2Var.changed(cz3Var.getDensity());
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = kj3.generateDecayAnimationSpec(new ybf(cz3Var));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        ij3<T> ij3Var = (ij3) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ij3Var;
    }
}
