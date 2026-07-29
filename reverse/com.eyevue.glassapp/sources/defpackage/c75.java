package defpackage;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class c75 implements sm0 {
    public Random a = new Random();
    public long b = TimeUnit.SECONDS.toNanos(1);
    public long c = TimeUnit.MINUTES.toNanos(2);
    public double d = 1.6d;
    public double e = 0.2d;
    public long f = this.b;

    public static final class a implements sm0.a {
        @Override // sm0.a
        public sm0 get() {
            return new c75();
        }
    }

    private long uniformRandom(double d, double d2) {
        bqc.checkArgument(d2 >= d);
        return (long) ((this.a.nextDouble() * (d2 - d)) + d);
    }

    @nkh
    public c75 a(long j) {
        this.b = j;
        return this;
    }

    @nkh
    public c75 b(double d) {
        this.e = d;
        return this;
    }

    @nkh
    public c75 c(long j) {
        this.c = j;
        return this;
    }

    @nkh
    public c75 d(double d) {
        this.d = d;
        return this;
    }

    @nkh
    public c75 e(Random random) {
        this.a = random;
        return this;
    }

    @Override // defpackage.sm0
    public long nextBackoffNanos() {
        long j = this.f;
        double d = j;
        this.f = Math.min((long) (this.d * d), this.c);
        double d2 = this.e;
        return j + uniformRandom((-d2) * d, d2 * d);
    }
}
