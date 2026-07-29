package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j2f extends d6e {
    public static final ScheduledExecutorService C;
    public static final String e = "rx2.single-priority";
    public static final String f = "RxSingleScheduler";
    public static final fxd m;
    public final ThreadFactory c;
    public final AtomicReference<ScheduledExecutorService> d;

    public static final class a extends d6e.c {
        public final ScheduledExecutorService a;
        public final xm2 b = new xm2();
        public volatile boolean c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            if (this.c) {
                return vr4.INSTANCE;
            }
            z5e z5eVar = new z5e(exd.onSchedule(runnable), this.b);
            this.b.add(z5eVar);
            try {
                z5eVar.setFuture(j <= 0 ? this.a.submit((Callable) z5eVar) : this.a.schedule((Callable) z5eVar, j, timeUnit));
                return z5eVar;
            } catch (RejectedExecutionException e) {
                dispose();
                exd.onError(e);
                return vr4.INSTANCE;
            }
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        C = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        m = new fxd("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger(e, 5).intValue())), true);
    }

    public j2f() {
        this(m);
    }

    public static ScheduledExecutorService b(ThreadFactory threadFactory) {
        return k6e.create(threadFactory);
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new a(this.d.get());
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable, long j, TimeUnit timeUnit) {
        x5e x5eVar = new x5e(exd.onSchedule(runnable));
        try {
            x5eVar.setFuture(j <= 0 ? this.d.get().submit(x5eVar) : this.d.get().schedule(x5eVar, j, timeUnit));
            return x5eVar;
        } catch (RejectedExecutionException e2) {
            exd.onError(e2);
            return vr4.INSTANCE;
        }
    }

    @Override // defpackage.d6e
    @hya
    public p84 schedulePeriodicallyDirect(@hya Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableOnSchedule = exd.onSchedule(runnable);
        if (j2 > 0) {
            v5e v5eVar = new v5e(runnableOnSchedule);
            try {
                v5eVar.setFuture(this.d.get().scheduleAtFixedRate(v5eVar, j, j2, timeUnit));
                return v5eVar;
            } catch (RejectedExecutionException e2) {
                exd.onError(e2);
                return vr4.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.d.get();
        ys7 ys7Var = new ys7(runnableOnSchedule, scheduledExecutorService);
        try {
            ys7Var.a(j <= 0 ? scheduledExecutorService.submit(ys7Var) : scheduledExecutorService.schedule(ys7Var, j, timeUnit));
            return ys7Var;
        } catch (RejectedExecutionException e3) {
            exd.onError(e3);
            return vr4.INSTANCE;
        }
    }

    @Override // defpackage.d6e
    public void shutdown() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.d.get();
        ScheduledExecutorService scheduledExecutorService2 = C;
        if (scheduledExecutorService == scheduledExecutorService2 || (andSet = this.d.getAndSet(scheduledExecutorService2)) == scheduledExecutorService2) {
            return;
        }
        andSet.shutdownNow();
    }

    @Override // defpackage.d6e
    public void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceB = null;
        do {
            scheduledExecutorService = this.d.get();
            if (scheduledExecutorService != C) {
                if (scheduledExecutorServiceB != null) {
                    scheduledExecutorServiceB.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceB == null) {
                scheduledExecutorServiceB = b(this.c);
            }
        } while (!fra.a(this.d, scheduledExecutorService, scheduledExecutorServiceB));
    }

    public j2f(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.d = atomicReference;
        this.c = threadFactory;
        atomicReference.lazySet(b(threadFactory));
    }
}
