package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nWorkQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueueKt\n*L\n1#1,251:1\n77#2:252\n77#2:253\n77#2:254\n77#2:257\n77#2:258\n1#3:255\n21#4:256\n*S KotlinDebug\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n*L\n91#1:252\n158#1:253\n181#1:254\n201#1:257\n245#1:258\n201#1:256\n*E\n"})
public final class mxh {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(mxh.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(mxh.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(mxh.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(mxh.class, "blockingTasksInBuffer$volatile");

    @dza
    public final AtomicReferenceArray<nyf> a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    public static /* synthetic */ nyf add$default(mxh mxhVar, nyf nyfVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mxhVar.add(nyfVar, z);
    }

    private final nyf addLast(nyf nyfVar) {
        if (getBufferSize() == 127) {
            return nyfVar;
        }
        if (nyfVar.b) {
            e.incrementAndGet(this);
        }
        int i = c.get(this) & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, nyfVar);
        c.incrementAndGet(this);
        return null;
    }

    private final void decrementIfBlocking(nyf nyfVar) {
        if (nyfVar == null || !nyfVar.b) {
            return;
        }
        e.decrementAndGet(this);
    }

    private final /* synthetic */ int getBlockingTasksInBuffer$volatile() {
        return this.blockingTasksInBuffer$volatile;
    }

    private final int getBufferSize() {
        return c.get(this) - d.get(this);
    }

    private final /* synthetic */ int getConsumerIndex$volatile() {
        return this.consumerIndex$volatile;
    }

    private final /* synthetic */ Object getLastScheduledTask$volatile() {
        return this.lastScheduledTask$volatile;
    }

    private final /* synthetic */ int getProducerIndex$volatile() {
        return this.producerIndex$volatile;
    }

    private final nyf pollBuffer() {
        nyf andSet;
        while (true) {
            int i = d.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (andSet = this.a.getAndSet(i2, null)) != null) {
                decrementIfBlocking(andSet);
                return andSet;
            }
        }
    }

    private final boolean pollTo(dv6 dv6Var) {
        nyf nyfVarPollBuffer = pollBuffer();
        if (nyfVarPollBuffer == null) {
            return false;
        }
        dv6Var.addLast(nyfVarPollBuffer);
        return true;
    }

    private final nyf pollWithExclusiveMode(boolean z) {
        nyf nyfVar;
        do {
            nyfVar = (nyf) b.get(this);
            if (nyfVar == null || nyfVar.b != z) {
                int i = d.get(this);
                int i2 = c.get(this);
                while (i != i2) {
                    if (z && e.get(this) == 0) {
                        return null;
                    }
                    i2--;
                    nyf nyfVarTryExtractFromTheMiddle = tryExtractFromTheMiddle(i2, z);
                    if (nyfVarTryExtractFromTheMiddle != null) {
                        return nyfVarTryExtractFromTheMiddle;
                    }
                }
                return null;
            }
        } while (!j4.a(b, this, nyfVar, null));
        return nyfVar;
    }

    private final /* synthetic */ void setBlockingTasksInBuffer$volatile(int i) {
        this.blockingTasksInBuffer$volatile = i;
    }

    private final /* synthetic */ void setConsumerIndex$volatile(int i) {
        this.consumerIndex$volatile = i;
    }

    private final /* synthetic */ void setLastScheduledTask$volatile(Object obj) {
        this.lastScheduledTask$volatile = obj;
    }

    private final /* synthetic */ void setProducerIndex$volatile(int i) {
        this.producerIndex$volatile = i;
    }

    private final nyf stealWithExclusiveMode(int i) {
        int i2 = d.get(this);
        int i3 = c.get(this);
        boolean z = i == 1;
        while (i2 != i3) {
            if (z && e.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            nyf nyfVarTryExtractFromTheMiddle = tryExtractFromTheMiddle(i2, z);
            if (nyfVarTryExtractFromTheMiddle != null) {
                return nyfVarTryExtractFromTheMiddle;
            }
            i2 = i4;
        }
        return null;
    }

    private final nyf tryExtractFromTheMiddle(int i, boolean z) {
        int i2 = i & 127;
        nyf nyfVar = this.a.get(i2);
        if (nyfVar == null || nyfVar.b != z || !omf.a(this.a, i2, nyfVar, null)) {
            return null;
        }
        if (z) {
            e.decrementAndGet(this);
        }
        return nyfVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, nyf] */
    private final long tryStealLastScheduled(int i, gdd.h<nyf> hVar) {
        ?? r0;
        do {
            r0 = (nyf) b.get(this);
            if (r0 == 0) {
                return -2L;
            }
            if (((r0.b ? 1 : 2) & i) == 0) {
                return -2L;
            }
            long jNanoTime = wyf.f.nanoTime() - r0.a;
            long j = wyf.b;
            if (jNanoTime < j) {
                return j - jNanoTime;
            }
        } while (!j4.a(b, this, r0, null));
        hVar.a = r0;
        return -1L;
    }

    @k1b
    public final nyf add(@dza nyf nyfVar, boolean z) {
        if (z) {
            return addLast(nyfVar);
        }
        nyf nyfVar2 = (nyf) b.getAndSet(this, nyfVar);
        if (nyfVar2 == null) {
            return null;
        }
        return addLast(nyfVar2);
    }

    public final int getSize$kotlinx_coroutines_core() {
        return b.get(this) != null ? getBufferSize() + 1 : getBufferSize();
    }

    public final void offloadAllWorkTo(@dza dv6 dv6Var) {
        nyf nyfVar = (nyf) b.getAndSet(this, null);
        if (nyfVar != null) {
            dv6Var.addLast(nyfVar);
        }
        while (pollTo(dv6Var)) {
        }
    }

    @k1b
    public final nyf poll() {
        nyf nyfVar = (nyf) b.getAndSet(this, null);
        return nyfVar == null ? pollBuffer() : nyfVar;
    }

    @k1b
    public final nyf pollBlocking() {
        return pollWithExclusiveMode(true);
    }

    @k1b
    public final nyf pollCpu() {
        return pollWithExclusiveMode(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long trySteal(int i, @dza gdd.h<nyf> hVar) {
        nyf nyfVarStealWithExclusiveMode;
        T t;
        nyf nyfVarPollBuffer;
        if (i == 3) {
            nyfVarPollBuffer = pollBuffer();
        } else {
            nyfVarStealWithExclusiveMode = stealWithExclusiveMode(i);
        }
        if (t == 0) {
            t = nyfVarStealWithExclusiveMode;
            t = nyfVarPollBuffer;
            return tryStealLastScheduled(i, hVar);
        }
        t = nyfVarStealWithExclusiveMode;
        t = nyfVarPollBuffer;
        hVar.a = t;
        return -1L;
    }
}
