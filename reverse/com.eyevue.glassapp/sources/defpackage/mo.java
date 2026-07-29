package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mo {
    @qz3(message = "Replace with rememberSplineBasedDecay<Float>")
    @dza
    @rk2
    public static final ij3<Float> defaultDecayAnimationSpec(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1468328074, i, -1, "androidx.compose.animation.defaultDecayAnimationSpec (AndroidActualDefaultDecayAnimationSpec.android.kt:23)");
        }
        ij3<Float> ij3VarRememberSplineBasedDecay = zbf.rememberSplineBasedDecay(jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ij3VarRememberSplineBasedDecay;
    }
}
