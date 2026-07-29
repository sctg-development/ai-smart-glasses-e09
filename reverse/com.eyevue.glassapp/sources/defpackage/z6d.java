package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@kp4
@g17
@i48
public abstract class z6d {
    public final a a;

    @tv1
    public volatile Object b;

    public static abstract class a {

        /* JADX INFO: renamed from: z6d$a$a, reason: collision with other inner class name */
        public class C0810a extends a {
            public final vhf a = vhf.createStarted();

            @Override // z6d.a
            public long a() {
                return this.a.elapsed(TimeUnit.MICROSECONDS);
            }

            @Override // z6d.a
            public void b(long micros) {
                if (micros > 0) {
                    o1h.sleepUninterruptibly(micros, TimeUnit.MICROSECONDS);
                }
            }
        }

        public static a createFromSystemTimer() {
            return new C0810a();
        }

        public abstract long a();

        public abstract void b(long micros);
    }

    public z6d(a stopwatch) {
        this.a = (a) bqc.checkNotNull(stopwatch);
    }

    @nkh
    public static z6d a(double permitsPerSecond, long warmupPeriod, TimeUnit unit, double coldFactor, a stopwatch) {
        r5f.c cVar = new r5f.c(stopwatch, warmupPeriod, unit, coldFactor);
        cVar.setRate(permitsPerSecond);
        return cVar;
    }

    @nkh
    public static z6d b(double permitsPerSecond, a stopwatch) {
        r5f.b bVar = new r5f.b(stopwatch, 1.0d);
        bVar.setRate(permitsPerSecond);
        return bVar;
    }

    private boolean canAcquire(long nowMicros, long timeoutMicros) {
        return e(nowMicros) - timeoutMicros <= nowMicros;
    }

    private static void checkPermits(int permits) {
        bqc.checkArgument(permits > 0, "Requested permits (%s) must be positive", permits);
    }

    public static z6d create(double permitsPerSecond) {
        return b(permitsPerSecond, a.createFromSystemTimer());
    }

    private Object mutex() {
        Object obj = this.b;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.b;
                    if (obj == null) {
                        obj = new Object();
                        this.b = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }

    @vn1
    public double acquire() {
        return acquire(1);
    }

    public abstract double c();

    public abstract void d(double permitsPerSecond, long nowMicros);

    public abstract long e(long nowMicros);

    public final long f(int permits) {
        long jG;
        checkPermits(permits);
        synchronized (mutex()) {
            jG = g(permits, this.a.a());
        }
        return jG;
    }

    public final long g(int permits, long nowMicros) {
        return Math.max(h(permits, nowMicros) - nowMicros, 0L);
    }

    public final double getRate() {
        double dC;
        synchronized (mutex()) {
            dC = c();
        }
        return dC;
    }

    public abstract long h(int permits, long nowMicros);

    public final void setRate(double permitsPerSecond) {
        bqc.checkArgument(permitsPerSecond > 0.0d, "rate must be positive");
        synchronized (mutex()) {
            d(permitsPerSecond, this.a.a());
        }
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(getRate()));
    }

    public boolean tryAcquire(long timeout, TimeUnit unit) {
        return tryAcquire(1, timeout, unit);
    }

    public static z6d create(double permitsPerSecond, long warmupPeriod, TimeUnit unit) {
        bqc.checkArgument(warmupPeriod >= 0, "warmupPeriod must not be negative: %s", warmupPeriod);
        return a(permitsPerSecond, warmupPeriod, unit, 3.0d, a.createFromSystemTimer());
    }

    @vn1
    public double acquire(int permits) {
        long jF = f(permits);
        this.a.b(jF);
        return (jF * 1.0d) / TimeUnit.SECONDS.toMicros(1L);
    }

    public boolean tryAcquire(int permits) {
        return tryAcquire(permits, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire() {
        return tryAcquire(1, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire(int permits, long timeout, TimeUnit unit) {
        long jMax = Math.max(unit.toMicros(timeout), 0L);
        checkPermits(permits);
        synchronized (mutex()) {
            try {
                long jA = this.a.a();
                if (!canAcquire(jA, jMax)) {
                    return false;
                }
                this.a.b(g(permits, jA));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
