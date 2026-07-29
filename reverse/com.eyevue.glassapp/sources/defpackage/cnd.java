package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class cnd {
    public final ScheduledExecutorService a;
    public final Executor b;
    public final Runnable c;
    public final vhf d;
    public long e;
    public boolean f;
    public ScheduledFuture<?> g;

    public final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!cnd.this.f) {
                cnd.this.g = null;
                return;
            }
            long jNanoTime = cnd.this.nanoTime();
            if (cnd.this.e - jNanoTime > 0) {
                cnd cndVar = cnd.this;
                cndVar.g = cndVar.a.schedule(new c(), cnd.this.e - jNanoTime, TimeUnit.NANOSECONDS);
            } else {
                cnd.this.f = false;
                cnd.this.g = null;
                cnd.this.c.run();
            }
        }
    }

    public final class c implements Runnable {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isEnabled() {
            return cnd.this.f;
        }

        @Override // java.lang.Runnable
        public void run() {
            cnd.this.b.execute(new b());
        }
    }

    public cnd(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, vhf vhfVar) {
        this.c = runnable;
        this.b = executor;
        this.a = scheduledExecutorService;
        this.d = vhfVar;
        vhfVar.start();
    }

    @nkh
    public static boolean j(Runnable runnable) {
        return ((c) runnable).isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long nanoTime() {
        return this.d.elapsed(TimeUnit.NANOSECONDS);
    }

    public void i(boolean z) {
        ScheduledFuture<?> scheduledFuture;
        this.f = false;
        if (!z || (scheduledFuture = this.g) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.g = null;
    }

    public void k(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        long jNanoTime = nanoTime() + nanos;
        this.f = true;
        if (jNanoTime - this.e < 0 || this.g == null) {
            ScheduledFuture<?> scheduledFuture = this.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.g = this.a.schedule(new c(), nanos, TimeUnit.NANOSECONDS);
        }
        this.e = jNanoTime;
    }
}
