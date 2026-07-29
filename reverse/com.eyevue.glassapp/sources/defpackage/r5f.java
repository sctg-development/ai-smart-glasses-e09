package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class r5f extends z6d {
    public double c;
    public double d;
    public double e;
    public long f;

    public static final class b extends r5f {
        public final double g;

        public b(z6d.a stopwatch, double maxBurstSeconds) {
            super(stopwatch);
            this.g = maxBurstSeconds;
        }

        @Override // defpackage.r5f
        public double i() {
            return this.e;
        }

        @Override // defpackage.r5f
        public void j(double permitsPerSecond, double stableIntervalMicros) {
            double d = this.d;
            double d2 = this.g * permitsPerSecond;
            this.d = d2;
            if (d == Double.POSITIVE_INFINITY) {
                this.c = d2;
            } else {
                this.c = d != 0.0d ? (this.c * d2) / d : 0.0d;
            }
        }

        @Override // defpackage.r5f
        public long l(double storedPermits, double permitsToTake) {
            return 0L;
        }
    }

    public static final class c extends r5f {
        public final long g;
        public double h;
        public double i;
        public double j;

        public c(z6d.a stopwatch, long warmupPeriod, TimeUnit timeUnit, double coldFactor) {
            super(stopwatch);
            this.g = timeUnit.toMicros(warmupPeriod);
            this.j = coldFactor;
        }

        private double permitsToTime(double permits) {
            return this.e + (permits * this.h);
        }

        @Override // defpackage.r5f
        public double i() {
            return this.g / this.d;
        }

        @Override // defpackage.r5f
        public void j(double permitsPerSecond, double stableIntervalMicros) {
            double d = this.d;
            double d2 = this.j * stableIntervalMicros;
            long j = this.g;
            double d3 = (j * 0.5d) / stableIntervalMicros;
            this.i = d3;
            double d4 = ((j * 2.0d) / (stableIntervalMicros + d2)) + d3;
            this.d = d4;
            this.h = (d2 - stableIntervalMicros) / (d4 - d3);
            if (d == Double.POSITIVE_INFINITY) {
                this.c = 0.0d;
                return;
            }
            if (d != 0.0d) {
                d4 = (this.c * d4) / d;
            }
            this.c = d4;
        }

        @Override // defpackage.r5f
        public long l(double storedPermits, double permitsToTake) {
            long jPermitsToTime;
            double d = storedPermits - this.i;
            if (d > 0.0d) {
                double dMin = Math.min(d, permitsToTake);
                jPermitsToTime = (long) (((permitsToTime(d) + permitsToTime(d - dMin)) * dMin) / 2.0d);
                permitsToTake -= dMin;
            } else {
                jPermitsToTime = 0;
            }
            return jPermitsToTime + ((long) (this.e * permitsToTake));
        }
    }

    @Override // defpackage.z6d
    public final double c() {
        return TimeUnit.SECONDS.toMicros(1L) / this.e;
    }

    @Override // defpackage.z6d
    public final void d(double permitsPerSecond, long nowMicros) {
        k(nowMicros);
        double micros = TimeUnit.SECONDS.toMicros(1L) / permitsPerSecond;
        this.e = micros;
        j(permitsPerSecond, micros);
    }

    @Override // defpackage.z6d
    public final long e(long nowMicros) {
        return this.f;
    }

    @Override // defpackage.z6d
    public final long h(int requiredPermits, long nowMicros) {
        k(nowMicros);
        long j = this.f;
        double d = requiredPermits;
        double dMin = Math.min(d, this.c);
        this.f = e89.saturatedAdd(this.f, l(this.c, dMin) + ((long) ((d - dMin) * this.e)));
        this.c -= dMin;
        return j;
    }

    public abstract double i();

    public abstract void j(double permitsPerSecond, double stableIntervalMicros);

    public void k(long nowMicros) {
        long j = this.f;
        if (nowMicros > j) {
            this.c = Math.min(this.d, this.c + ((nowMicros - j) / i()));
            this.f = nowMicros;
        }
    }

    public abstract long l(double storedPermits, double permitsToTake);

    private r5f(z6d.a stopwatch) {
        super(stopwatch);
        this.f = 0L;
    }
}
