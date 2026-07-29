package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public class fbf {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;

    private static String humanReadableSpeed(long j, boolean z) {
        return u8h.humanReadableBytes(j, z) + "/s";
    }

    public long a() {
        return SystemClock.uptimeMillis();
    }

    public String averageSpeed() {
        return speedFromBegin();
    }

    public synchronized void downloading(long j) {
        try {
            if (this.a == 0) {
                long jA = a();
                this.a = jA;
                this.d = jA;
            }
            this.b += j;
            this.f += j;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void endTask() {
        this.e = a();
    }

    public synchronized void flush() {
        long jA = a();
        long j = this.b;
        long jMax = Math.max(1L, jA - this.a);
        this.b = 0L;
        this.a = jA;
        this.c = (long) ((j / jMax) * 1000.0f);
    }

    public synchronized long getBytesPerSecondAndFlush() {
        long jA = a() - this.a;
        if (jA < 1000) {
            long j = this.c;
            if (j != 0) {
                return j;
            }
        }
        if (this.c == 0 && jA < 500) {
            return 0L;
        }
        return getInstantBytesPerSecondAndFlush();
    }

    public synchronized long getBytesPerSecondFromBegin() {
        long jA;
        try {
            jA = this.e;
            if (jA == 0) {
                jA = a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (long) ((this.f / Math.max(1L, jA - this.d)) * 1000.0f);
    }

    public long getInstantBytesPerSecondAndFlush() {
        flush();
        return this.c;
    }

    public synchronized long getInstantSpeedDurationMillis() {
        return a() - this.a;
    }

    public String getSpeedWithBinaryAndFlush() {
        return humanReadableSpeed(getInstantBytesPerSecondAndFlush(), false);
    }

    public String getSpeedWithSIAndFlush() {
        return humanReadableSpeed(getInstantBytesPerSecondAndFlush(), true);
    }

    public String instantSpeed() {
        return getSpeedWithSIAndFlush();
    }

    public String lastSpeed() {
        return humanReadableSpeed(this.c, true);
    }

    public synchronized void reset() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
    }

    public String speed() {
        return humanReadableSpeed(getBytesPerSecondAndFlush(), true);
    }

    public String speedFromBegin() {
        return humanReadableSpeed(getBytesPerSecondFromBegin(), true);
    }
}
