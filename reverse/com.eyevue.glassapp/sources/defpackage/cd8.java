package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class cd8 {

    @nkh
    public static final int h = 2;

    @nkh
    public static final long i = TimeUnit.HOURS.toNanos(2);
    public final boolean a;
    public final long b;
    public final b c;
    public final long d;
    public long e;
    public boolean f;
    public int g;

    @nkh
    public static class a implements b {
        public static final a a = new a();

        @Override // cd8.b
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    @nkh
    public interface b {
        long nanoTime();
    }

    public cd8(boolean z, long j, TimeUnit timeUnit) {
        this(z, j, timeUnit, a.a);
    }

    private static long compareNanos(long j, long j2) {
        return j - j2;
    }

    public void onTransportActive() {
        this.f = true;
    }

    public void onTransportIdle() {
        this.f = false;
    }

    @aw1
    public boolean pingAcceptable() {
        long jNanoTime = this.c.nanoTime();
        if (this.f || this.a ? compareNanos(this.e + this.b, jNanoTime) <= 0 : compareNanos(this.e + i, jNanoTime) <= 0) {
            this.e = jNanoTime;
            return true;
        }
        int i2 = this.g + 1;
        this.g = i2;
        return i2 <= 2;
    }

    public void resetCounters() {
        this.e = this.d;
        this.g = 0;
    }

    @nkh
    public cd8(boolean z, long j, TimeUnit timeUnit, b bVar) {
        bqc.checkArgument(j >= 0, "minTime must be non-negative: %s", j);
        this.a = z;
        this.b = Math.min(timeUnit.toNanos(j), i);
        this.c = bVar;
        long jNanoTime = bVar.nanoTime();
        this.d = jNanoTime;
        this.e = jNanoTime;
    }
}
