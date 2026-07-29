package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nUndispatched.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n+ 2 ProbesSupport.kt\nkotlinx/coroutines/internal/ProbesSupportKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,91:1\n61#1,4:99\n78#1,6:103\n84#1,5:111\n61#1,4:116\n78#1,6:120\n84#1,5:128\n8#2:92\n11#2,2:96\n91#3,3:93\n95#3:98\n57#4,2:109\n57#4,2:126\n57#4,2:133\n57#4,2:135\n*S KotlinDebug\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n*L\n41#1:99,4\n41#1:103,6\n41#1:111,5\n52#1:116,4\n52#1:120,6\n52#1:128,5\n14#1:92\n19#1:96,2\n18#1:93,3\n18#1:98\n41#1:109,2\n52#1:126,2\n83#1:133,2\n84#1:135,2\n*E\n"})
public final class y0h {
    public static final <R, T> void startCoroutineUndispatched(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        uy2 uy2VarProbeCoroutineCreated = zi3.probeCoroutineCreated(uy2Var);
        try {
            y03 context = uy2VarProbeCoroutineCreated.getContext();
            Object objUpdateThreadContext = m8g.updateThreadContext(context, null);
            try {
                zi3.probeCoroutineResumed(uy2VarProbeCoroutineCreated);
                Object objWrapWithContinuationImpl = !(wm6Var instanceof wo0) ? v08.wrapWithContinuationImpl(wm6Var, r, uy2VarProbeCoroutineCreated) : ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(r, uy2VarProbeCoroutineCreated);
                m8g.restoreThreadContext(context, objUpdateThreadContext);
                if (objWrapWithContinuationImpl != w08.getCOROUTINE_SUSPENDED()) {
                    lpd.a aVar = lpd.b;
                    uy2VarProbeCoroutineCreated.resumeWith(lpd.m3125constructorimpl(objWrapWithContinuationImpl));
                }
            } catch (Throwable th) {
                m8g.restoreThreadContext(context, objUpdateThreadContext);
                throw th;
            }
        } catch (Throwable th2) {
            lpd.a aVar2 = lpd.b;
            uy2VarProbeCoroutineCreated.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th2)));
        }
    }

    @k1b
    public static final <T, R> Object startUndispatchedOrReturn(@dza c8e<? super T> c8eVar, R r, @dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var) {
        Object xi2Var;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        try {
            xi2Var = !(wm6Var instanceof wo0) ? v08.wrapWithContinuationImpl(wm6Var, r, c8eVar) : ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(r, c8eVar);
        } catch (Throwable th) {
            xi2Var = new xi2(th, false, 2, null);
        }
        if (xi2Var != w08.getCOROUTINE_SUSPENDED() && (objMakeCompletingOnce$kotlinx_coroutines_core = c8eVar.makeCompletingOnce$kotlinx_coroutines_core(xi2Var)) != c78.b) {
            if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof xi2) {
                throw ((xi2) objMakeCompletingOnce$kotlinx_coroutines_core).a;
            }
            return c78.unboxState(objMakeCompletingOnce$kotlinx_coroutines_core);
        }
        return w08.getCOROUTINE_SUSPENDED();
    }

    @k1b
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@dza c8e<? super T> c8eVar, R r, @dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var) throws Throwable {
        Object xi2Var;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        try {
            xi2Var = !(wm6Var instanceof wo0) ? v08.wrapWithContinuationImpl(wm6Var, r, c8eVar) : ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(r, c8eVar);
        } catch (Throwable th) {
            xi2Var = new xi2(th, false, 2, null);
        }
        if (xi2Var != w08.getCOROUTINE_SUSPENDED() && (objMakeCompletingOnce$kotlinx_coroutines_core = c8eVar.makeCompletingOnce$kotlinx_coroutines_core(xi2Var)) != c78.b) {
            if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof xi2) {
                Throwable th2 = ((xi2) objMakeCompletingOnce$kotlinx_coroutines_core).a;
                if (!(th2 instanceof kcg) || ((kcg) th2).a != c8eVar) {
                    throw th2;
                }
                if (xi2Var instanceof xi2) {
                    throw ((xi2) xi2Var).a;
                }
            } else {
                xi2Var = c78.unboxState(objMakeCompletingOnce$kotlinx_coroutines_core);
            }
            return xi2Var;
        }
        return w08.getCOROUTINE_SUSPENDED();
    }

    private static final <T> Object undispatchedResult(c8e<? super T> c8eVar, gm6<? super Throwable, Boolean> gm6Var, dm6<? extends Object> dm6Var) throws Throwable {
        Object xi2Var;
        Object objMakeCompletingOnce$kotlinx_coroutines_core;
        try {
            xi2Var = dm6Var.invoke();
        } catch (Throwable th) {
            xi2Var = new xi2(th, false, 2, null);
        }
        if (xi2Var != w08.getCOROUTINE_SUSPENDED() && (objMakeCompletingOnce$kotlinx_coroutines_core = c8eVar.makeCompletingOnce$kotlinx_coroutines_core(xi2Var)) != c78.b) {
            if (!(objMakeCompletingOnce$kotlinx_coroutines_core instanceof xi2)) {
                return c78.unboxState(objMakeCompletingOnce$kotlinx_coroutines_core);
            }
            xi2 xi2Var2 = (xi2) objMakeCompletingOnce$kotlinx_coroutines_core;
            if (gm6Var.invoke(xi2Var2.a).booleanValue()) {
                throw xi2Var2.a;
            }
            if (xi2Var instanceof xi2) {
                throw ((xi2) xi2Var).a;
            }
            return xi2Var;
        }
        return w08.getCOROUTINE_SUSPENDED();
    }
}
