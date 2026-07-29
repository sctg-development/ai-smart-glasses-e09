package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n1#1,1044:1\n286#1:1047\n284#1:1048\n284#1:1049\n286#1:1050\n281#1:1053\n282#1,5:1054\n292#1:1060\n284#1:1061\n285#1:1062\n284#1:1065\n285#1:1066\n281#1:1067\n289#1:1068\n284#1:1069\n284#1:1072\n285#1:1073\n286#1:1074\n77#2:1045\n77#2:1059\n77#2:1070\n1#3:1046\n27#4:1051\n27#4:1063\n16#5:1052\n16#5:1064\n622#6:1071\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n*L\n282#1:1047\n289#1:1048\n290#1:1049\n299#1:1050\n348#1:1053\n377#1:1054,5\n400#1:1060\n447#1:1061\n448#1:1062\n484#1:1065\n485#1:1066\n491#1:1067\n500#1:1068\n500#1:1069\n581#1:1072\n582#1:1073\n583#1:1074\n120#1:1045\n397#1:1059\n517#1:1070\n348#1:1051\n480#1:1063\n348#1:1052\n480#1:1064\n524#1:1071\n*E\n"})
public final class p13 implements Executor, Closeable {

    @dza
    public static final a C = new a(null);
    public static final /* synthetic */ AtomicLongFieldUpdater F = AtomicLongFieldUpdater.newUpdater(p13.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater H = AtomicLongFieldUpdater.newUpdater(p13.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater L = AtomicIntegerFieldUpdater.newUpdater(p13.class, "_isTerminated$volatile");

    @dza
    @cb8
    public static final usf M = new usf("NOT_IN_STACK");
    public static final int N = -1;
    public static final int Q = 0;
    public static final int X = 1;
    public static final int Y = 21;
    public static final long Z = 2097151;
    public static final long g1 = 4398044413952L;
    public static final int h1 = 42;
    public static final long i1 = 9223367638808264704L;
    public static final int j1 = 1;
    public static final int k1 = 2097150;
    public static final long l1 = 2097151;
    public static final long m1 = -2097152;
    public static final long n1 = 2097152;
    private volatile /* synthetic */ int _isTerminated$volatile;

    @cb8
    public final int a;

    @cb8
    public final int b;

    @cb8
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;

    @dza
    @cb8
    public final String d;

    @dza
    @cb8
    public final dv6 e;

    @dza
    @cb8
    public final dv6 f;

    @dza
    @cb8
    public final end<c> m;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;

        public static final /* synthetic */ qv4 m = sv4.enumEntries(values());

        @dza
        public static qv4<d> getEntries() {
            return m;
        }
    }

    public p13(int i, int i2, long j, @dza String str) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            throw new IllegalArgumentException(("Core pool size " + i + " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.e = new dv6();
        this.f = new dv6();
        this.m = new end<>((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ boolean a(p13 p13Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = H.get(p13Var);
        }
        return p13Var.tryCreateWorker(j);
    }

    private final boolean addToGlobalQueue(nyf nyfVar) {
        return nyfVar.b ? this.f.addLast(nyfVar) : this.e.addLast(nyfVar);
    }

    private final int blockingTasks(long j) {
        return (int) ((j & g1) >> 21);
    }

    private final int createNewWorker() {
        synchronized (this.m) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j = H.get(this);
                int i = (int) (j & 2097151);
                int iCoerceAtLeast = y6d.coerceAtLeast(i - ((int) ((j & g1) >> 21)), 0);
                if (iCoerceAtLeast >= this.a) {
                    return 0;
                }
                if (i >= this.b) {
                    return 0;
                }
                int i2 = ((int) (getControlState$volatile$FU().get(this) & 2097151)) + 1;
                if (i2 <= 0 || this.m.get(i2) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i2);
                this.m.setSynchronized(i2, cVar);
                if (i2 != ((int) (2097151 & H.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i3 = iCoerceAtLeast + 1;
                cVar.start();
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final int createdWorkers(long j) {
        return (int) (j & 2097151);
    }

    private final c currentWorker() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !t08.areEqual(p13.this, this)) {
            return null;
        }
        return cVar;
    }

    private final void decrementBlockingTasks() {
        getControlState$volatile$FU().addAndGet(this, m1);
    }

    private final int decrementCreatedWorkers() {
        return (int) (getControlState$volatile$FU().getAndDecrement(this) & 2097151);
    }

    public static /* synthetic */ void dispatch$default(p13 p13Var, Runnable runnable, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        p13Var.dispatch(runnable, z, z2);
    }

    private final int getAvailableCpuPermits() {
        return (int) ((H.get(this) & i1) >> 42);
    }

    private final /* synthetic */ long getControlState$volatile() {
        return this.controlState$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater getControlState$volatile$FU() {
        return H;
    }

    private final int getCreatedWorkers() {
        return (int) (getControlState$volatile$FU().get(this) & 2097151);
    }

    private final /* synthetic */ long getParkedWorkersStack$volatile() {
        return this.parkedWorkersStack$volatile;
    }

    private final /* synthetic */ int get_isTerminated$volatile() {
        return this._isTerminated$volatile;
    }

    private final long incrementBlockingTasks() {
        return H.addAndGet(this, 2097152L);
    }

    private final int incrementCreatedWorkers() {
        return (int) (H.incrementAndGet(this) & 2097151);
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, gm6<? super Long, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    private final int parkedWorkersStackNextIndex(c cVar) {
        Object nextParkedWorker = cVar.getNextParkedWorker();
        while (nextParkedWorker != M) {
            if (nextParkedWorker == null) {
                return 0;
            }
            c cVar2 = (c) nextParkedWorker;
            int indexInArray = cVar2.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = cVar2.getNextParkedWorker();
        }
        return -1;
    }

    private final c parkedWorkersStackPop() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = F;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            c cVar = this.m.get((int) (2097151 & j));
            if (cVar == null) {
                return null;
            }
            long j2 = (2097152 + j) & m1;
            int iParkedWorkersStackNextIndex = parkedWorkersStackNextIndex(cVar);
            if (iParkedWorkersStackNextIndex >= 0 && F.compareAndSet(this, j, ((long) iParkedWorkersStackNextIndex) | j2)) {
                cVar.setNextParkedWorker(M);
                return cVar;
            }
        }
    }

    private final long releaseCpuPermit() {
        return getControlState$volatile$FU().addAndGet(this, 4398046511104L);
    }

    private final /* synthetic */ void setControlState$volatile(long j) {
        this.controlState$volatile = j;
    }

    private final /* synthetic */ void setParkedWorkersStack$volatile(long j) {
        this.parkedWorkersStack$volatile = j;
    }

    private final /* synthetic */ void set_isTerminated$volatile(int i) {
        this._isTerminated$volatile = i;
    }

    private final void signalBlockingWork(long j, boolean z) {
        if (z || tryUnpark() || tryCreateWorker(j)) {
            return;
        }
        tryUnpark();
    }

    private final nyf submitToLocalQueue(c cVar, nyf nyfVar, boolean z) {
        d dVar;
        if (cVar == null || (dVar = cVar.c) == d.TERMINATED) {
            return nyfVar;
        }
        if (!nyfVar.b && dVar == d.BLOCKING) {
            return nyfVar;
        }
        cVar.m = true;
        return cVar.a.add(nyfVar, z);
    }

    private final boolean tryAcquireCpuPermit() {
        long j;
        AtomicLongFieldUpdater controlState$volatile$FU = getControlState$volatile$FU();
        do {
            j = controlState$volatile$FU.get(this);
            if (((int) ((i1 & j) >> 42)) == 0) {
                return false;
            }
        } while (!getControlState$volatile$FU().compareAndSet(this, j, j - 4398046511104L));
        return true;
    }

    private final boolean tryCreateWorker(long j) {
        if (y6d.coerceAtLeast(((int) (2097151 & j)) - ((int) ((j & g1) >> 21)), 0) < this.a) {
            int iCreateNewWorker = createNewWorker();
            if (iCreateNewWorker == 1 && this.a > 1) {
                createNewWorker();
            }
            if (iCreateNewWorker > 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean tryUnpark() {
        c cVarParkedWorkersStackPop;
        do {
            cVarParkedWorkersStackPop = parkedWorkersStackPop();
            if (cVarParkedWorkersStackPop == null) {
                return false;
            }
        } while (!c.F.compareAndSet(cVarParkedWorkersStackPop, -1, 0));
        LockSupport.unpark(cVarParkedWorkersStackPop);
        return true;
    }

    public final int availableCpuPermits(long j) {
        return (int) ((j & i1) >> 42);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        shutdown(10000L);
    }

    @dza
    public final nyf createTask(@dza Runnable runnable, boolean z) {
        long jNanoTime = wyf.f.nanoTime();
        if (!(runnable instanceof nyf)) {
            return wyf.asTask(runnable, jNanoTime, z);
        }
        nyf nyfVar = (nyf) runnable;
        nyfVar.a = jNanoTime;
        nyfVar.b = z;
        return nyfVar;
    }

    public final void dispatch(@dza Runnable runnable, boolean z, boolean z2) {
        l5 l5Var = m5.a;
        if (l5Var != null) {
            l5Var.trackTask();
        }
        nyf nyfVarCreateTask = createTask(runnable, z);
        boolean z3 = nyfVarCreateTask.b;
        long jAddAndGet = z3 ? H.addAndGet(this, 2097152L) : 0L;
        c cVarCurrentWorker = currentWorker();
        nyf nyfVarSubmitToLocalQueue = submitToLocalQueue(cVarCurrentWorker, nyfVarCreateTask, z2);
        if (nyfVarSubmitToLocalQueue != null && !addToGlobalQueue(nyfVarSubmitToLocalQueue)) {
            throw new RejectedExecutionException(this.d + " was terminated");
        }
        boolean z4 = z2 && cVarCurrentWorker != null;
        if (z3) {
            signalBlockingWork(jAddAndGet, z4);
        } else {
            if (z4) {
                return;
            }
            signalCpuWork();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@dza Runnable runnable) {
        dispatch$default(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return L.get(this) != 0;
    }

    public final boolean parkedWorkersStackPush(@dza c cVar) {
        long j;
        long j2;
        int indexInArray;
        if (cVar.getNextParkedWorker() != M) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = F;
        do {
            j = atomicLongFieldUpdater.get(this);
            j2 = (2097152 + j) & m1;
            indexInArray = cVar.getIndexInArray();
            cVar.setNextParkedWorker(this.m.get((int) (2097151 & j)));
        } while (!F.compareAndSet(this, j, j2 | ((long) indexInArray)));
        return true;
    }

    public final void parkedWorkersStackTopUpdate(@dza c cVar, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = F;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int iParkedWorkersStackNextIndex = (int) (2097151 & j);
            long j2 = (2097152 + j) & m1;
            if (iParkedWorkersStackNextIndex == i) {
                iParkedWorkersStackNextIndex = i2 == 0 ? parkedWorkersStackNextIndex(cVar) : i2;
            }
            if (iParkedWorkersStackNextIndex >= 0 && F.compareAndSet(this, j, j2 | ((long) iParkedWorkersStackNextIndex))) {
                return;
            }
        }
    }

    public final void runSafely(@dza nyf nyfVar) {
        l5 l5Var;
        try {
            nyfVar.run();
            l5Var = m5.a;
            if (l5Var == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                l5Var = m5.a;
                if (l5Var == null) {
                    return;
                }
            } catch (Throwable th2) {
                l5 l5Var2 = m5.a;
                if (l5Var2 != null) {
                    l5Var2.unTrackTask();
                }
                throw th2;
            }
        }
        l5Var.unTrackTask();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final void shutdown(long j) throws InterruptedException {
        int i;
        nyf nyfVarRemoveFirstOrNull;
        if (L.compareAndSet(this, 0, 1)) {
            c cVarCurrentWorker = currentWorker();
            synchronized (this.m) {
                i = (int) (getControlState$volatile$FU().get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    c cVar = this.m.get(i2);
                    t08.checkNotNull(cVar);
                    c cVar2 = cVar;
                    if (cVar2 != cVarCurrentWorker) {
                        while (cVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar2);
                            cVar2.join(j);
                        }
                        cVar2.a.offloadAllWorkTo(this.f);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f.close();
            this.e.close();
            while (true) {
                if (cVarCurrentWorker == null) {
                    nyfVarRemoveFirstOrNull = this.e.removeFirstOrNull();
                    if (nyfVarRemoveFirstOrNull == null && (nyfVarRemoveFirstOrNull = this.f.removeFirstOrNull()) == null) {
                        break;
                    }
                } else {
                    nyfVarRemoveFirstOrNull = cVarCurrentWorker.findTask(true);
                    if (nyfVarRemoveFirstOrNull == null) {
                        nyfVarRemoveFirstOrNull = this.e.removeFirstOrNull();
                        if (nyfVarRemoveFirstOrNull == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                runSafely(nyfVarRemoveFirstOrNull);
            }
            if (cVarCurrentWorker != null) {
                cVarCurrentWorker.tryReleaseCpu(d.TERMINATED);
            }
            F.set(this, 0L);
            H.set(this, 0L);
        }
    }

    public final void signalCpuWork() {
        if (tryUnpark() || a(this, 0L, 1, null)) {
            return;
        }
        tryUnpark();
    }

    @dza
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iCurrentLength = this.m.currentLength();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iCurrentLength; i6++) {
            c cVar = this.m.get(i6);
            if (cVar != null) {
                int size$kotlinx_coroutines_core = cVar.a.getSize$kotlinx_coroutines_core();
                int i7 = b.a[cVar.c.ordinal()];
                if (i7 == 1) {
                    i3++;
                } else if (i7 == 2) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(size$kotlinx_coroutines_core);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i7 == 3) {
                    i++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(size$kotlinx_coroutines_core);
                    sb2.append(t2c.k);
                    arrayList.add(sb2.toString());
                } else if (i7 == 4) {
                    i4++;
                    if (size$kotlinx_coroutines_core > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(size$kotlinx_coroutines_core);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i7 != 5) {
                        throw new ixa();
                    }
                    i5++;
                }
            }
        }
        long j = H.get(this);
        return this.d + '@' + aj3.getHexAddress(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.getSize() + ", global blocking queue size = " + this.f.getSize() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((g1 & j) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((i1 & j) >> 42))) + "}]";
    }

    @p9f({"SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n+ 2 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 5 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 6 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,1044:1\n298#2,2:1045\n286#2:1047\n300#2,4:1048\n305#2:1052\n295#2,2:1053\n295#2,2:1058\n281#2:1062\n290#2:1063\n284#2:1064\n281#2:1065\n1#3:1055\n77#4:1056\n77#4:1057\n27#5:1060\n16#6:1061\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n687#1:1045,2\n687#1:1047\n687#1:1048,4\n702#1:1052\n776#1:1053,2\n824#1:1058,2\n875#1:1062\n901#1:1063\n901#1:1064\n974#1:1065\n815#1:1056\n818#1:1057\n871#1:1060\n871#1:1061\n*E\n"})
    public final class c extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater F = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        @dza
        @cb8
        public final mxh a;

        @dza
        public final gdd.h<nyf> b;

        @dza
        @cb8
        public d c;
        public long d;
        public long e;
        public int f;
        private volatile int indexInArray;

        @cb8
        public boolean m;

        @k1b
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(p13.this.getClass().getClassLoader());
            this.a = new mxh();
            this.b = new gdd.h<>();
            this.c = d.DORMANT;
            this.nextParkedWorker = p13.M;
            int iNanoTime = (int) System.nanoTime();
            this.f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void executeTask(nyf nyfVar) {
            this.d = 0L;
            if (this.c == d.PARKING) {
                this.c = d.BLOCKING;
            }
            if (!nyfVar.b) {
                p13.this.runSafely(nyfVar);
                return;
            }
            if (tryReleaseCpu(d.BLOCKING)) {
                p13.this.signalCpuWork();
            }
            p13.this.runSafely(nyfVar);
            p13.getControlState$volatile$FU().addAndGet(p13.this, p13.m1);
            if (this.c != d.TERMINATED) {
                this.c = d.DORMANT;
            }
        }

        private final nyf findAnyTask(boolean z) {
            nyf nyfVarPollGlobalQueues;
            nyf nyfVarPollGlobalQueues2;
            if (z) {
                boolean z2 = nextInt(p13.this.a * 2) == 0;
                if (z2 && (nyfVarPollGlobalQueues2 = pollGlobalQueues()) != null) {
                    return nyfVarPollGlobalQueues2;
                }
                nyf nyfVarPoll = this.a.poll();
                if (nyfVarPoll != null) {
                    return nyfVarPoll;
                }
                if (!z2 && (nyfVarPollGlobalQueues = pollGlobalQueues()) != null) {
                    return nyfVarPollGlobalQueues;
                }
            } else {
                nyf nyfVarPollGlobalQueues3 = pollGlobalQueues();
                if (nyfVarPollGlobalQueues3 != null) {
                    return nyfVarPollGlobalQueues3;
                }
            }
            return trySteal(3);
        }

        private final nyf findBlockingTask() {
            nyf nyfVarPollBlocking = this.a.pollBlocking();
            if (nyfVarPollBlocking != null) {
                return nyfVarPollBlocking;
            }
            nyf nyfVarRemoveFirstOrNull = p13.this.f.removeFirstOrNull();
            return nyfVarRemoveFirstOrNull == null ? trySteal(1) : nyfVarRemoveFirstOrNull;
        }

        private final nyf findCpuTask() {
            nyf nyfVarPollCpu = this.a.pollCpu();
            if (nyfVarPollCpu != null) {
                return nyfVarPollCpu;
            }
            nyf nyfVarRemoveFirstOrNull = p13.this.f.removeFirstOrNull();
            return nyfVarRemoveFirstOrNull == null ? trySteal(2) : nyfVarRemoveFirstOrNull;
        }

        private final /* synthetic */ int getWorkerCtl$volatile() {
            return this.workerCtl$volatile;
        }

        private final boolean inStack() {
            return this.nextParkedWorker != p13.M;
        }

        private final void park() {
            if (this.d == 0) {
                this.d = System.nanoTime() + p13.this.c;
            }
            LockSupport.parkNanos(p13.this.c);
            if (System.nanoTime() - this.d >= 0) {
                this.d = 0L;
                tryTerminateWorker();
            }
        }

        private final nyf pollGlobalQueues() {
            if (nextInt(2) == 0) {
                nyf nyfVarRemoveFirstOrNull = p13.this.e.removeFirstOrNull();
                return nyfVarRemoveFirstOrNull != null ? nyfVarRemoveFirstOrNull : p13.this.f.removeFirstOrNull();
            }
            nyf nyfVarRemoveFirstOrNull2 = p13.this.f.removeFirstOrNull();
            return nyfVarRemoveFirstOrNull2 != null ? nyfVarRemoveFirstOrNull2 : p13.this.e.removeFirstOrNull();
        }

        private final void runWorker() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (p13.this.isTerminated() || this.c == d.TERMINATED) {
                        break loop0;
                    }
                    nyf nyfVarFindTask = findTask(this.m);
                    if (nyfVarFindTask != null) {
                        this.e = 0L;
                        executeTask(nyfVarFindTask);
                        break;
                    }
                    this.m = false;
                    if (this.e == 0) {
                        tryPark();
                    } else {
                        if (z) {
                            tryReleaseCpu(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.e);
                            this.e = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
            tryReleaseCpu(d.TERMINATED);
        }

        private final /* synthetic */ void setWorkerCtl$volatile(int i) {
            this.workerCtl$volatile = i;
        }

        private final boolean tryAcquireCpuPermit() {
            long j;
            if (this.c == d.CPU_ACQUIRED) {
                return true;
            }
            p13 p13Var = p13.this;
            AtomicLongFieldUpdater controlState$volatile$FU = p13.getControlState$volatile$FU();
            do {
                j = controlState$volatile$FU.get(p13Var);
                if (((int) ((p13.i1 & j) >> 42)) == 0) {
                    return false;
                }
            } while (!p13.getControlState$volatile$FU().compareAndSet(p13Var, j, j - 4398046511104L));
            this.c = d.CPU_ACQUIRED;
            return true;
        }

        private final void tryPark() {
            if (!inStack()) {
                p13.this.parkedWorkersStackPush(this);
                return;
            }
            F.set(this, -1);
            while (inStack() && F.get(this) == -1 && !p13.this.isTerminated() && this.c != d.TERMINATED) {
                tryReleaseCpu(d.PARKING);
                Thread.interrupted();
                park();
            }
        }

        private final nyf trySteal(int i) {
            int i2 = (int) (p13.getControlState$volatile$FU().get(p13.this) & 2097151);
            if (i2 < 2) {
                return null;
            }
            int iNextInt = nextInt(i2);
            p13 p13Var = p13.this;
            long jMin = Long.MAX_VALUE;
            for (int i3 = 0; i3 < i2; i3++) {
                iNextInt++;
                if (iNextInt > i2) {
                    iNextInt = 1;
                }
                c cVar = p13Var.m.get(iNextInt);
                if (cVar != null && cVar != this) {
                    long jTrySteal = cVar.a.trySteal(i, this.b);
                    if (jTrySteal == -1) {
                        gdd.h<nyf> hVar = this.b;
                        nyf nyfVar = hVar.a;
                        hVar.a = null;
                        return nyfVar;
                    }
                    if (jTrySteal > 0) {
                        jMin = Math.min(jMin, jTrySteal);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.e = jMin;
            return null;
        }

        private final void tryTerminateWorker() {
            p13 p13Var = p13.this;
            synchronized (p13Var.m) {
                try {
                    if (p13Var.isTerminated()) {
                        return;
                    }
                    if (((int) (p13.getControlState$volatile$FU().get(p13Var) & 2097151)) <= p13Var.a) {
                        return;
                    }
                    if (F.compareAndSet(this, -1, 1)) {
                        int i = this.indexInArray;
                        setIndexInArray(0);
                        p13Var.parkedWorkersStackTopUpdate(this, i, 0);
                        int andDecrement = (int) (p13.getControlState$volatile$FU().getAndDecrement(p13Var) & 2097151);
                        if (andDecrement != i) {
                            c cVar = p13Var.m.get(andDecrement);
                            t08.checkNotNull(cVar);
                            c cVar2 = cVar;
                            p13Var.m.setSynchronized(i, cVar2);
                            cVar2.setIndexInArray(i);
                            p13Var.parkedWorkersStackTopUpdate(cVar2, andDecrement, i);
                        }
                        p13Var.m.setSynchronized(andDecrement, null);
                        u1h u1hVar = u1h.a;
                        this.c = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @k1b
        public final nyf findTask(boolean z) {
            return tryAcquireCpuPermit() ? findAnyTask(z) : findBlockingTask();
        }

        public final int getIndexInArray() {
            return this.indexInArray;
        }

        @k1b
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        @dza
        public final p13 getScheduler() {
            return p13.this;
        }

        public final boolean isIo() {
            return this.c == d.BLOCKING;
        }

        public final int nextInt(int i) {
            int i2 = this.f;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.f = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            runWorker();
        }

        public final long runSingleTask() {
            boolean z = this.c == d.CPU_ACQUIRED;
            nyf nyfVarFindCpuTask = z ? findCpuTask() : findBlockingTask();
            if (nyfVarFindCpuTask == null) {
                long j = this.e;
                if (j == 0) {
                    return -1L;
                }
                return j;
            }
            p13.this.runSafely(nyfVarFindCpuTask);
            if (!z) {
                p13.getControlState$volatile$FU().addAndGet(p13.this, p13.m1);
            }
            return 0L;
        }

        public final void setIndexInArray(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(p13.this.d);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void setNextParkedWorker(@k1b Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean tryReleaseCpu(@dza d dVar) {
            d dVar2 = this.c;
            boolean z = dVar2 == d.CPU_ACQUIRED;
            if (z) {
                p13.getControlState$volatile$FU().addAndGet(p13.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.c = dVar;
            }
            return z;
        }

        public c(p13 p13Var, int i) {
            this();
            setIndexInArray(i);
        }
    }

    public /* synthetic */ p13(int i, int i2, long j, String str, int i3, oo3 oo3Var) {
        this(i, i2, (i3 & 4) != 0 ? wyf.e : j, (i3 & 8) != 0 ? wyf.a : str);
    }
}
