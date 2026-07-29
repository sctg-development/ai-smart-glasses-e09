package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreAndMutexImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 5 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,396:1\n200#1,10:410\n200#1,10:420\n1#2:397\n369#3,12:398\n68#4,3:430\n42#4,8:433\n68#4,3:444\n42#4,8:447\n374#5:441\n374#5:442\n366#5:443\n377#5:455\n366#5:456\n374#5:457\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreAndMutexImpl\n*L\n192#1:410,10\n216#1:420,10\n182#1:398,12\n284#1:430,3\n284#1:433,8\n317#1:444,3\n317#1:447,8\n288#1:441\n294#1:442\n308#1:443\n323#1:455\n329#1:456\n332#1:457\n*E\n"})
public class ife {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ife.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(ife.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(ife.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(ife.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(ife.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;

    @dza
    public final an6<Throwable, u1h, y03, u1h> b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public /* synthetic */ class a extends eo6 implements wm6<Long, lfe, lfe> {
        public static final a a = new a();

        public a() {
            super(2, kfe.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final lfe invoke(long j, lfe lfeVar) {
            return kfe.createSegment(j, lfeVar);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ lfe invoke(Long l, lfe lfeVar) {
            return invoke(l.longValue(), lfeVar);
        }
    }

    public /* synthetic */ class b extends eo6 implements wm6<Long, lfe, lfe> {
        public static final b a = new b();

        public b() {
            super(2, kfe.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final lfe invoke(long j, lfe lfeVar) {
            return kfe.createSegment(j, lfeVar);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ lfe invoke(Long l, lfe lfeVar) {
            return invoke(l.longValue(), lfeVar);
        }
    }

    public ife(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        lfe lfeVar = new lfe(0L, null, 2);
        this.head$volatile = lfeVar;
        this.tail$volatile = lfeVar;
        this._availablePermits$volatile = i - i2;
        this.b = new an6() { // from class: hfe
            @Override // defpackage.an6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ife.onCancellationRelease$lambda$2(this.a, (Throwable) obj, (u1h) obj2, (y03) obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object acquireSlowPath(uy2<? super u1h> uy2Var) {
        mo1 orCreateCancellableContinuation = oo1.getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
        try {
            if (!addAcquireToQueue(orCreateCancellableContinuation)) {
                b(orCreateCancellableContinuation);
            }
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
    public final boolean addAcquireToQueue(boh bohVar) {
        Object objFindSegmentInternal;
        lfe lfeVar = (lfe) e.get(this);
        long andIncrement = f.getAndIncrement(this);
        a aVar = a.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        long j = andIncrement / ((long) kfe.f);
        loop0: while (true) {
            objFindSegmentInternal = qp2.findSegmentInternal(lfeVar, j, aVar);
            if (!ace.m113isClosedimpl(objFindSegmentInternal)) {
                sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(this);
                    if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                        break loop0;
                    }
                    if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (j4.a(atomicReferenceFieldUpdater, this, sbeVar, sbeVarM111getSegmentimpl)) {
                        if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        sbeVar.remove();
                        break loop0;
                    }
                    if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        sbeVarM111getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        lfe lfeVar2 = (lfe) ace.m111getSegmentimpl(objFindSegmentInternal);
        int i = (int) (andIncrement % ((long) kfe.f));
        if (omf.a(lfeVar2.getAcquirers(), i, null, bohVar)) {
            bohVar.invokeOnCancellation(lfeVar2, i);
            return true;
        }
        if (!omf.a(lfeVar2.getAcquirers(), i, kfe.b, kfe.c)) {
            return false;
        }
        if (bohVar instanceof ko1) {
            t08.checkNotNull(bohVar, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((ko1) bohVar).resume(u1h.a, this.b);
        } else {
            if (!(bohVar instanceof oce)) {
                throw new IllegalStateException(("unexpected: " + bohVar).toString());
            }
            ((oce) bohVar).selectInRegistrationPhase(u1h.a);
        }
        return true;
    }

    private final void coerceAvailablePermitsAtMaximum() {
        int i;
        do {
            i = g.get(this);
            if (i <= this.a) {
                return;
            }
        } while (!g.compareAndSet(this, i, this.a));
    }

    private final int decPermits() {
        int andDecrement;
        do {
            andDecrement = g.getAndDecrement(this);
        } while (andDecrement > this.a);
        return andDecrement;
    }

    private final /* synthetic */ long getDeqIdx$volatile() {
        return this.deqIdx$volatile;
    }

    private final /* synthetic */ long getEnqIdx$volatile() {
        return this.enqIdx$volatile;
    }

    private final /* synthetic */ Object getHead$volatile() {
        return this.head$volatile;
    }

    private final /* synthetic */ Object getTail$volatile() {
        return this.tail$volatile;
    }

    private final /* synthetic */ int get_availablePermits$volatile() {
        return this._availablePermits$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h onCancellationRelease$lambda$2(ife ifeVar, Throwable th, u1h u1hVar, y03 y03Var) {
        ifeVar.release();
        return u1h.a;
    }

    private final /* synthetic */ void setDeqIdx$volatile(long j) {
        this.deqIdx$volatile = j;
    }

    private final /* synthetic */ void setEnqIdx$volatile(long j) {
        this.enqIdx$volatile = j;
    }

    private final /* synthetic */ void setHead$volatile(Object obj) {
        this.head$volatile = obj;
    }

    private final /* synthetic */ void setTail$volatile(Object obj) {
        this.tail$volatile = obj;
    }

    private final /* synthetic */ void set_availablePermits$volatile(int i) {
        this._availablePermits$volatile = i;
    }

    private final boolean tryResumeAcquire(Object obj) {
        if (!(obj instanceof ko1)) {
            if (obj instanceof oce) {
                return ((oce) obj).trySelect(this, u1h.a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        ko1 ko1Var = (ko1) obj;
        Object objTryResume = ko1Var.tryResume(u1h.a, null, this.b);
        if (objTryResume == null) {
            return false;
        }
        ko1Var.completeResume(objTryResume);
        return true;
    }

    private final boolean tryResumeNextFromQueue() {
        Object objFindSegmentInternal;
        lfe lfeVar = (lfe) c.get(this);
        long andIncrement = d.getAndIncrement(this);
        long j = andIncrement / ((long) kfe.f);
        b bVar = b.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        loop0: while (true) {
            objFindSegmentInternal = qp2.findSegmentInternal(lfeVar, j, bVar);
            if (ace.m113isClosedimpl(objFindSegmentInternal)) {
                break;
            }
            sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
            while (true) {
                sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(this);
                if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                    break loop0;
                }
                if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (j4.a(atomicReferenceFieldUpdater, this, sbeVar, sbeVarM111getSegmentimpl)) {
                    if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                        break loop0;
                    }
                    sbeVar.remove();
                    break loop0;
                }
                if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                    sbeVarM111getSegmentimpl.remove();
                }
            }
        }
        lfe lfeVar2 = (lfe) ace.m111getSegmentimpl(objFindSegmentInternal);
        lfeVar2.cleanPrev();
        if (lfeVar2.c > j) {
            return false;
        }
        int i = (int) (andIncrement % ((long) kfe.f));
        Object andSet = lfeVar2.getAcquirers().getAndSet(i, kfe.b);
        if (andSet != null) {
            if (andSet == kfe.e) {
                return false;
            }
            return tryResumeAcquire(andSet);
        }
        int i2 = kfe.a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (lfeVar2.getAcquirers().get(i) == kfe.c) {
                return true;
            }
        }
        return !omf.a(lfeVar2.getAcquirers(), i, kfe.b, kfe.d);
    }

    @k1b
    public final Object acquire(@dza uy2<? super u1h> uy2Var) {
        if (decPermits() > 0) {
            return u1h.a;
        }
        Object objAcquireSlowPath = acquireSlowPath(uy2Var);
        return objAcquireSlowPath == w08.getCOROUTINE_SUSPENDED() ? objAcquireSlowPath : u1h.a;
    }

    public final void b(@dza ko1<? super u1h> ko1Var) {
        while (decPermits() <= 0) {
            t08.checkNotNull(ko1Var, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (addAcquireToQueue((boh) ko1Var)) {
                return;
            }
        }
        ko1Var.resume(u1h.a, this.b);
    }

    public final void c(@dza oce<?> oceVar, @k1b Object obj) {
        while (decPermits() <= 0) {
            t08.checkNotNull(oceVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (addAcquireToQueue((boh) oceVar)) {
                return;
            }
        }
        oceVar.selectInRegistrationPhase(u1h.a);
    }

    public final int getAvailablePermits() {
        return Math.max(g.get(this), 0);
    }

    public final void release() {
        do {
            int andIncrement = g.getAndIncrement(this);
            if (andIncrement >= this.a) {
                coerceAvailablePermitsAtMaximum();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!tryResumeNextFromQueue());
    }

    public final boolean tryAcquire() {
        while (true) {
            int i = g.get(this);
            if (i > this.a) {
                coerceAvailablePermitsAtMaximum();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (g.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }

    private final <W> void acquire(W w, gm6<? super W, Boolean> gm6Var, gm6<? super W, u1h> gm6Var2) {
        while (decPermits() <= 0) {
            if (gm6Var.invoke(w).booleanValue()) {
                return;
            }
        }
        gm6Var2.invoke(w);
    }
}
