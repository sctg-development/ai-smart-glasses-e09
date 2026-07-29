package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBuilders.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,267:1\n91#2,5:268\n*S KotlinDebug\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n*L\n163#1:268,5\n*E\n"})
public final /* synthetic */ class of1 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;

    @dza
    public static final <T> bw3<T> async(@dza r13 r13Var, @dza y03 y03Var, @dza v13 v13Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var) {
        y03 y03VarNewCoroutineContext = d13.newCoroutineContext(r13Var, y03Var);
        dw3 qk8Var = v13Var.isLazy() ? new qk8(y03VarNewCoroutineContext, wm6Var) : new dw3(y03VarNewCoroutineContext, true);
        ((w0) qk8Var).start(v13Var, qk8Var, wm6Var);
        return (bw3<T>) qk8Var;
    }

    public static /* synthetic */ bw3 async$default(r13 r13Var, y03 y03Var, v13 v13Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 2) != 0) {
            v13Var = v13.DEFAULT;
        }
        return mf1.async(r13Var, y03Var, v13Var, wm6Var);
    }

    @k1b
    public static final <T> Object invoke(@dza g13 g13Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return mf1.withContext(g13Var, wm6Var, uy2Var);
    }

    private static final <T> Object invoke$$forInline(g13 g13Var, wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super T> uy2Var) {
        wp7.mark(0);
        Object objWithContext = mf1.withContext(g13Var, wm6Var, uy2Var);
        wp7.mark(1);
        return objWithContext;
    }

    @dza
    public static final s68 launch(@dza r13 r13Var, @dza y03 y03Var, @dza v13 v13Var, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        y03 y03VarNewCoroutineContext = d13.newCoroutineContext(r13Var, y03Var);
        w0 hq8Var = v13Var.isLazy() ? new hq8(y03VarNewCoroutineContext, wm6Var) : new sdf(y03VarNewCoroutineContext, true);
        hq8Var.start(v13Var, hq8Var, wm6Var);
        return hq8Var;
    }

    public static /* synthetic */ s68 launch$default(r13 r13Var, y03 y03Var, v13 v13Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 2) != 0) {
            v13Var = v13.DEFAULT;
        }
        return mf1.launch(r13Var, y03Var, v13Var, wm6Var);
    }

    @k1b
    public static final <T> Object withContext(@dza y03 y03Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        Object result$kotlinx_coroutines_core;
        y03 context = uy2Var.getContext();
        y03 y03VarNewCoroutineContext = d13.newCoroutineContext(context, y03Var);
        x68.ensureActive(y03VarNewCoroutineContext);
        if (y03VarNewCoroutineContext == context) {
            c8e c8eVar = new c8e(y03VarNewCoroutineContext, uy2Var);
            result$kotlinx_coroutines_core = y0h.startUndispatchedOrReturn(c8eVar, c8eVar, wm6Var);
        } else {
            yy2.b bVar = yy2.s;
            if (t08.areEqual(y03VarNewCoroutineContext.get(bVar), context.get(bVar))) {
                x0h x0hVar = new x0h(y03VarNewCoroutineContext, uy2Var);
                y03 context2 = x0hVar.getContext();
                Object objUpdateThreadContext = m8g.updateThreadContext(context2, null);
                try {
                    Object objStartUndispatchedOrReturn = y0h.startUndispatchedOrReturn(x0hVar, x0hVar, wm6Var);
                    m8g.restoreThreadContext(context2, objUpdateThreadContext);
                    result$kotlinx_coroutines_core = objStartUndispatchedOrReturn;
                } catch (Throwable th) {
                    m8g.restoreThreadContext(context2, objUpdateThreadContext);
                    throw th;
                }
            } else {
                a84 a84Var = new a84(y03VarNewCoroutineContext, uy2Var);
                to1.startCoroutineCancellable(wm6Var, a84Var, a84Var);
                result$kotlinx_coroutines_core = a84Var.getResult$kotlinx_coroutines_core();
            }
        }
        if (result$kotlinx_coroutines_core == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result$kotlinx_coroutines_core;
    }
}
