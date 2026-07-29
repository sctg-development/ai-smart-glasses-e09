package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gl2 {

    @dza
    public static final gl2 a = new gl2();

    @dza
    public static wm6<jm2, Integer, u1h> b = wk2.composableLambdaInstance(954879418, false, a.a);

    @dza
    public static wm6<jm2, Integer, u1h> c = wk2.composableLambdaInstance(1918065384, false, b.a);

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
                qm2.traceEventStart(954879418, i, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda-1.<anonymous> (Composition.kt:623)");
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public static final b a = new b();

        public b() {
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
                qm2.traceEventStart(1918065384, i, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda-2.<anonymous> (Composition.kt:757)");
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @dza
    /* JADX INFO: renamed from: getLambda-1$runtime_release, reason: not valid java name */
    public final wm6<jm2, Integer, u1h> m1964getLambda1$runtime_release() {
        return b;
    }

    @dza
    /* JADX INFO: renamed from: getLambda-2$runtime_release, reason: not valid java name */
    public final wm6<jm2, Integer, u1h> m1965getLambda2$runtime_release() {
        return c;
    }
}
