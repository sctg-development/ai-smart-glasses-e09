package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,297:1\n224#1,8:361\n236#1:369\n237#1,2:380\n239#1:384\n1#2:298\n1#2:304\n1#2:345\n277#3,5:299\n282#3,12:305\n294#3:339\n277#3,5:340\n282#3,12:346\n294#3:399\n186#4,3:317\n189#4,14:325\n186#4,3:358\n189#4,14:385\n91#5,5:320\n103#5,10:370\n114#5,2:382\n103#5,13:400\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n*L\n214#1:361,8\n215#1:369\n215#1:380,2\n215#1:384\n195#1:304\n213#1:345\n195#1:299,5\n195#1:305,12\n195#1:339\n213#1:340,5\n213#1:346,12\n213#1:399\n195#1:317,3\n195#1:325,14\n213#1:358,3\n213#1:385,14\n196#1:320,5\n215#1:370,10\n215#1:382,2\n236#1:400,13\n*E\n"})
public final class y74<T> extends b84<T> implements u13, uy2<T> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(y74.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    @dza
    @cb8
    public final g13 d;

    @dza
    @cb8
    public final uy2<T> e;

    @cb8
    @k1b
    public Object f;

    @dza
    @cb8
    public final Object m;

    /* JADX WARN: Multi-variable type inference failed */
    public y74(@dza g13 g13Var, @dza uy2<? super T> uy2Var) {
        super(-1);
        this.d = g13Var;
        this.e = uy2Var;
        this.f = z74.a;
        this.m = m8g.threadContextElements(getContext());
    }

    private final mo1<?> getReusableCancellableContinuation() {
        Object obj = C.get(this);
        if (obj instanceof mo1) {
            return (mo1) obj;
        }
        return null;
    }

    private final /* synthetic */ Object get_reusableCancellableContinuation$volatile() {
        return this._reusableCancellableContinuation$volatile;
    }

    public static /* synthetic */ void get_state$kotlinx_coroutines_core$annotations() {
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final /* synthetic */ void set_reusableCancellableContinuation$volatile(Object obj) {
        this._reusableCancellableContinuation$volatile = obj;
    }

    public final void awaitReusability$kotlinx_coroutines_core() {
        while (C.get(this) == z74.b) {
        }
    }

    @k1b
    public final mo1<T> claimReusableCancellableContinuation$kotlinx_coroutines_core() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                C.set(this, z74.b);
                return null;
            }
            if (obj instanceof mo1) {
                if (j4.a(C, this, obj, z74.b)) {
                    return (mo1) obj;
                }
            } else if (obj != z74.b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void dispatchYield$kotlinx_coroutines_core(@dza y03 y03Var, T t) {
        this.f = t;
        this.c = 1;
        this.d.dispatchYield(y03Var, this);
    }

    @Override // defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        uy2<T> uy2Var = this.e;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return this.e.getContext();
    }

    @Override // defpackage.b84
    @dza
    public uy2<T> getDelegate$kotlinx_coroutines_core() {
        return this;
    }

    @Override // defpackage.u13
    @k1b
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final boolean isReusable$kotlinx_coroutines_core() {
        return C.get(this) != null;
    }

    public final boolean postponeCancellation$kotlinx_coroutines_core(@dza Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            usf usfVar = z74.b;
            if (t08.areEqual(obj, usfVar)) {
                if (j4.a(C, this, usfVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (j4.a(C, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void release$kotlinx_coroutines_core() {
        awaitReusability$kotlinx_coroutines_core();
        mo1<?> reusableCancellableContinuation = getReusableCancellableContinuation();
        if (reusableCancellableContinuation != null) {
            reusableCancellableContinuation.detachChild$kotlinx_coroutines_core();
        }
    }

    public final void resumeCancellableWith$kotlinx_coroutines_core(@dza Object obj) {
        Object state = bj2.toState(obj);
        if (this.d.isDispatchNeeded(getContext())) {
            this.f = state;
            this.c = 1;
            this.d.mo4859dispatch(getContext(), this);
            return;
        }
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            this.f = state;
            this.c = 1;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(this);
            return;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            s68 s68Var = (s68) getContext().get(s68.y);
            if (s68Var == null || s68Var.isActive()) {
                uy2<T> uy2Var = this.e;
                Object obj2 = this.m;
                y03 context = uy2Var.getContext();
                Object objUpdateThreadContext = m8g.updateThreadContext(context, obj2);
                x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? d13.updateUndispatchedCompletion(uy2Var, context, objUpdateThreadContext) : null;
                try {
                    this.e.resumeWith(obj);
                    u1h u1hVar = u1h.a;
                    wp7.finallyStart(1);
                    if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                        m8g.restoreThreadContext(context, objUpdateThreadContext);
                    }
                    wp7.finallyEnd(1);
                } finally {
                    wp7.finallyStart(1);
                    if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                        m8g.restoreThreadContext(context, objUpdateThreadContext);
                    }
                    wp7.finallyEnd(1);
                }
            } else {
                CancellationException cancellationException = s68Var.getCancellationException();
                cancelCompletedResult$kotlinx_coroutines_core(state, cancellationException);
                lpd.a aVar = lpd.b;
                resumeWith(lpd.m3125constructorimpl(opd.createFailure(cancellationException)));
            }
            while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent()) {
            }
            wp7.finallyStart(1);
        } catch (Throwable th) {
            try {
                handleFatalException$kotlinx_coroutines_core(th);
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
                wp7.finallyEnd(1);
            }
        }
    }

    public final boolean resumeCancelled$kotlinx_coroutines_core(@k1b Object obj) {
        s68 s68Var = (s68) getContext().get(s68.y);
        if (s68Var == null || s68Var.isActive()) {
            return false;
        }
        CancellationException cancellationException = s68Var.getCancellationException();
        cancelCompletedResult$kotlinx_coroutines_core(obj, cancellationException);
        lpd.a aVar = lpd.b;
        resumeWith(lpd.m3125constructorimpl(opd.createFailure(cancellationException)));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[DONT_GENERATE] */
    public final void resumeUndispatchedWith$kotlinx_coroutines_core(@dza Object obj) {
        uy2<T> uy2Var = this.e;
        Object obj2 = this.m;
        y03 context = uy2Var.getContext();
        Object objUpdateThreadContext = m8g.updateThreadContext(context, obj2);
        x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? d13.updateUndispatchedCompletion(uy2Var, context, objUpdateThreadContext) : null;
        try {
            this.e.resumeWith(obj);
            u1h u1hVar = u1h.a;
        } finally {
            wp7.finallyStart(1);
            if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                m8g.restoreThreadContext(context, objUpdateThreadContext);
            }
            wp7.finallyEnd(1);
        }
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        Object state = bj2.toState(obj);
        if (this.d.isDispatchNeeded(getContext())) {
            this.f = state;
            this.c = 0;
            this.d.mo4859dispatch(getContext(), this);
            return;
        }
        xx4 eventLoop$kotlinx_coroutines_core = r8g.a.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop$kotlinx_coroutines_core.isUnconfinedLoopActive()) {
            this.f = state;
            this.c = 0;
            eventLoop$kotlinx_coroutines_core.dispatchUnconfined(this);
            return;
        }
        eventLoop$kotlinx_coroutines_core.incrementUseCount(true);
        try {
            y03 context = getContext();
            Object objUpdateThreadContext = m8g.updateThreadContext(context, this.m);
            try {
                this.e.resumeWith(obj);
                u1h u1hVar = u1h.a;
                m8g.restoreThreadContext(context, objUpdateThreadContext);
                while (eventLoop$kotlinx_coroutines_core.processUnconfinedEvent()) {
                }
            } catch (Throwable th) {
                m8g.restoreThreadContext(context, objUpdateThreadContext);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                handleFatalException$kotlinx_coroutines_core(th2);
            } finally {
                eventLoop$kotlinx_coroutines_core.decrementUseCount(true);
            }
        }
    }

    @Override // defpackage.b84
    @k1b
    public Object takeState$kotlinx_coroutines_core() {
        Object obj = this.f;
        this.f = z74.a;
        return obj;
    }

    @dza
    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + aj3.toDebugString(this.e) + g2.l;
    }

    @k1b
    public final Throwable tryReleaseClaimedContinuation$kotlinx_coroutines_core(@dza ko1<?> ko1Var) {
        usf usfVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            usfVar = z74.b;
            if (obj != usfVar) {
                if (obj instanceof Throwable) {
                    if (j4.a(C, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!j4.a(C, this, usfVar, ko1Var));
        return null;
    }
}
