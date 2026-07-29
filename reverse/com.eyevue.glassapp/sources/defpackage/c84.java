package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 4 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,208:1\n186#1,17:226\n1#2:209\n236#3:210\n237#3,2:221\n239#3:225\n103#4,10:211\n114#4,2:223\n57#5,2:243\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n*L\n176#1:226,17\n164#1:210\n164#1:221,2\n164#1:225\n164#1:211,10\n164#1:223,2\n206#1:243,2\n*E\n"})
public final class c84 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = -1;

    public static final <T> void dispatch(@dza b84<? super T> b84Var, int i) {
        uy2<? super T> delegate$kotlinx_coroutines_core = b84Var.getDelegate$kotlinx_coroutines_core();
        boolean z = i == 4;
        if (z || !(delegate$kotlinx_coroutines_core instanceof y74) || isCancellableMode(i) != isCancellableMode(b84Var.c)) {
            resume(b84Var, delegate$kotlinx_coroutines_core, z);
            return;
        }
        y74 y74Var = (y74) delegate$kotlinx_coroutines_core;
        g13 g13Var = y74Var.d;
        y03 context = y74Var.getContext();
        if (g13Var.isDispatchNeeded(context)) {
            g13Var.mo4859dispatch(context, b84Var);
        } else {
            resumeUnconfined(b84Var);
        }
    }

    @o1d
    public static /* synthetic */ void getMODE_CANCELLABLE$annotations() {
    }

    public static final boolean isCancellableMode(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean isReusableMode(int i) {
        return i == 2;
    }

    public static final <T> void resume(@dza b84<? super T> b84Var, @dza uy2<? super T> uy2Var, boolean z) {
        Object successfulResult$kotlinx_coroutines_core;
        Object objTakeState$kotlinx_coroutines_core = b84Var.takeState$kotlinx_coroutines_core();
        Throwable exceptionalResult$kotlinx_coroutines_core = b84Var.getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            lpd.a aVar = lpd.b;
            successfulResult$kotlinx_coroutines_core = opd.createFailure(exceptionalResult$kotlinx_coroutines_core);
        } else {
            lpd.a aVar2 = lpd.b;
            successfulResult$kotlinx_coroutines_core = b84Var.getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
        }
        Object objM3125constructorimpl = lpd.m3125constructorimpl(successfulResult$kotlinx_coroutines_core);
        if (!z) {
            uy2Var.resumeWith(objM3125constructorimpl);
            return;
        }
        t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        y74 y74Var = (y74) uy2Var;
        uy2<T> uy2Var2 = y74Var.e;
        Object obj = y74Var.m;
        y03 context = uy2Var2.getContext();
        Object objUpdateThreadContext = m8g.updateThreadContext(context, obj);
        x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? d13.updateUndispatchedCompletion(uy2Var2, context, objUpdateThreadContext) : null;
        try {
            y74Var.e.resumeWith(objM3125constructorimpl);
            u1h u1hVar = u1h.a;
        } finally {
            if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                m8g.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }

    private static final void resumeUnconfined(b84<?> b84Var) {
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(b84Var);
            return;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            resume(b84Var, b84Var.getDelegate$kotlinx_coroutines_core(), true);
            do {
            } while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent());
        } catch (Throwable th) {
            try {
                b84Var.handleFatalException$kotlinx_coroutines_core(th);
            } finally {
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
            }
        }
    }

    public static final void resumeWithStackTrace(@dza uy2<?> uy2Var, @dza Throwable th) {
        lpd.a aVar = lpd.b;
        uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
    }

    public static final void runUnconfinedEventLoop(@dza b84<?> b84Var, @dza xx4 xx4Var, @dza dm6<u1h> dm6Var) {
        xx4Var.incrementUseCount(true);
        try {
            dm6Var.invoke();
            do {
            } while (xx4Var.processUnconfinedEvent());
            wp7.finallyStart(1);
        } catch (Throwable th) {
            try {
                b84Var.handleFatalException$kotlinx_coroutines_core(th);
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                xx4Var.decrementUseCount(true);
                wp7.finallyEnd(1);
            }
        }
    }
}
