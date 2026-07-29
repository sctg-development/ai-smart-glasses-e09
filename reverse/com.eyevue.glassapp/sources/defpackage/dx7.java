package defpackage;

import java.time.Duration;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public final class dx7 {
    private dx7() {
    }

    @df7
    public static long a(Duration duration) {
        try {
            return duration.toNanos();
        } catch (ArithmeticException unused) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }
}
