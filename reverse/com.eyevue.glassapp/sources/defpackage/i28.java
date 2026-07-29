package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class i28 extends e6e {
    public static final gxd C;
    public static final long H = 60;
    public static final c N;
    public static final String Q = "rx3.io-priority";
    public static final String X = "rx3.io-scheduled-release";
    public static boolean Y = false;
    public static final a Z;
    public static final String e = "RxCachedThreadScheduler";
    public static final gxd f;
    public static final String m = "RxCachedWorkerPoolEvictor";
    public final ThreadFactory c;
    public final AtomicReference<a> d;
    public static final TimeUnit M = TimeUnit.SECONDS;
    public static final String F = "rx3.io-keep-alive-time";
    public static final long L = Long.getLong(F, 60).longValue();

    public static final class a implements Runnable {
        public final long a;
        public final ConcurrentLinkedQueue<c> b;
        public final wm2 c;
        public final ScheduledExecutorService d;
        public final Future<?> e;
        public final ThreadFactory f;

        public a(long keepAliveTime, TimeUnit unit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = unit != null ? unit.toNanos(keepAliveTime) : 0L;
            this.a = nanos;
            this.b = new ConcurrentLinkedQueue<>();
            this.c = new wm2();
            this.f = threadFactory;
            if (unit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, i28.C);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.d = scheduledExecutorServiceNewScheduledThreadPool;
            this.e = scheduledFutureScheduleWithFixedDelay;
        }

        public static void a(ConcurrentLinkedQueue<c> expiringWorkerQueue, wm2 allWorkers) {
            if (expiringWorkerQueue.isEmpty()) {
                return;
            }
            long jC = c();
            for (c cVar : expiringWorkerQueue) {
                if (cVar.getExpirationTime() > jC) {
                    return;
                }
                if (expiringWorkerQueue.remove(cVar)) {
                    allWorkers.remove(cVar);
                }
            }
        }

        public static long c() {
            return System.nanoTime();
        }

        public c b() {
            if (this.c.isDisposed()) {
                return i28.N;
            }
            while (!this.b.isEmpty()) {
                c cVarPoll = this.b.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f);
            this.c.add(cVar);
            return cVar;
        }

        public void d(c threadWorker) {
            threadWorker.setExpirationTime(c() + this.a);
            this.b.offer(threadWorker);
        }

        public void e() {
            this.c.dispose();
            Future<?> future = this.e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a(this.b, this.c);
        }
    }

    public static final class b extends e6e.c implements Runnable {
        public final a b;
        public final c c;
        public final AtomicBoolean d = new AtomicBoolean();
        public final wm2 a = new wm2();

        public b(a pool) {
            this.b = pool;
            this.c = pool.b();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                if (i28.Y) {
                    this.c.scheduleActual(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.b.d(this.c);
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.d(this.c);
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable action, long delayTime, @iya TimeUnit unit) {
            return this.a.isDisposed() ? ur4.INSTANCE : this.c.scheduleActual(action, delayTime, unit, this.a);
        }
    }

    public static final class c extends dwa {
        public long c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.c = 0L;
        }

        public long getExpirationTime() {
            return this.c;
        }

        public void setExpirationTime(long expirationTime) {
            this.c = expirationTime;
        }
    }

    static {
        c cVar = new c(new gxd("RxCachedThreadSchedulerShutdown"));
        N = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger(Q, 5).intValue()));
        gxd gxdVar = new gxd("RxCachedThreadScheduler", iMax);
        f = gxdVar;
        C = new gxd("RxCachedWorkerPoolEvictor", iMax);
        Y = Boolean.getBoolean(X);
        a aVar = new a(0L, null, gxdVar);
        Z = aVar;
        aVar.e();
    }

    public i28() {
        this(f);
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new b(this.d.get());
    }

    @Override // defpackage.e6e
    public void shutdown() {
        AtomicReference<a> atomicReference = this.d;
        a aVar = Z;
        a andSet = atomicReference.getAndSet(aVar);
        if (andSet != aVar) {
            andSet.e();
        }
    }

    public int size() {
        return this.d.get().c.size();
    }

    @Override // defpackage.e6e
    public void start() {
        a aVar = new a(L, M, this.c);
        if (fra.a(this.d, Z, aVar)) {
            return;
        }
        aVar.e();
    }

    public i28(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference<>(Z);
        start();
    }
}
