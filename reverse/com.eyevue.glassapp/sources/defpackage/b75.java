package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class b75 {
    public static final long j = 1000;
    public static final double k = 1.5d;
    public static final long l = 60000;
    public final ba0 a;
    public final ba0.d b;
    public final long c;
    public final double d;
    public final long e;
    public long f;
    public long g;
    public long h;
    public ba0.b i;

    public b75(ba0 ba0Var, ba0.d dVar, long j2, double d, long j3) {
        this.a = ba0Var;
        this.b = dVar;
        this.c = j2;
        this.d = d;
        this.e = j3;
        this.f = j3;
        this.h = new Date().getTime();
        reset();
    }

    private long jitterDelayMs() {
        return (long) ((Math.random() - 0.5d) * this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$backoffAndRun$0(Runnable runnable) {
        this.h = new Date().getTime();
        runnable.run();
    }

    public void backoffAndRun(final Runnable runnable) {
        cancel();
        long jJitterDelayMs = this.g + jitterDelayMs();
        long jMax = Math.max(0L, new Date().getTime() - this.h);
        long jMax2 = Math.max(0L, jJitterDelayMs - jMax);
        if (this.g > 0) {
            x59.debug(getClass().getSimpleName(), "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)", Long.valueOf(jMax2), Long.valueOf(this.g), Long.valueOf(jJitterDelayMs), Long.valueOf(jMax));
        }
        this.i = this.a.enqueueAfterDelay(this.b, jMax2, new Runnable() { // from class: a75
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$backoffAndRun$0(runnable);
            }
        });
        long j2 = (long) (this.g * this.d);
        this.g = j2;
        long j3 = this.c;
        if (j2 < j3) {
            this.g = j3;
        } else {
            long j4 = this.f;
            if (j2 > j4) {
                this.g = j4;
            }
        }
        this.f = this.e;
    }

    public void cancel() {
        ba0.b bVar = this.i;
        if (bVar != null) {
            bVar.cancel();
            this.i = null;
        }
    }

    public void reset() {
        this.g = 0L;
    }

    public void resetToMax() {
        this.g = this.f;
    }

    public void setTemporaryMaxDelay(long j2) {
        this.f = j2;
    }

    public b75(ba0 ba0Var, ba0.d dVar) {
        this(ba0Var, dVar, 1000L, 1.5d, 60000L);
    }
}
