package defpackage;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class ii3 implements Comparable<ii3> {
    public static final b d = new b();
    public static final long e;
    public static final long f;
    public static final long m;
    public final c a;
    public final long b;
    public volatile boolean c;

    public static class b extends c {
        private b() {
        }

        @Override // ii3.c
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    public static abstract class c {
        public abstract long nanoTime();
    }

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        e = nanos;
        f = -nanos;
        m = TimeUnit.SECONDS.toNanos(1L);
    }

    private ii3(c cVar, long j, boolean z) {
        this(cVar, cVar.nanoTime(), j, z);
    }

    public static ii3 after(long j, TimeUnit timeUnit) {
        return after(j, timeUnit, d);
    }

    private static <T> T checkNotNull(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    private void checkTicker(ii3 ii3Var) {
        if (this.a == ii3Var.a) {
            return;
        }
        throw new AssertionError("Tickers (" + this.a + " and " + ii3Var.a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public static c getSystemTicker() {
        return d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ii3)) {
            return false;
        }
        ii3 ii3Var = (ii3) obj;
        c cVar = this.a;
        if (cVar != null ? cVar == ii3Var.a : ii3Var.a == null) {
            return this.b == ii3Var.b;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.asList(this.a, Long.valueOf(this.b)).hashCode();
    }

    public boolean isBefore(ii3 ii3Var) {
        checkTicker(ii3Var);
        return this.b - ii3Var.b < 0;
    }

    public boolean isExpired() {
        if (!this.c) {
            if (this.b - this.a.nanoTime() > 0) {
                return false;
            }
            this.c = true;
        }
        return true;
    }

    public ii3 minimum(ii3 ii3Var) {
        checkTicker(ii3Var);
        return isBefore(ii3Var) ? this : ii3Var;
    }

    public ii3 offset(long j, TimeUnit timeUnit) {
        return j == 0 ? this : new ii3(this.a, this.b, timeUnit.toNanos(j), isExpired());
    }

    public ScheduledFuture<?> runOnExpiration(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        checkNotNull(runnable, "task");
        checkNotNull(scheduledExecutorService, "scheduler");
        return scheduledExecutorService.schedule(runnable, this.b - this.a.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public long timeRemaining(TimeUnit timeUnit) {
        long jNanoTime = this.a.nanoTime();
        if (!this.c && this.b - jNanoTime <= 0) {
            this.c = true;
        }
        return timeUnit.convert(this.b - jNanoTime, TimeUnit.NANOSECONDS);
    }

    public String toString() {
        long jTimeRemaining = timeRemaining(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jTimeRemaining);
        long j = m;
        long j2 = jAbs / j;
        long jAbs2 = Math.abs(jTimeRemaining) % j;
        StringBuilder sb = new StringBuilder();
        if (jTimeRemaining < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        if (this.a != d) {
            sb.append(" (ticker=" + this.a + wja.d);
        }
        return sb.toString();
    }

    private ii3(c cVar, long j, long j2, boolean z) {
        this.a = cVar;
        long jMin = Math.min(e, Math.max(f, j2));
        this.b = j + jMin;
        this.c = z && jMin <= 0;
    }

    public static ii3 after(long j, TimeUnit timeUnit, c cVar) {
        checkNotNull(timeUnit, "units");
        return new ii3(cVar, timeUnit.toNanos(j), true);
    }

    @Override // java.lang.Comparable
    public int compareTo(ii3 ii3Var) {
        checkTicker(ii3Var);
        long j = this.b - ii3Var.b;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }
}
