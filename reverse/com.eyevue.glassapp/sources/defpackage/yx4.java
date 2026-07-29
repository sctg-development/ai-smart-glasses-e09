package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 3 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n53#2:548\n51#3:549\n52#3,7:552\n27#4:550\n16#5:551\n1#6:559\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n263#1:548\n336#1:549\n336#1:552,7\n336#1:550\n336#1:551\n*E\n"})
public abstract class yx4 extends zx4 implements pw3 {
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(yx4.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(yx4.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater C = AtomicIntegerFieldUpdater.newUpdater(yx4.class, "_isCompleted$volatile");

    @p9f({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
    public final class a extends c {

        @dza
        public final ko1<u1h> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza long j, ko1<? super u1h> ko1Var) {
            super(j);
            this.c = ko1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.resumeUndispatched(yx4.this, u1h.a);
        }

        @Override // yx4.c
        @dza
        public String toString() {
            return super.toString() + this.c;
        }
    }

    public static final class b extends c {

        @dza
        public final Runnable c;

        public b(long j, @dza Runnable runnable) {
            super(j);
            this.c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.run();
        }

        @Override // yx4.c
        @dza
        public String toString() {
            return super.toString() + this.c;
        }
    }

    @p9f({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n1#1,547:1\n27#2:548\n27#2:551\n27#2:560\n16#3:549\n16#3:552\n16#3:561\n63#4:550\n64#4,7:553\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n*L\n441#1:548\n443#1:551\n483#1:560\n441#1:549\n443#1:552\n483#1:561\n443#1:550\n443#1:553,7\n*E\n"})
    public static abstract class c implements Runnable, Comparable<c>, b94, h9g {

        @k1b
        private volatile Object _heap;

        @cb8
        public long a;
        public int b = -1;

        public c(long j) {
            this.a = j;
        }

        @Override // defpackage.b94
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == by4.a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.remove(this);
                    }
                    this._heap = by4.a;
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.h9g
        @k1b
        public g9g<?> getHeap() {
            Object obj = this._heap;
            if (obj instanceof g9g) {
                return (g9g) obj;
            }
            return null;
        }

        @Override // defpackage.h9g
        public int getIndex() {
            return this.b;
        }

        public final int scheduleTask(long j, @dza d dVar, @dza yx4 yx4Var) {
            synchronized (this) {
                if (this._heap == by4.a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVarFirstImpl = dVar.firstImpl();
                        if (yx4Var.isCompleted()) {
                            return 1;
                        }
                        if (cVarFirstImpl == null) {
                            dVar.c = j;
                        } else {
                            long j2 = cVarFirstImpl.a;
                            if (j2 - j < 0) {
                                j = j2;
                            }
                            if (j - dVar.c > 0) {
                                dVar.c = j;
                            }
                        }
                        long j3 = this.a;
                        long j4 = dVar.c;
                        if (j3 - j4 < 0) {
                            this.a = j4;
                        }
                        dVar.addImpl(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // defpackage.h9g
        public void setHeap(@k1b g9g<?> g9gVar) {
            if (this._heap == by4.a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = g9gVar;
        }

        @Override // defpackage.h9g
        public void setIndex(int i) {
            this.b = i;
        }

        public final boolean timeToExecute(long j) {
            return j - this.a >= 0;
        }

        @dza
        public String toString() {
            return "Delayed[nanos=" + this.a + g2.l;
        }

        @Override // java.lang.Comparable
        public int compareTo(@dza c cVar) {
            long j = this.a - cVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }
    }

    public static final class d extends g9g<c> {

        @cb8
        public long c;

        public d(long j) {
            this.c = j;
        }
    }

    private final void closeQueue() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (j4.a(f, this, null, by4.h)) {
                    return;
                }
            } else if (obj instanceof g49) {
                ((g49) obj).close();
                return;
            } else {
                if (obj == by4.h) {
                    return;
                }
                g49 g49Var = new g49(8, true);
                t08.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                g49Var.addLast((Runnable) obj);
                if (j4.a(f, this, obj, g49Var)) {
                    return;
                }
            }
        }
    }

    private final Runnable dequeue() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof g49) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                g49 g49Var = (g49) obj;
                Object objRemoveFirstOrNull = g49Var.removeFirstOrNull();
                if (objRemoveFirstOrNull != g49.t) {
                    return (Runnable) objRemoveFirstOrNull;
                }
                j4.a(f, this, obj, g49Var.next());
            } else {
                if (obj == by4.h) {
                    return null;
                }
                if (j4.a(f, this, obj, null)) {
                    t08.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void enqueueDelayedTasks() {
        c cVarRemoveAtImpl;
        d dVar = (d) m.get(this);
        if (dVar == null || dVar.isEmpty()) {
            return;
        }
        l5 l5Var = m5.a;
        long jNanoTime = l5Var != null ? l5Var.nanoTime() : System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarFirstImpl = dVar.firstImpl();
                    cVarRemoveAtImpl = null;
                    if (cVarFirstImpl != null) {
                        c cVar = cVarFirstImpl;
                        cVarRemoveAtImpl = cVar.timeToExecute(jNanoTime) ? enqueueImpl(cVar) : false ? dVar.removeAtImpl(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (cVarRemoveAtImpl != null);
    }

    private final boolean enqueueImpl(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (j4.a(f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof g49) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                g49 g49Var = (g49) obj;
                int iAddLast = g49Var.addLast(runnable);
                if (iAddLast == 0) {
                    return true;
                }
                if (iAddLast == 1) {
                    j4.a(f, this, obj, g49Var.next());
                } else if (iAddLast == 2) {
                    return false;
                }
            } else {
                if (obj == by4.h) {
                    return false;
                }
                g49 g49Var2 = new g49(8, true);
                t08.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                g49Var2.addLast((Runnable) obj);
                g49Var2.addLast(runnable);
                if (j4.a(f, this, obj, g49Var2)) {
                    return true;
                }
            }
        }
    }

    private final /* synthetic */ Object get_delayed$volatile() {
        return this._delayed$volatile;
    }

    private final /* synthetic */ int get_isCompleted$volatile() {
        return this._isCompleted$volatile;
    }

    private final /* synthetic */ Object get_queue$volatile() {
        return this._queue$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCompleted() {
        return C.get(this) != 0;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final void rescheduleAllDelayed() {
        c cVarRemoveFirstOrNull;
        l5 l5Var = m5.a;
        long jNanoTime = l5Var != null ? l5Var.nanoTime() : System.nanoTime();
        while (true) {
            d dVar = (d) m.get(this);
            if (dVar == null || (cVarRemoveFirstOrNull = dVar.removeFirstOrNull()) == null) {
                return;
            } else {
                d(jNanoTime, cVarRemoveFirstOrNull);
            }
        }
    }

    private final int scheduleImpl(long j, c cVar) {
        if (isCompleted()) {
            return 1;
        }
        d dVar = (d) m.get(this);
        if (dVar == null) {
            j4.a(m, this, null, new d(j));
            Object obj = m.get(this);
            t08.checkNotNull(obj);
            dVar = (d) obj;
        }
        return cVar.scheduleTask(j, dVar, this);
    }

    private final void setCompleted(boolean z) {
        C.set(this, z ? 1 : 0);
    }

    private final /* synthetic */ void set_delayed$volatile(Object obj) {
        this._delayed$volatile = obj;
    }

    private final /* synthetic */ void set_isCompleted$volatile(int i) {
        this._isCompleted$volatile = i;
    }

    private final /* synthetic */ void set_queue$volatile(Object obj) {
        this._queue$volatile = obj;
    }

    private final boolean shouldUnpark(c cVar) {
        d dVar = (d) m.get(this);
        return (dVar != null ? dVar.peek() : null) == cVar;
    }

    @Override // defpackage.xx4
    public long a() {
        c cVarPeek;
        if (super.a() == 0) {
            return 0L;
        }
        Object obj = f.get(this);
        if (obj != null) {
            if (!(obj instanceof g49)) {
                return obj == by4.h ? Long.MAX_VALUE : 0L;
            }
            if (!((g49) obj).isEmpty()) {
                return 0L;
            }
        }
        d dVar = (d) m.get(this);
        if (dVar == null || (cVarPeek = dVar.peek()) == null) {
            return Long.MAX_VALUE;
        }
        long j = cVarPeek.a;
        l5 l5Var = m5.a;
        return y6d.coerceAtLeast(j - (l5Var != null ? l5Var.nanoTime() : System.nanoTime()), 0L);
    }

    @Override // defpackage.xx4
    public boolean b() {
        if (!isUnconfinedQueueEmpty()) {
            return false;
        }
        d dVar = (d) m.get(this);
        if (dVar != null && !dVar.isEmpty()) {
            return false;
        }
        Object obj = f.get(this);
        if (obj != null) {
            if (obj instanceof g49) {
                return ((g49) obj).isEmpty();
            }
            if (obj != by4.h) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.pw3
    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    public Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        return pw3.a.delay(this, j, uy2Var);
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public final void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        enqueue(runnable);
    }

    public void enqueue(@dza Runnable runnable) {
        enqueueDelayedTasks();
        if (enqueueImpl(runnable)) {
            e();
        } else {
            kp3.F.enqueue(runnable);
        }
    }

    public final void f() {
        f.set(this, null);
        m.set(this, null);
    }

    @dza
    public final b94 g(long j, @dza Runnable runnable) {
        long jDelayToNanos = by4.delayToNanos(j);
        if (jDelayToNanos >= 4611686018427387903L) {
            return dya.a;
        }
        l5 l5Var = m5.a;
        long jNanoTime = l5Var != null ? l5Var.nanoTime() : System.nanoTime();
        b bVar = new b(jDelayToNanos + jNanoTime, runnable);
        schedule(jNanoTime, bVar);
        return bVar;
    }

    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        return pw3.a.invokeOnTimeout(this, j, runnable, y03Var);
    }

    @Override // defpackage.xx4
    public long processNextEvent() {
        if (processUnconfinedEvent()) {
            return 0L;
        }
        enqueueDelayedTasks();
        Runnable runnableDequeue = dequeue();
        if (runnableDequeue == null) {
            return a();
        }
        runnableDequeue.run();
        return 0L;
    }

    public final void schedule(long j, @dza c cVar) {
        int iScheduleImpl = scheduleImpl(j, cVar);
        if (iScheduleImpl == 0) {
            if (shouldUnpark(cVar)) {
                e();
            }
        } else if (iScheduleImpl == 1) {
            d(j, cVar);
        } else if (iScheduleImpl != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // defpackage.pw3
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo4860scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var) {
        long jDelayToNanos = by4.delayToNanos(j);
        if (jDelayToNanos < 4611686018427387903L) {
            l5 l5Var = m5.a;
            long jNanoTime = l5Var != null ? l5Var.nanoTime() : System.nanoTime();
            a aVar = new a(jDelayToNanos + jNanoTime, ko1Var);
            schedule(jNanoTime, aVar);
            oo1.disposeOnCancellation(ko1Var, aVar);
        }
    }

    @Override // defpackage.xx4
    public void shutdown() {
        r8g.a.resetEventLoop$kotlinx_coroutines_core();
        setCompleted(true);
        closeQueue();
        while (processNextEvent() <= 0) {
        }
        rescheduleAllDelayed();
    }
}
