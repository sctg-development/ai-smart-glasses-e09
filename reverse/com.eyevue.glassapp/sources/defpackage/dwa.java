package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class dwa extends e6e.c implements o84 {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public dwa(ThreadFactory threadFactory) {
        this.a = l6e.create(threadFactory);
    }

    @Override // defpackage.o84
    public void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b;
    }

    @Override // e6e.c
    @iya
    public o84 schedule(@iya final Runnable run) {
        return schedule(run, 0L, null);
    }

    @iya
    public y5e scheduleActual(final Runnable run, long delayTime, @iya TimeUnit unit, @h1b v84 parent) {
        y5e y5eVar = new y5e(dxd.onSchedule(run), parent);
        if (parent != null && !parent.add(y5eVar)) {
            return y5eVar;
        }
        try {
            y5eVar.setFuture(delayTime <= 0 ? this.a.submit((Callable) y5eVar) : this.a.schedule((Callable) y5eVar, delayTime, unit));
        } catch (RejectedExecutionException e) {
            if (parent != null) {
                parent.remove(y5eVar);
            }
            dxd.onError(e);
        }
        return y5eVar;
    }

    public o84 scheduleDirect(final Runnable run, long delayTime, TimeUnit unit) {
        w5e w5eVar = new w5e(dxd.onSchedule(run), true);
        try {
            w5eVar.setFuture(delayTime <= 0 ? this.a.submit(w5eVar) : this.a.schedule(w5eVar, delayTime, unit));
            return w5eVar;
        } catch (RejectedExecutionException e) {
            dxd.onError(e);
            return ur4.INSTANCE;
        }
    }

    public o84 schedulePeriodicallyDirect(Runnable run, long initialDelay, long period, TimeUnit unit) {
        Runnable runnableOnSchedule = dxd.onSchedule(run);
        if (period <= 0) {
            xs7 xs7Var = new xs7(runnableOnSchedule, this.a);
            try {
                xs7Var.a(initialDelay <= 0 ? this.a.submit(xs7Var) : this.a.schedule(xs7Var, initialDelay, unit));
                return xs7Var;
            } catch (RejectedExecutionException e) {
                dxd.onError(e);
                return ur4.INSTANCE;
            }
        }
        u5e u5eVar = new u5e(runnableOnSchedule, true);
        try {
            u5eVar.setFuture(this.a.scheduleAtFixedRate(u5eVar, initialDelay, period, unit));
            return u5eVar;
        } catch (RejectedExecutionException e2) {
            dxd.onError(e2);
            return ur4.INSTANCE;
        }
    }

    public void shutdown() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdown();
    }

    @Override // e6e.c
    @iya
    public o84 schedule(@iya final Runnable action, long delayTime, @iya TimeUnit unit) {
        return this.b ? ur4.INSTANCE : scheduleActual(action, delayTime, unit, null);
    }
}
