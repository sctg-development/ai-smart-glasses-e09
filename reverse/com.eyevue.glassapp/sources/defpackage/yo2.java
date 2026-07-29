package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yo2 extends e6e implements j6e {
    public static final String C = "rx3.computation-threads";
    public static final int F = c(Runtime.getRuntime().availableProcessors(), Integer.getInteger(C, 0).intValue());
    public static final c H;
    public static final String L = "rx3.computation-priority";
    public static final b e;
    public static final String f = "RxComputationThreadPool";
    public static final gxd m;
    public final ThreadFactory c;
    public final AtomicReference<b> d;

    public static final class b implements j6e {
        public final int a;
        public final c[] b;
        public long c;

        public b(int maxThreads, ThreadFactory threadFactory) {
            this.a = maxThreads;
            this.b = new c[maxThreads];
            for (int i = 0; i < maxThreads; i++) {
                this.b[i] = new c(threadFactory);
            }
        }

        @Override // defpackage.j6e
        public void createWorkers(int number, j6e.a callback) {
            int i = this.a;
            if (i == 0) {
                for (int i2 = 0; i2 < number; i2++) {
                    callback.onWorker(i2, yo2.H);
                }
                return;
            }
            int i3 = ((int) this.c) % i;
            for (int i4 = 0; i4 < number; i4++) {
                callback.onWorker(i4, new a(this.b[i3]));
                i3++;
                if (i3 == i) {
                    i3 = 0;
                }
            }
            this.c = i3;
        }

        public c getEventLoop() {
            int i = this.a;
            if (i == 0) {
                return yo2.H;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void shutdown() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    public static final class c extends dwa {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new gxd("RxComputationShutdown"));
        H = cVar;
        cVar.dispose();
        gxd gxdVar = new gxd("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger(L, 5).intValue())), true);
        m = gxdVar;
        b bVar = new b(0, gxdVar);
        e = bVar;
        bVar.shutdown();
    }

    public yo2() {
        this(m);
    }

    public static int c(int cpuCount, int paramThreads) {
        return (paramThreads <= 0 || paramThreads > cpuCount) ? cpuCount : paramThreads;
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new a(this.d.get().getEventLoop());
    }

    @Override // defpackage.j6e
    public void createWorkers(int number, j6e.a callback) {
        e3b.verifyPositive(number, "number > 0 required");
        this.d.get().createWorkers(number, callback);
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run, long delay, TimeUnit unit) {
        return this.d.get().getEventLoop().scheduleDirect(run, delay, unit);
    }

    @Override // defpackage.e6e
    @iya
    public o84 schedulePeriodicallyDirect(@iya Runnable run, long initialDelay, long period, TimeUnit unit) {
        return this.d.get().getEventLoop().schedulePeriodicallyDirect(run, initialDelay, period, unit);
    }

    @Override // defpackage.e6e
    public void shutdown() {
        AtomicReference<b> atomicReference = this.d;
        b bVar = e;
        b andSet = atomicReference.getAndSet(bVar);
        if (andSet != bVar) {
            andSet.shutdown();
        }
    }

    @Override // defpackage.e6e
    public void start() {
        b bVar = new b(F, this.c);
        if (fra.a(this.d, e, bVar)) {
            return;
        }
        bVar.shutdown();
    }

    public yo2(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference<>(e);
        start();
    }

    public static final class a extends e6e.c {
        public final uv8 a;
        public final wm2 b;
        public final uv8 c;
        public final c d;
        public volatile boolean e;

        public a(c poolWorker) {
            this.d = poolWorker;
            uv8 uv8Var = new uv8();
            this.a = uv8Var;
            wm2 wm2Var = new wm2();
            this.b = wm2Var;
            uv8 uv8Var2 = new uv8();
            this.c = uv8Var2;
            uv8Var2.add(uv8Var);
            uv8Var2.add(wm2Var);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable action) {
            return this.e ? ur4.INSTANCE : this.d.scheduleActual(action, 0L, TimeUnit.MILLISECONDS, this.a);
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable action, long delayTime, @iya TimeUnit unit) {
            if (this.e) {
                return ur4.INSTANCE;
            }
            return this.d.scheduleActual(action, delayTime, unit, this.b);
        }
    }
}
