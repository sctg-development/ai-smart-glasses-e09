package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hl2 {

    @dza
    public static final hl2 a = new hl2();

    @dza
    public static an6<wm6<? super jm2, ? super Integer, u1h>, jm2, Integer, u1h> b = wk2.composableLambdaInstance(671295101, false, a.a);

    public static final class a extends ah8 implements an6<wm6<? super jm2, ? super Integer, ? extends u1h>, jm2, Integer, u1h> {
        public static final a a = new a();

        public a() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(wm6<? super jm2, ? super Integer, ? extends u1h> wm6Var, jm2 jm2Var, Integer num) {
            invoke((wm6<? super jm2, ? super Integer, u1h>) wm6Var, jm2Var, num.intValue());
            return u1h.a;
        }

        @sk2(scheme = "[0[0]]")
        @rk2
        public final void invoke(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
            if ((i & 6) == 0) {
                i |= jm2Var.changedInstance(wm6Var) ? 4 : 2;
            }
            if ((i & 19) == 18 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(671295101, i, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda-1.<anonymous> (CoreTextField.kt:219)");
            }
            wm6Var.invoke(jm2Var, Integer.valueOf(i & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @dza
    /* JADX INFO: renamed from: getLambda-1$foundation_release, reason: not valid java name */
    public final an6<wm6<? super jm2, ? super Integer, u1h>, jm2, Integer, u1h> m2201getLambda1$foundation_release() {
        return b;
    }
}
