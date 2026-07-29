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
public final class h28 extends d6e {
    public static final fxd C;
    public static final long H = 60;
    public static final c N;
    public static final String Q = "rx2.io-priority";
    public static final String X = "rx2.io-scheduled-release";
    public static boolean Y = false;
    public static final a Z;
    public static final String e = "RxCachedThreadScheduler";
    public static final fxd f;
    public static final String m = "RxCachedWorkerPoolEvictor";
    public final ThreadFactory c;
    public final AtomicReference<a> d;
    public static final TimeUnit M = TimeUnit.SECONDS;
    public static final String F = "rx2.io-keep-alive-time";
    public static final long L = Long.getLong(F, 60).longValue();

    public static final class a implements Runnable {
        public final long a;
        public final ConcurrentLinkedQueue<c> b;
        public final xm2 c;
        public final ScheduledExecutorService d;
        public final Future<?> e;
        public final ThreadFactory f;

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.a = nanos;
            this.b = new ConcurrentLinkedQueue<>();
            this.c = new xm2();
            this.f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, h28.C);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.d = scheduledExecutorServiceNewScheduledThreadPool;
            this.e = scheduledFutureScheduleWithFixedDelay;
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            long jC = c();
            for (c cVar : this.b) {
                if (cVar.getExpirationTime() > jC) {
                    return;
                }
                if (this.b.remove(cVar)) {
                    this.c.remove(cVar);
                }
            }
        }

        public c b() {
            if (this.c.isDisposed()) {
                return h28.N;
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

        public long c() {
            return System.nanoTime();
        }

        public void d(c cVar) {
            cVar.setExpirationTime(c() + this.a);
            this.b.offer(cVar);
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
            a();
        }
    }

    public static final class b extends d6e.c implements Runnable {
        public final a b;
        public final c c;
        public final AtomicBoolean d = new AtomicBoolean();
        public final xm2 a = new xm2();

        public b(a aVar) {
            this.b = aVar;
            this.c = aVar.b();
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                if (h28.Y) {
                    this.c.scheduleActual(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.b.d(this.c);
                }
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.d(this.c);
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            return this.a.isDisposed() ? vr4.INSTANCE : this.c.scheduleActual(runnable, j, timeUnit, this.a);
        }
    }

    public static final class c extends ewa {
        public long c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.c = 0L;
        }

        public long getExpirationTime() {
            return this.c;
        }

        public void setExpirationTime(long j) {
            this.c = j;
        }
    }

    static {
        c cVar = new c(new fxd("RxCachedThreadSchedulerShutdown"));
        N = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger(Q, 5).intValue()));
        fxd fxdVar = new fxd("RxCachedThreadScheduler", iMax);
        f = fxdVar;
        C = new fxd("RxCachedWorkerPoolEvictor", iMax);
        Y = Boolean.getBoolean(X);
        a aVar = new a(0L, null, fxdVar);
        Z = aVar;
        aVar.e();
    }

    public h28() {
        this(f);
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new b(this.d.get());
    }

    @Override // defpackage.d6e
    public void shutdown() {
        a aVar;
        a aVar2;
        do {
            aVar = this.d.get();
            aVar2 = Z;
            if (aVar == aVar2) {
                return;
            }
        } while (!fra.a(this.d, aVar, aVar2));
        aVar.e();
    }

    public int size() {
        return this.d.get().c.size();
    }

    @Override // defpackage.d6e
    public void start() {
        a aVar = new a(L, M, this.c);
        if (fra.a(this.d, Z, aVar)) {
            return;
        }
        aVar.e();
    }

    public h28(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference<>(Z);
        start();
    }
}
