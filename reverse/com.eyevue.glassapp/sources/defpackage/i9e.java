package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScrollableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,224:1\n1223#2,6:225\n*S KotlinDebug\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n*L\n164#1:225,6\n*E\n"})
public final class i9e {

    public static final class a extends ah8 implements gm6<Float, Float> {
        public final /* synthetic */ bff<gm6<Float, Float>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(bff<? extends gm6<? super Float, Float>> bffVar) {
            super(1);
            this.a = bffVar;
        }

        @dza
        public final Float invoke(float f) {
            return this.a.getValue().invoke(Float.valueOf(f));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Float invoke(Float f) {
            return invoke(f.floatValue());
        }
    }

    @dza
    public static final h9e ScrollableState(@dza gm6<? super Float, Float> gm6Var) {
        return new ct3(gm6Var);
    }

    @dza
    @rk2
    public static final h9e rememberScrollableState(@dza gm6<? super Float, Float> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-180460798, i, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:161)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2Var, i & 14);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = ScrollableState(new a(bffVarRememberUpdatedState));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        h9e h9eVar = (h9e) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return h9eVar;
    }
}
