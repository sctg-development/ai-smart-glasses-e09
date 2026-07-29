package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class yt2 {

    @dza
    public static final yt2 a = new yt2();

    @cb8
    public static final double b = Math.log(2.0d);

    @cb8
    public static final double c;

    @cb8
    public static final double d;

    @cb8
    public static final double e;

    @cb8
    public static final double f;

    @cb8
    public static final double g;

    static {
        double dUlp = Math.ulp(1.0d);
        c = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        d = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        e = dSqrt2;
        double d2 = 1;
        f = d2 / dSqrt;
        g = d2 / dSqrt2;
    }

    private yt2() {
    }
}
