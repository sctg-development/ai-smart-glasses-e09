package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,511:1\n77#2:512\n77#2:513\n1223#3,6:514\n1223#3,6:520\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n*L\n307#1:512\n308#1:513\n309#1:514,6\n352#1:520,6\n*E\n"})
public final class qub {

    @dza
    public static final qub a = new qub();
    public static final int b = 0;
    public static final int c = 0;

    public static final class a extends ah8 implements an6<Float, Float, Float, Float> {
        public final /* synthetic */ kvb a;
        public final /* synthetic */ ti8 b;
        public final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kvb kvbVar, ti8 ti8Var, float f) {
            super(3);
            this.a = kvbVar;
            this.b = ti8Var;
            this.c = f;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Float invoke(Float f, Float f2, Float f3) {
            return invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
        }

        @dza
        public final Float invoke(float f, float f2, float f3) {
            return Float.valueOf(jvb.calculateFinalSnappingBound(this.a, this.b, this.c, f, f2, f3));
        }
    }

    private qub() {
    }

    @dza
    @rk2
    public final lyf flingBehavior(@dza kvb kvbVar, @k1b gvb gvbVar, @k1b ij3<Float> ij3Var, @k1b my<Float> myVar, @it5(from = 0.0d, to = 1.0d) float f, @k1b jm2 jm2Var, int i, int i2) {
        boolean z = true;
        if ((i2 & 2) != 0) {
            gvbVar = gvb.a.atMost(1);
        }
        if ((i2 & 4) != 0) {
            ij3Var = zbf.rememberSplineBasedDecay(jm2Var, 0);
        }
        if ((i2 & 8) != 0) {
            myVar = ny.spring$default(0.0f, 400.0f, Float.valueOf(lkh.getVisibilityThreshold(lt7.a)), 1, null);
        }
        if ((i2 & 16) != 0) {
            f = 0.5f;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1559769181, i, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:301)");
        }
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f).toString());
        }
        Object obj = (cz3) jm2Var.consume(yn2.getLocalDensity());
        ti8 ti8Var = (ti8) jm2Var.consume(yn2.getLocalLayoutDirection());
        boolean zChanged = ((((i & 14) ^ 6) > 4 && jm2Var.changed(kvbVar)) || (i & 6) == 4) | jm2Var.changed(ij3Var) | jm2Var.changed(myVar);
        if ((((i & 112) ^ 48) <= 32 || !jm2Var.changed(gvbVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean zChanged2 = zChanged | z | jm2Var.changed(obj) | jm2Var.changed(ti8Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = b6f.snapFlingBehavior(jvb.SnapLayoutInfoProvider(kvbVar, gvbVar, new a(kvbVar, ti8Var, f)), ij3Var, myVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        lyf lyfVar = (lyf) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lyfVar;
    }

    @dza
    @rk2
    public final ota pageNestedScrollConnection(@dza kvb kvbVar, @dza xqb xqbVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(877583120, i, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:350)");
        }
        boolean z = ((((i & 14) ^ 6) > 4 && jm2Var.changed(kvbVar)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(xqbVar)) || (i & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new sr3(kvbVar, xqbVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        sr3 sr3Var = (sr3) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return sr3Var;
    }
}
