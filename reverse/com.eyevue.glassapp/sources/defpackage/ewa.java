package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class ewa extends d6e.c implements p84 {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public ewa(ThreadFactory threadFactory) {
        this.a = k6e.create(threadFactory);
    }

    @Override // defpackage.p84
    public void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b;
    }

    @Override // d6e.c
    @hya
    public p84 schedule(@hya Runnable runnable) {
        return schedule(runnable, 0L, null);
    }

    @hya
    public z5e scheduleActual(Runnable runnable, long j, @hya TimeUnit timeUnit, @g1b w84 w84Var) {
        z5e z5eVar = new z5e(exd.onSchedule(runnable), w84Var);
        if (w84Var != null && !w84Var.add(z5eVar)) {
            return z5eVar;
        }
        try {
            z5eVar.setFuture(j <= 0 ? this.a.submit((Callable) z5eVar) : this.a.schedule((Callable) z5eVar, j, timeUnit));
        } catch (RejectedExecutionException e) {
            if (w84Var != null) {
                w84Var.remove(z5eVar);
            }
            exd.onError(e);
        }
        return z5eVar;
    }

    public p84 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        x5e x5eVar = new x5e(exd.onSchedule(runnable));
        try {
            x5eVar.setFuture(j <= 0 ? this.a.submit(x5eVar) : this.a.schedule(x5eVar, j, timeUnit));
            return x5eVar;
        } catch (RejectedExecutionException e) {
            exd.onError(e);
            return vr4.INSTANCE;
        }
    }

    public p84 schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableOnSchedule = exd.onSchedule(runnable);
        if (j2 <= 0) {
            ys7 ys7Var = new ys7(runnableOnSchedule, this.a);
            try {
                ys7Var.a(j <= 0 ? this.a.submit(ys7Var) : this.a.schedule(ys7Var, j, timeUnit));
                return ys7Var;
            } catch (RejectedExecutionException e) {
                exd.onError(e);
                return vr4.INSTANCE;
            }
        }
        v5e v5eVar = new v5e(runnableOnSchedule);
        try {
            v5eVar.setFuture(this.a.scheduleAtFixedRate(v5eVar, j, j2, timeUnit));
            return v5eVar;
        } catch (RejectedExecutionException e2) {
            exd.onError(e2);
            return vr4.INSTANCE;
        }
    }

    public void shutdown() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdown();
    }

    @Override // d6e.c
    @hya
    public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
        return this.b ? vr4.INSTANCE : scheduleActual(runnable, j, timeUnit, null);
    }
}
