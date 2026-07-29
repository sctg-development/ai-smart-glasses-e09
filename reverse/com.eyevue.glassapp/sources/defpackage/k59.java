package defpackage;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class k59 {
    public static final double a = 1.0d / Math.pow(10.0d, 6.0d);

    private k59() {
    }

    public static double getElapsedMillis(long j) {
        return (getLogTime() - j) * a;
    }

    @pxf(17)
    public static long getLogTime() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
