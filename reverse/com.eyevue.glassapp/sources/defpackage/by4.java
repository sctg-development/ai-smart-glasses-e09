package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class by4 {
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final long e = 1000000;
    public static final long f = 9223372036854L;
    public static final long g = 4611686018427387903L;

    @dza
    public static final usf a = new usf("REMOVED_TASK");

    @dza
    public static final usf h = new usf("CLOSED_EMPTY");

    public static final long delayNanosToMillis(long j) {
        return j / 1000000;
    }

    public static final long delayToNanos(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }
}
