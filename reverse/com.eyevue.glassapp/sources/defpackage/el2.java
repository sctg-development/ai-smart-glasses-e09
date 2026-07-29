package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class el2 {

    @dza
    public static final el2 a = new el2();

    @dza
    public static wm6<jm2, Integer, u1h> b = wk2.composableLambdaInstance(-1131826196, false, a.a);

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
                qm2.traceEventStart(-1131826196, i, -1, "androidx.compose.ui.window.ComposableSingletons$AndroidPopup_androidKt.lambda-1.<anonymous> (AndroidPopup.android.kt:555)");
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @dza
    /* JADX INFO: renamed from: getLambda-1$ui_release, reason: not valid java name */
    public final wm6<jm2, Integer, u1h> m1697getLambda1$ui_release() {
        return b;
    }
}
