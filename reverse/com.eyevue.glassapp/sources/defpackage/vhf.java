package defpackage;

import com.blankj.utilcode.util.f;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public final class vhf {
    public final jag a;
    public boolean b;
    public long c;
    public long d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public vhf() {
        this.a = jag.systemTicker();
    }

    private static String abbreviate(TimeUnit unit) {
        switch (a.a[unit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return w32.h;
            case 5:
                return "min";
            case 6:
                return w32.g;
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    private static TimeUnit chooseUnit(long nanos) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(nanos, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(nanos, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(nanos, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(nanos, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(nanos, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(nanos, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    public static vhf createStarted() {
        return new vhf().start();
    }

    public static vhf createUnstarted() {
        return new vhf();
    }

    private long elapsedNanos() {
        return this.b ? (this.a.read() - this.d) + this.c : this.c;
    }

    public long elapsed(TimeUnit desiredUnit) {
        return desiredUnit.convert(elapsedNanos(), TimeUnit.NANOSECONDS);
    }

    public boolean isRunning() {
        return this.b;
    }

    @vn1
    public vhf reset() {
        this.c = 0L;
        this.b = false;
        return this;
    }

    @vn1
    public vhf start() {
        bqc.checkState(!this.b, "This stopwatch is already running.");
        this.b = true;
        this.d = this.a.read();
        return this;
    }

    @vn1
    public vhf stop() {
        long j = this.a.read();
        bqc.checkState(this.b, "This stopwatch is already stopped.");
        this.b = false;
        this.c += j - this.d;
        return this;
    }

    public String toString() {
        long jElapsedNanos = elapsedNanos();
        TimeUnit timeUnitChooseUnit = chooseUnit(jElapsedNanos);
        return pfc.c(jElapsedNanos / TimeUnit.NANOSECONDS.convert(1L, timeUnitChooseUnit)) + f.z + abbreviate(timeUnitChooseUnit);
    }

    public static vhf createStarted(jag ticker) {
        return new vhf(ticker).start();
    }

    public static vhf createUnstarted(jag ticker) {
        return new vhf(ticker);
    }

    public vhf(jag ticker) {
        this.a = (jag) bqc.checkNotNull(ticker, "ticker");
    }
}
