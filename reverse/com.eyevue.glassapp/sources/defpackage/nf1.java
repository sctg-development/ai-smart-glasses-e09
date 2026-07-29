package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/BuildersKt__BuildersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final /* synthetic */ class nf1 {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final <T> T runBlocking(@dza y03 y03Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var) throws InterruptedException {
        xx4 xx4VarCurrentOrNull$kotlinx_coroutines_core;
        y03 y03VarNewCoroutineContext;
        Thread threadCurrentThread = Thread.currentThread();
        yy2 yy2Var = (yy2) y03Var.get(yy2.s);
        if (yy2Var == null) {
            xx4VarCurrentOrNull$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
            y03VarNewCoroutineContext = d13.newCoroutineContext(ev6.a, y03Var.plus(xx4VarCurrentOrNull$kotlinx_coroutines_core));
        } else {
            xx4 xx4Var = yy2Var instanceof xx4 ? (xx4) yy2Var : null;
            if (xx4Var == null) {
                xx4VarCurrentOrNull$kotlinx_coroutines_core = r8g.a.currentOrNull$kotlinx_coroutines_core();
            } else {
                xx4 xx4Var2 = xx4Var.shouldBeProcessedFromContext() ? xx4Var : null;
                if (xx4Var2 == null) {
                    xx4VarCurrentOrNull$kotlinx_coroutines_core = r8g.a.currentOrNull$kotlinx_coroutines_core();
                } else {
                    xx4VarCurrentOrNull$kotlinx_coroutines_core = xx4Var2;
                }
            }
            y03VarNewCoroutineContext = d13.newCoroutineContext(ev6.a, y03Var);
        }
        g51 g51Var = new g51(y03VarNewCoroutineContext, threadCurrentThread, xx4VarCurrentOrNull$kotlinx_coroutines_core);
        g51Var.start(v13.DEFAULT, g51Var, wm6Var);
        return (T) g51Var.joinBlocking();
    }

    public static /* synthetic */ Object runBlocking$default(y03 y03Var, wm6 wm6Var, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        return mf1.runBlocking(y03Var, wm6Var);
    }
}
