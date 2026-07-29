package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,297:1\n277#1,5:305\n282#1,12:311\n294#1:379\n281#1:381\n282#1,12:383\n294#1:412\n207#2,7:298\n214#2,23:326\n237#2,2:359\n239#2:363\n217#2:364\n219#2:380\n1#3:310\n1#3:382\n1#3:413\n186#4,3:323\n189#4,14:365\n186#4,17:395\n186#4,17:414\n103#5,10:349\n114#5,2:361\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n262#1:305,5\n262#1:311,12\n262#1:379\n267#1:381\n267#1:383,12\n267#1:412\n262#1:298,7\n262#1:326,23\n262#1:359,2\n262#1:363\n262#1:364\n262#1:380\n262#1:310\n267#1:382\n262#1:323,3\n262#1:365,14\n267#1:395,17\n293#1:414,17\n262#1:349,10\n262#1:361,2\n*E\n"})
public final class z74 {

    @dza
    public static final usf a = new usf("UNDEFINED");

    @dza
    @cb8
    public static final usf b = new usf("REUSABLE_CLAIMED");

    public static /* synthetic */ boolean a(y74 y74Var, Object obj, int i, boolean z, dm6 dm6Var, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (z && eventLoop$kotlinx_coroutines_core.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            y74Var.f = obj;
            y74Var.c = i;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(y74Var);
            return true;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            dm6Var.invoke();
            do {
            } while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent());
            wp7.finallyStart(1);
        } catch (Throwable th) {
            try {
                y74Var.handleFatalException$kotlinx_coroutines_core(th);
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
                wp7.finallyEnd(1);
            }
        }
        return false;
    }

    private static final boolean executeUnconfined(y74<?> y74Var, Object obj, int i, boolean z, dm6<u1h> dm6Var) {
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (z && eventLoop$kotlinx_coroutines_core.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            y74Var.f = obj;
            y74Var.c = i;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(y74Var);
            return true;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            dm6Var.invoke();
            do {
            } while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent());
            wp7.finallyStart(1);
        } catch (Throwable th) {
            try {
                y74Var.handleFatalException$kotlinx_coroutines_core(th);
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
                wp7.finallyEnd(1);
            }
        }
        return false;
    }

    @sx7
    public static final <T> void resumeCancellableWith(@dza uy2<? super T> uy2Var, @dza Object obj) {
        if (!(uy2Var instanceof y74)) {
            uy2Var.resumeWith(obj);
            return;
        }
        y74 y74Var = (y74) uy2Var;
        Object state = bj2.toState(obj);
        if (y74Var.d.isDispatchNeeded(y74Var.getContext())) {
            y74Var.f = state;
            y74Var.c = 1;
            y74Var.d.mo4859dispatch(y74Var.getContext(), y74Var);
            return;
        }
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            y74Var.f = state;
            y74Var.c = 1;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(y74Var);
            return;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            s68 s68Var = (s68) y74Var.getContext().get(s68.y);
            if (s68Var == null || s68Var.isActive()) {
                uy2<T> uy2Var2 = y74Var.e;
                Object obj2 = y74Var.m;
                y03 context = uy2Var2.getContext();
                Object objUpdateThreadContext = m8g.updateThreadContext(context, obj2);
                x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? d13.updateUndispatchedCompletion(uy2Var2, context, objUpdateThreadContext) : null;
                try {
                    y74Var.e.resumeWith(obj);
                    u1h u1hVar = u1h.a;
                    if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                        m8g.restoreThreadContext(context, objUpdateThreadContext);
                    }
                } catch (Throwable th) {
                    if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                        m8g.restoreThreadContext(context, objUpdateThreadContext);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationException = s68Var.getCancellationException();
                y74Var.cancelCompletedResult$kotlinx_coroutines_core(state, cancellationException);
                lpd.a aVar = lpd.b;
                y74Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(cancellationException)));
            }
            while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent()) {
            }
        } catch (Throwable th2) {
            try {
                y74Var.handleFatalException$kotlinx_coroutines_core(th2);
            } finally {
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
            }
        }
    }

    public static final boolean yieldUndispatched(@dza y74<? super u1h> y74Var) {
        u1h u1hVar = u1h.a;
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedQueueEmpty()) {
            return false;
        }
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            y74Var.f = u1hVar;
            y74Var.c = 1;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(y74Var);
            return true;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            y74Var.run();
            do {
            } while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent());
        } catch (Throwable th) {
            try {
                y74Var.handleFatalException$kotlinx_coroutines_core(th);
            } finally {
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
            }
        }
        return false;
    }
}
