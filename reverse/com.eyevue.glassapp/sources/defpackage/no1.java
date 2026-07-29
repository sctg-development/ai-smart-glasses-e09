package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class no1 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 29;
    public static final int e = 536870911;
    public static final int f = 536870911;

    @dza
    @cb8
    public static final usf g = new usf("RESUME_TOKEN");

    private static final int decisionAndIndex(int i, int i2) {
        return (i << 29) + i2;
    }

    private static final int getDecision(int i) {
        return i >> 29;
    }

    private static final int getIndex(int i) {
        return i & 536870911;
    }
}
