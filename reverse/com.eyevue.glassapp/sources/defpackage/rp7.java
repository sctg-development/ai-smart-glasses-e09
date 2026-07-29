package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rp7 {
    public static final long a = 9223372034707292159L;
    public static final long b = 2139095040;
    public static final long c = 9187343241974906880L;
    public static final long d = 9205357640488583168L;
    public static final long e = -9223372034707292160L;
    public static final long f = -9223372034707292160L;
    public static final long g = 4294967297L;
    public static final long h = 9187343246269874177L;

    public static final void checkPrecondition(boolean z, @dza dm6<String> dm6Var) {
        if (z) {
            return;
        }
        throwIllegalStateException(dm6Var.invoke());
    }

    public static final void throwIllegalStateException(@dza String str) {
        throw new IllegalStateException(str);
    }
}
