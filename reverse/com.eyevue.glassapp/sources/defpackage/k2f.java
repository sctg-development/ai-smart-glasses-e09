package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k2f extends e6e {
    public static final ScheduledExecutorService C;
    public static final String e = "rx3.single-priority";
    public static final String f = "RxSingleScheduler";
    public static final gxd m;
    public final ThreadFactory c;
    public final AtomicReference<ScheduledExecutorService> d;

    public static final class a extends e6e.c {
        public final ScheduledExecutorService a;
        public final wm2 b = new wm2();
        public volatile boolean c;

        public a(ScheduledExecutorService executor) {
            this.a = executor;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run, long delay, @iya TimeUnit unit) {
            if (this.c) {
                return ur4.INSTANCE;
            }
            y5e y5eVar = new y5e(dxd.onSchedule(run), this.b);
            this.b.add(y5eVar);
            try {
                y5eVar.setFuture(delay <= 0 ? this.a.submit((Callable) y5eVar) : this.a.schedule((Callable) y5eVar, delay, unit));
                return y5eVar;
            } catch (RejectedExecutionException e) {
                dispose();
                dxd.onError(e);
                return ur4.INSTANCE;
            }
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        C = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        m = new gxd("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger(e, 5).intValue())), true);
    }

    public k2f() {
        this(m);
    }

    public static ScheduledExecutorService c(ThreadFactory threadFactory) {
        return l6e.create(threadFactory);
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new a(this.d.get());
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run, long delay, TimeUnit unit) {
        w5e w5eVar = new w5e(dxd.onSchedule(run), true);
        try {
            w5eVar.setFuture(delay <= 0 ? this.d.get().submit(w5eVar) : this.d.get().schedule(w5eVar, delay, unit));
            return w5eVar;
        } catch (RejectedExecutionException e2) {
            dxd.onError(e2);
            return ur4.INSTANCE;
        }
    }

    @Override // defpackage.e6e
    @iya
    public o84 schedulePeriodicallyDirect(@iya Runnable run, long initialDelay, long period, TimeUnit unit) {
        Runnable runnableOnSchedule = dxd.onSchedule(run);
        if (period > 0) {
            u5e u5eVar = new u5e(runnableOnSchedule, true);
            try {
                u5eVar.setFuture(this.d.get().scheduleAtFixedRate(u5eVar, initialDelay, period, unit));
                return u5eVar;
            } catch (RejectedExecutionException e2) {
                dxd.onError(e2);
                return ur4.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.d.get();
        xs7 xs7Var = new xs7(runnableOnSchedule, scheduledExecutorService);
        try {
            xs7Var.a(initialDelay <= 0 ? scheduledExecutorService.submit(xs7Var) : scheduledExecutorService.schedule(xs7Var, initialDelay, unit));
            return xs7Var;
        } catch (RejectedExecutionException e3) {
            dxd.onError(e3);
            return ur4.INSTANCE;
        }
    }

    @Override // defpackage.e6e
    public void shutdown() {
        AtomicReference<ScheduledExecutorService> atomicReference = this.d;
        ScheduledExecutorService scheduledExecutorService = C;
        ScheduledExecutorService andSet = atomicReference.getAndSet(scheduledExecutorService);
        if (andSet != scheduledExecutorService) {
            andSet.shutdownNow();
        }
    }

    @Override // defpackage.e6e
    public void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceC = null;
        do {
            scheduledExecutorService = this.d.get();
            if (scheduledExecutorService != C) {
                if (scheduledExecutorServiceC != null) {
                    scheduledExecutorServiceC.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceC == null) {
                scheduledExecutorServiceC = c(this.c);
            }
        } while (!fra.a(this.d, scheduledExecutorService, scheduledExecutorServiceC));
    }

    public k2f(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.d = atomicReference;
        this.c = threadFactory;
        atomicReference.lazySet(c(threadFactory));
    }
}
