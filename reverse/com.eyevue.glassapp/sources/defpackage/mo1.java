package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImplKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,701:1\n227#1,10:705\n227#1,10:716\n1#2:702\n20#3:703\n20#3:704\n18#3:715\n17#3:726\n18#3,3:727\n17#3:730\n18#3,3:731\n18#3:738\n17#3,4:739\n57#4,2:734\n57#4,2:736\n57#4,2:743\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n239#1:705,10\n244#1:716,10\n69#1:703\n155#1:704\n242#1:715\n271#1:726\n272#1:727,3\n281#1:730\n282#1:731,3\n387#1:738\n390#1:739,4\n323#1:734,2\n333#1:736,2\n614#1:743,2\n*E\n"})
@o1d
public class mo1<T> extends b84<T> implements ko1<T>, u13, boh {
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    @dza
    public final uy2<T> d;

    @dza
    public final y03 e;
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(mo1.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(mo1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(mo1.class, Object.class, "_parentHandle$volatile");

    /* JADX WARN: Multi-variable type inference failed */
    public mo1(@dza uy2<? super T> uy2Var, int i) {
        super(i);
        this.d = uy2Var;
        this.e = uy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = z8.a;
    }

    private final Void alreadyResumedError(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void callCancelHandlerSafely(dm6<u1h> dm6Var) {
        try {
            dm6Var.invoke();
        } catch (Throwable th) {
            k13.handleCoroutineException(getContext(), new yi2("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    private final void callSegmentOnCancellation(sbe<?> sbeVar, Throwable th) {
        int i = f.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            sbeVar.onCancellation(i, th, getContext());
        } catch (Throwable th2) {
            k13.handleCoroutineException(getContext(), new yi2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean cancelLater(Throwable th) {
        if (!isReusable()) {
            return false;
        }
        uy2<T> uy2Var = this.d;
        t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((y74) uy2Var).postponeCancellation$kotlinx_coroutines_core(th);
    }

    private final void detachChildIfNonResuable() {
        if (isReusable()) {
            return;
        }
        detachChild$kotlinx_coroutines_core();
    }

    private final void dispatchResume(int i) {
        if (tryResume()) {
            return;
        }
        c84.dispatch(this, i);
    }

    private final b94 getParentHandle() {
        return (b94) C.get(this);
    }

    private final String getStateDebugRepresentation() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof zya) {
            return "Active";
        }
        return state$kotlinx_coroutines_core instanceof xo1 ? "Cancelled" : "Completed";
    }

    private final /* synthetic */ int get_decisionAndIndex$volatile() {
        return this._decisionAndIndex$volatile;
    }

    private final /* synthetic */ Object get_parentHandle$volatile() {
        return this._parentHandle$volatile;
    }

    private final /* synthetic */ Object get_state$volatile() {
        return this._state$volatile;
    }

    private final b94 installParentHandle() {
        s68 s68Var = (s68) getContext().get(s68.y);
        if (s68Var == null) {
            return null;
        }
        b94 b94VarInvokeOnCompletion$default = z68.invokeOnCompletion$default(s68Var, false, new rw1(this), 1, null);
        j4.a(C, this, null, b94VarInvokeOnCompletion$default);
        return b94VarInvokeOnCompletion$default;
    }

    private final void invokeOnCancellationImpl(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof z8) {
                if (j4.a(m, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof ao1) || (obj2 instanceof sbe)) {
                multipleHandlersError(obj, obj2);
            } else {
                if (obj2 instanceof xi2) {
                    xi2 xi2Var = (xi2) obj2;
                    if (!xi2Var.makeHandled()) {
                        multipleHandlersError(obj, obj2);
                    }
                    if (obj2 instanceof xo1) {
                        if (!(obj2 instanceof xi2)) {
                            xi2Var = null;
                        }
                        Throwable th = xi2Var != null ? xi2Var.a : null;
                        if (obj instanceof ao1) {
                            callCancelHandler((ao1) obj, th);
                            return;
                        } else {
                            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            callSegmentOnCancellation((sbe) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof vi2) {
                    vi2 vi2Var = (vi2) obj2;
                    if (vi2Var.b != null) {
                        multipleHandlersError(obj, obj2);
                    }
                    if (obj instanceof sbe) {
                        return;
                    }
                    t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    ao1 ao1Var = (ao1) obj;
                    if (vi2Var.getCancelled()) {
                        callCancelHandler(ao1Var, vi2Var.e);
                        return;
                    } else {
                        if (j4.a(m, this, obj2, vi2.copy$default(vi2Var, null, ao1Var, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof sbe) {
                        return;
                    }
                    t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (j4.a(m, this, obj2, new vi2(obj2, (ao1) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean isReusable() {
        if (c84.isReusableMode(this.c)) {
            uy2<T> uy2Var = this.d;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((y74) uy2Var).isReusable$kotlinx_coroutines_core()) {
                return true;
            }
        }
        return false;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, gm6<? super Integer, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    private final void multipleHandlersError(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h resume$lambda$13$lambda$12(gm6 gm6Var, Throwable th, Object obj, y03 y03Var) {
        gm6Var.invoke(th);
        return u1h.a;
    }

    public static /* synthetic */ void resumeImpl$kotlinx_coroutines_core$default(mo1 mo1Var, Object obj, int i, an6 an6Var, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            an6Var = null;
        }
        mo1Var.resumeImpl$kotlinx_coroutines_core(obj, i, an6Var);
    }

    private final <R> Object resumedState(zya zyaVar, R r, int i, an6<? super Throwable, ? super R, ? super y03, u1h> an6Var, Object obj) {
        if (r instanceof xi2) {
            return r;
        }
        if (!c84.isCancellableMode(i) && obj == null) {
            return r;
        }
        if (an6Var == null && !(zyaVar instanceof ao1) && obj == null) {
            return r;
        }
        return new vi2(r, zyaVar instanceof ao1 ? (ao1) zyaVar : null, an6Var, obj, null, 16, null);
    }

    private final /* synthetic */ void set_decisionAndIndex$volatile(int i) {
        this._decisionAndIndex$volatile = i;
    }

    private final /* synthetic */ void set_parentHandle$volatile(Object obj) {
        this._parentHandle$volatile = obj;
    }

    private final /* synthetic */ void set_state$volatile(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean tryResume() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    private final <R> usf tryResumeImpl(R r, Object obj, an6<? super Throwable, ? super R, ? super y03, u1h> an6Var) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof zya)) {
                if ((obj2 instanceof vi2) && obj != null && ((vi2) obj2).d == obj) {
                    return no1.g;
                }
                return null;
            }
        } while (!j4.a(m, this, obj2, resumedState((zya) obj2, r, this.c, an6Var, obj)));
        detachChildIfNonResuable();
        return no1.g;
    }

    private final boolean trySuspend() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    private final /* synthetic */ void update$atomicfu(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, gm6<? super Integer, Integer> gm6Var) {
        int i;
        do {
            i = atomicIntegerFieldUpdater.get(obj);
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i, gm6Var.invoke(Integer.valueOf(i)).intValue()));
    }

    @dza
    public String b() {
        return "CancellableContinuation";
    }

    public final void callCancelHandler(@dza ao1 ao1Var, @k1b Throwable th) {
        try {
            ao1Var.invoke(th);
        } catch (Throwable th2) {
            k13.handleCoroutineException(getContext(), new yi2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void callOnCancellation(@dza an6<? super Throwable, ? super R, ? super y03, u1h> an6Var, @dza Throwable th, R r) {
        try {
            an6Var.invoke(th, r, getContext());
        } catch (Throwable th2) {
            k13.handleCoroutineException(getContext(), new yi2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.ko1
    public boolean cancel(@k1b Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof zya)) {
                return false;
            }
        } while (!j4.a(m, this, obj, new xo1(this, th, (obj instanceof ao1) || (obj instanceof sbe))));
        zya zyaVar = (zya) obj;
        if (zyaVar instanceof ao1) {
            callCancelHandler((ao1) obj, th);
        } else if (zyaVar instanceof sbe) {
            callSegmentOnCancellation((sbe) obj, th);
        }
        detachChildIfNonResuable();
        dispatchResume(this.c);
        return true;
    }

    @Override // defpackage.b84
    public void cancelCompletedResult$kotlinx_coroutines_core(@k1b Object obj, @dza Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof zya) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof xi2) {
                return;
            }
            if (obj2 instanceof vi2) {
                vi2 vi2Var = (vi2) obj2;
                if (vi2Var.getCancelled()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                if (j4.a(m, this, obj2, vi2.copy$default(vi2Var, null, null, null, null, th, 15, null))) {
                    vi2Var.invokeHandlers(this, th);
                    return;
                }
            } else {
                if (j4.a(m, this, obj2, new vi2(obj2, null, null, null, th, 14, null))) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.ko1
    public void completeResume(@dza Object obj) {
        dispatchResume(this.c);
    }

    public final void detachChild$kotlinx_coroutines_core() {
        b94 parentHandle = getParentHandle();
        if (parentHandle == null) {
            return;
        }
        parentHandle.dispose();
        C.set(this, dya.a);
    }

    @Override // defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        uy2<T> uy2Var = this.d;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return this.e;
    }

    @dza
    public Throwable getContinuationCancellationCause(@dza s68 s68Var) {
        return s68Var.getCancellationException();
    }

    @Override // defpackage.b84
    @dza
    public final uy2<T> getDelegate$kotlinx_coroutines_core() {
        return this.d;
    }

    @Override // defpackage.b84
    @k1b
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@k1b Object obj) {
        Throwable exceptionalResult$kotlinx_coroutines_core = super.getExceptionalResult$kotlinx_coroutines_core(obj);
        if (exceptionalResult$kotlinx_coroutines_core != null) {
            return exceptionalResult$kotlinx_coroutines_core;
        }
        return null;
    }

    @k1b
    @o1d
    public final Object getResult() {
        s68 s68Var;
        boolean zIsReusable = isReusable();
        if (trySuspend()) {
            if (getParentHandle() == null) {
                installParentHandle();
            }
            if (zIsReusable) {
                releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            }
            return w08.getCOROUTINE_SUSPENDED();
        }
        if (zIsReusable) {
            releaseClaimedReusableContinuation$kotlinx_coroutines_core();
        }
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof xi2) {
            throw ((xi2) state$kotlinx_coroutines_core).a;
        }
        if (!c84.isCancellableMode(this.c) || (s68Var = (s68) getContext().get(s68.y)) == null || s68Var.isActive()) {
            return getSuccessfulResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core);
        }
        CancellationException cancellationException = s68Var.getCancellationException();
        cancelCompletedResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core, cancellationException);
        throw cancellationException;
    }

    @Override // defpackage.u13
    @k1b
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @k1b
    public final Object getState$kotlinx_coroutines_core() {
        return m.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b84
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@k1b Object obj) {
        return obj instanceof vi2 ? (T) ((vi2) obj).a : obj;
    }

    @Override // defpackage.ko1
    public void initCancellability() {
        b94 b94VarInstallParentHandle = installParentHandle();
        if (b94VarInstallParentHandle != null && isCompleted()) {
            b94VarInstallParentHandle.dispose();
            C.set(this, dya.a);
        }
    }

    @Override // defpackage.boh
    public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        invokeOnCancellationImpl(sbeVar);
    }

    public final void invokeOnCancellationInternal$kotlinx_coroutines_core(@dza ao1 ao1Var) {
        invokeOnCancellationImpl(ao1Var);
    }

    @Override // defpackage.ko1
    public boolean isActive() {
        return getState$kotlinx_coroutines_core() instanceof zya;
    }

    @Override // defpackage.ko1
    public boolean isCancelled() {
        return getState$kotlinx_coroutines_core() instanceof xo1;
    }

    @Override // defpackage.ko1
    public boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof zya);
    }

    public final void parentCancelled$kotlinx_coroutines_core(@dza Throwable th) {
        if (cancelLater(th)) {
            return;
        }
        cancel(th);
        detachChildIfNonResuable();
    }

    public final void releaseClaimedReusableContinuation$kotlinx_coroutines_core() {
        Throwable thTryReleaseClaimedContinuation$kotlinx_coroutines_core;
        uy2<T> uy2Var = this.d;
        y74 y74Var = uy2Var instanceof y74 ? (y74) uy2Var : null;
        if (y74Var == null || (thTryReleaseClaimedContinuation$kotlinx_coroutines_core = y74Var.tryReleaseClaimedContinuation$kotlinx_coroutines_core(this)) == null) {
            return;
        }
        detachChild$kotlinx_coroutines_core();
        cancel(thTryReleaseClaimedContinuation$kotlinx_coroutines_core);
    }

    @fb8(name = "resetStateReusable")
    public final boolean resetStateReusable() {
        Object obj = m.get(this);
        if ((obj instanceof vi2) && ((vi2) obj).d != null) {
            detachChild$kotlinx_coroutines_core();
            return false;
        }
        f.set(this, 536870911);
        m.set(this, z8.a);
        return true;
    }

    @Override // defpackage.ko1
    public void resume(T t, @k1b final gm6<? super Throwable, u1h> gm6Var) {
        resumeImpl$kotlinx_coroutines_core(t, this.c, gm6Var != null ? new an6() { // from class: lo1
            @Override // defpackage.an6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return mo1.resume$lambda$13$lambda$12(gm6Var, (Throwable) obj, obj2, (y03) obj3);
            }
        } : null);
    }

    public final <R> void resumeImpl$kotlinx_coroutines_core(R r, int i, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof zya)) {
                if (obj instanceof xo1) {
                    xo1 xo1Var = (xo1) obj;
                    if (xo1Var.makeResumed()) {
                        if (an6Var != null) {
                            callOnCancellation(an6Var, xo1Var.a, r);
                            return;
                        }
                        return;
                    }
                }
                alreadyResumedError(r);
                throw new bg8();
            }
        } while (!j4.a(m, this, obj, resumedState((zya) obj, r, i, an6Var, null)));
        detachChildIfNonResuable();
        dispatchResume(i);
    }

    @Override // defpackage.ko1
    public void resumeUndispatched(@dza g13 g13Var, T t) {
        uy2<T> uy2Var = this.d;
        y74 y74Var = uy2Var instanceof y74 ? (y74) uy2Var : null;
        resumeImpl$kotlinx_coroutines_core$default(this, t, (y74Var != null ? y74Var.d : null) == g13Var ? 4 : this.c, null, 4, null);
    }

    @Override // defpackage.ko1
    public void resumeUndispatchedWithException(@dza g13 g13Var, @dza Throwable th) {
        uy2<T> uy2Var = this.d;
        y74 y74Var = uy2Var instanceof y74 ? (y74) uy2Var : null;
        resumeImpl$kotlinx_coroutines_core$default(this, new xi2(th, false, 2, null), (y74Var != null ? y74Var.d : null) == g13Var ? 4 : this.c, null, 4, null);
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        resumeImpl$kotlinx_coroutines_core$default(this, bj2.toState(obj, this), this.c, null, 4, null);
    }

    @Override // defpackage.b84
    @k1b
    public Object takeState$kotlinx_coroutines_core() {
        return getState$kotlinx_coroutines_core();
    }

    @dza
    public String toString() {
        return b() + '(' + aj3.toDebugString(this.d) + "){" + getStateDebugRepresentation() + "}@" + aj3.getHexAddress(this);
    }

    @Override // defpackage.ko1
    @k1b
    public Object tryResumeWithException(@dza Throwable th) {
        return tryResumeImpl(new xi2(th, false, 2, null), null, null);
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    @Override // defpackage.ko1
    public <R extends T> void resume(R r, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var) {
        resumeImpl$kotlinx_coroutines_core(r, this.c, an6Var);
    }

    @Override // defpackage.ko1
    public void invokeOnCancellation(@dza gm6<? super Throwable, u1h> gm6Var) {
        oo1.invokeOnCancellation(this, new ao1.a(gm6Var));
    }

    @Override // defpackage.ko1
    @k1b
    public Object tryResume(T t, @k1b Object obj) {
        return tryResumeImpl(t, obj, null);
    }

    @Override // defpackage.ko1
    @k1b
    public <R extends T> Object tryResume(R r, @k1b Object obj, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var) {
        return tryResumeImpl(r, obj, an6Var);
    }
}
