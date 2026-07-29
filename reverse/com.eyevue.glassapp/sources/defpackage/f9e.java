package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,979:1\n1223#2,6:980\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableDefaults\n*L\n573#1:980,6\n*E\n"})
public final class f9e {

    @dza
    public static final f9e a = new f9e();
    public static final int b = 0;

    private f9e() {
    }

    @qz3(message = "This has been replaced by composition locals LocalBringIntoViewSpec", replaceWith = @bkd(expression = "LocalBringIntoView.current", imports = {"androidx.compose.foundation.gestures.LocalBringIntoViewSpec"}))
    @dza
    @u55
    public final bc1 bringIntoViewSpec() {
        return bc1.a.getDefaultBringIntoViewSpec$foundation_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @rk2
    public final cs5 flingBehavior(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1107739818, i, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:570)");
        }
        ij3 ij3VarRememberSplineBasedDecay = zbf.rememberSplineBasedDecay(jm2Var, 0);
        boolean zChanged = jm2Var.changed(ij3VarRememberSplineBasedDecay);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new sp3(ij3VarRememberSplineBasedDecay, null, 2, 0 == true ? 1 : 0);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        sp3 sp3Var = (sp3) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return sp3Var;
    }

    @dza
    @rk2
    @u55
    public final dtb overscrollEffect(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1809802212, i, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.overscrollEffect (Scrollable.kt:583)");
        }
        dtb dtbVarRememberOverscrollEffect = rt.rememberOverscrollEffect(jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return dtbVarRememberOverscrollEffect;
    }

    public final boolean reverseDirection(@dza ti8 ti8Var, @dza xqb xqbVar, boolean z) {
        return (ti8Var != ti8.Rtl || xqbVar == xqb.Vertical) ? !z : z;
    }
}
