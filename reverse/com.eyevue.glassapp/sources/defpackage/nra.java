package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n369#2,12:315\n1#3:327\n*S KotlinDebug\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n*L\n171#1:315,12\n*E\n"})
public class nra extends ife implements ira {
    public static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(nra.class, Object.class, "owner$volatile");

    @dza
    public final an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> h;
    private volatile /* synthetic */ Object owner$volatile;

    @p9f({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
    public final class a implements ko1<u1h>, boh {

        @dza
        @cb8
        public final mo1<u1h> a;

        @cb8
        @k1b
        public final Object b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@k1b mo1<? super u1h> mo1Var, Object obj) {
            this.a = mo1Var;
            this.b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1h resume$lambda$6(nra nraVar, a aVar, Throwable th) {
            nraVar.unlock(aVar.b);
            return u1h.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1h tryResume$lambda$3(nra nraVar, a aVar, Throwable th, u1h u1hVar, y03 y03Var) {
            nra.getOwner$volatile$FU().set(nraVar, aVar.b);
            nraVar.unlock(aVar.b);
            return u1h.a;
        }

        @Override // defpackage.ko1
        public boolean cancel(@k1b Throwable th) {
            return this.a.cancel(th);
        }

        @Override // defpackage.ko1
        @sx7
        public void completeResume(@dza Object obj) {
            this.a.completeResume(obj);
        }

        @Override // defpackage.uy2
        @dza
        public y03 getContext() {
            return this.a.getContext();
        }

        @Override // defpackage.ko1
        @sx7
        public void initCancellability() {
            this.a.initCancellability();
        }

        @Override // defpackage.ko1
        public void invokeOnCancellation(@dza gm6<? super Throwable, u1h> gm6Var) {
            this.a.invokeOnCancellation(gm6Var);
        }

        @Override // defpackage.ko1
        public boolean isActive() {
            return this.a.isActive();
        }

        @Override // defpackage.ko1
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // defpackage.ko1
        public boolean isCompleted() {
            return this.a.isCompleted();
        }

        @qz3(level = uz3.WARNING, message = "Use the overload that also accepts the `value` and the coroutine context in lambda", replaceWith = @bkd(expression = "resume(value) { cause, _, _ -> onCancellation(cause) }", imports = {}))
        /* JADX INFO: renamed from: resume, reason: avoid collision after fix types in other method */
        public void resume2(@dza u1h u1hVar, @k1b gm6<? super Throwable, u1h> gm6Var) {
            this.a.resume(u1hVar, gm6Var);
        }

        @Override // defpackage.ko1
        @q55
        public void resumeUndispatched(@dza g13 g13Var, @dza u1h u1hVar) {
            this.a.resumeUndispatched(g13Var, u1hVar);
        }

        @Override // defpackage.ko1
        @q55
        public void resumeUndispatchedWithException(@dza g13 g13Var, @dza Throwable th) {
            this.a.resumeUndispatchedWithException(g13Var, th);
        }

        @Override // defpackage.uy2
        public void resumeWith(@dza Object obj) {
            this.a.resumeWith(obj);
        }

        @Override // defpackage.ko1
        @sx7
        @k1b
        public Object tryResume(@dza u1h u1hVar, @k1b Object obj) {
            return this.a.tryResume(u1hVar, obj);
        }

        @Override // defpackage.ko1
        @sx7
        @k1b
        public Object tryResumeWithException(@dza Throwable th) {
            return this.a.tryResumeWithException(th);
        }

        @Override // defpackage.boh
        public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
            this.a.invokeOnCancellation(sbeVar, i);
        }

        @Override // defpackage.ko1
        public /* bridge */ /* synthetic */ void resume(u1h u1hVar, gm6 gm6Var) {
            resume2(u1hVar, (gm6<? super Throwable, u1h>) gm6Var);
        }

        @Override // defpackage.ko1
        public /* bridge */ /* synthetic */ void resume(Object obj, an6 an6Var) {
            resume((u1h) obj, (an6<? super Throwable, ? super u1h, ? super y03, u1h>) an6Var);
        }

        @Override // defpackage.ko1
        public /* bridge */ /* synthetic */ Object tryResume(Object obj, Object obj2, an6 an6Var) {
            return tryResume((u1h) obj, obj2, (an6<? super Throwable, ? super u1h, ? super y03, u1h>) an6Var);
        }

        public <R extends u1h> void resume(@dza R r, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var) {
            nra.getOwner$volatile$FU().set(nra.this, this.b);
            mo1<u1h> mo1Var = this.a;
            final nra nraVar = nra.this;
            mo1Var.resume(r, new gm6() { // from class: mra
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return nra.a.resume$lambda$6(nraVar, this, (Throwable) obj);
                }
            });
        }

        @k1b
        public <R extends u1h> Object tryResume(@dza R r, @k1b Object obj, @k1b an6<? super Throwable, ? super R, ? super y03, u1h> an6Var) {
            final nra nraVar = nra.this;
            Object objTryResume = this.a.tryResume(r, obj, new an6() { // from class: lra
                @Override // defpackage.an6
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return nra.a.tryResume$lambda$3(nraVar, this, (Throwable) obj2, (u1h) obj3, (y03) obj4);
                }
            });
            if (objTryResume != null) {
                nra.getOwner$volatile$FU().set(nra.this, this.b);
            }
            return objTryResume;
        }
    }

    @p9f({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
    public final class b<Q> implements pce<Q> {

        @dza
        @cb8
        public final pce<Q> a;

        @cb8
        @k1b
        public final Object b;

        public b(@k1b pce<Q> pceVar, Object obj) {
            this.a = pceVar;
            this.b = obj;
        }

        @Override // defpackage.oce
        public void disposeOnCompletion(@dza b94 b94Var) {
            this.a.disposeOnCompletion(b94Var);
        }

        @Override // defpackage.oce
        @dza
        public y03 getContext() {
            return this.a.getContext();
        }

        @Override // defpackage.boh
        public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
            this.a.invokeOnCancellation(sbeVar, i);
        }

        @Override // defpackage.oce
        public void selectInRegistrationPhase(@k1b Object obj) {
            nra.getOwner$volatile$FU().set(nra.this, this.b);
            this.a.selectInRegistrationPhase(obj);
        }

        @Override // defpackage.oce
        public boolean trySelect(@dza Object obj, @k1b Object obj2) {
            boolean zTrySelect = this.a.trySelect(obj, obj2);
            nra nraVar = nra.this;
            if (zTrySelect) {
                nra.getOwner$volatile$FU().set(nraVar, this.b);
            }
            return zTrySelect;
        }
    }

    public /* synthetic */ class c extends eo6 implements an6<nra, oce<?>, Object, u1h> {
        public static final c a = new c();

        public c() {
            super(3, nra.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(nra nraVar, oce<?> oceVar, Object obj) {
            invoke2(nraVar, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(nra nraVar, oce<?> oceVar, Object obj) {
            nraVar.h(oceVar, obj);
        }
    }

    public /* synthetic */ class d extends eo6 implements an6<nra, Object, Object, Object> {
        public static final d a = new d();

        public d() {
            super(3, nra.class, "onLockProcessResult", "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.an6
        public final Object invoke(nra nraVar, Object obj, Object obj2) {
            return nraVar.g(obj, obj2);
        }
    }

    public nra(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : ora.a;
        this.h = new an6() { // from class: kra
            @Override // defpackage.an6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return nra.onSelectCancellationUnlockConstructor$lambda$1(this.a, (oce) obj, obj2, obj3);
            }
        };
    }

    public static /* synthetic */ Object f(nra nraVar, Object obj, uy2<? super u1h> uy2Var) {
        Object objLockSuspend;
        return (!nraVar.tryLock(obj) && (objLockSuspend = nraVar.lockSuspend(obj, uy2Var)) == w08.getCOROUTINE_SUSPENDED()) ? objLockSuspend : u1h.a;
    }

    public static /* synthetic */ void getOnLock$annotations() {
    }

    private final /* synthetic */ Object getOwner$volatile() {
        return this.owner$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater getOwner$volatile$FU() {
        return i;
    }

    private final int holdsLockImpl(Object obj) {
        while (isLocked()) {
            Object obj2 = i.get(this);
            if (obj2 != ora.a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object lockSuspend(Object obj, uy2<? super u1h> uy2Var) {
        mo1 orCreateCancellableContinuation = oo1.getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
        try {
            b(new a(orCreateCancellableContinuation, obj));
            Object result = orCreateCancellableContinuation.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final an6 onSelectCancellationUnlockConstructor$lambda$1(final nra nraVar, oce oceVar, final Object obj, Object obj2) {
        return new an6() { // from class: jra
            @Override // defpackage.an6
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return nra.onSelectCancellationUnlockConstructor$lambda$1$lambda$0(this.a, obj, (Throwable) obj3, obj4, (y03) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h onSelectCancellationUnlockConstructor$lambda$1$lambda$0(nra nraVar, Object obj, Throwable th, Object obj2, y03 y03Var) {
        nraVar.unlock(obj);
        return u1h.a;
    }

    private final /* synthetic */ void setOwner$volatile(Object obj) {
        this.owner$volatile = obj;
    }

    private final int tryLockImpl(Object obj) {
        while (!tryAcquire()) {
            if (obj == null) {
                return 1;
            }
            int iHoldsLockImpl = holdsLockImpl(obj);
            if (iHoldsLockImpl == 1) {
                return 2;
            }
            if (iHoldsLockImpl == 2) {
                return 1;
            }
        }
        i.set(this, obj);
        return 0;
    }

    @k1b
    public Object g(@k1b Object obj, @k1b Object obj2) {
        if (!t08.areEqual(obj2, ora.b)) {
            return this;
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // defpackage.ira
    @dza
    public kce<Object, ira> getOnLock() {
        c cVar = c.a;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        an6 an6Var = (an6) kug.beforeCheckcastToFunctionOfArity(cVar, 3);
        d dVar = d.a;
        t08.checkNotNull(dVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new lce(this, an6Var, (an6) kug.beforeCheckcastToFunctionOfArity(dVar, 3), this.h);
    }

    public void h(@dza oce<?> oceVar, @k1b Object obj) {
        if (obj != null && holdsLock(obj)) {
            oceVar.selectInRegistrationPhase(ora.b);
        } else {
            t08.checkNotNull(oceVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
            c(new b((pce) oceVar, obj), obj);
        }
    }

    @Override // defpackage.ira
    public boolean holdsLock(@dza Object obj) {
        return holdsLockImpl(obj) == 1;
    }

    @Override // defpackage.ira
    public boolean isLocked() {
        return getAvailablePermits() == 0;
    }

    @Override // defpackage.ira
    @k1b
    public Object lock(@k1b Object obj, @dza uy2<? super u1h> uy2Var) {
        return f(this, obj, uy2Var);
    }

    @dza
    public String toString() {
        return "Mutex@" + aj3.getHexAddress(this) + "[isLocked=" + isLocked() + ",owner=" + i.get(this) + g2.l;
    }

    @Override // defpackage.ira
    public boolean tryLock(@k1b Object obj) {
        int iTryLockImpl = tryLockImpl(obj);
        if (iTryLockImpl == 0) {
            return true;
        }
        if (iTryLockImpl == 1) {
            return false;
        }
        if (iTryLockImpl != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // defpackage.ira
    public void unlock(@k1b Object obj) {
        while (isLocked()) {
            Object obj2 = i.get(this);
            if (obj2 != ora.a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (j4.a(i, this, obj2, ora.a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }
}
