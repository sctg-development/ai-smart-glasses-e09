package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class il2 {

    @dza
    public static final il2 a = new il2();

    @dza
    public static wm6<jm2, Integer, u1h> b = wk2.composableLambdaInstance(-1091980426, false, a.a);

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1091980426, i, -1, "androidx.compose.runtime.ComposableSingletons$RecomposerKt.lambda-1.<anonymous> (Recomposer.kt:406)");
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @dza
    /* JADX INFO: renamed from: getLambda-1$runtime_release, reason: not valid java name */
    public final wm6<jm2, Integer, u1h> m2287getLambda1$runtime_release() {
        return b;
    }
}
