package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class vq9 {
    public static final c i = new a();
    public final long a;
    public final c b;

    @tv1
    public ScheduledFuture<?> c;
    public Runnable d;
    public ScheduledExecutorService e;
    public long f;
    public boolean g;
    public boolean h;

    public class a implements c {
        @Override // vq9.c
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ ScheduledExecutorService a;
        public final /* synthetic */ Runnable b;

        public b(ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
            this.a = scheduledExecutorService;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!vq9.this.g) {
                this.b.run();
                vq9.this.c = null;
            } else {
                if (vq9.this.h) {
                    return;
                }
                vq9 vq9Var = vq9.this;
                vq9Var.c = this.a.schedule(vq9Var.d, vq9.this.f - vq9.this.b.nanoTime(), TimeUnit.NANOSECONDS);
                vq9.this.g = false;
            }
        }
    }

    @nkh
    public interface c {
        long nanoTime();
    }

    public vq9(long j) {
        this(j, i);
    }

    public void onTransportActive() {
        this.h = true;
        this.g = true;
    }

    public void onTransportIdle() {
        this.h = false;
        ScheduledFuture<?> scheduledFuture = this.c;
        if (scheduledFuture == null) {
            return;
        }
        if (!scheduledFuture.isDone()) {
            this.f = this.b.nanoTime() + this.a;
        } else {
            this.g = false;
            this.c = this.e.schedule(this.d, this.a, TimeUnit.NANOSECONDS);
        }
    }

    public void onTransportTermination() {
        ScheduledFuture<?> scheduledFuture = this.c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.c = null;
        }
    }

    public void start(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.e = scheduledExecutorService;
        this.f = this.b.nanoTime() + this.a;
        x49 x49Var = new x49(new b(scheduledExecutorService, runnable));
        this.d = x49Var;
        this.c = scheduledExecutorService.schedule(x49Var, this.a, TimeUnit.NANOSECONDS);
    }

    @nkh
    public vq9(long j, c cVar) {
        this.a = j;
        this.b = cVar;
    }
}
