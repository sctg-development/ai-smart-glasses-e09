package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class xd2 extends wd2 {
    @dza
    @nxe(version = "1.1")
    public static <T extends Comparable<? super T>> T maxOf(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "a");
        t08.checkNotNullParameter(t2, tqh.r);
        return t.compareTo(t2) >= 0 ? t : t2;
    }

    @dza
    @nxe(version = "1.1")
    public static final <T extends Comparable<? super T>> T minOf(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "a");
        t08.checkNotNullParameter(t2, tqh.r);
        return t.compareTo(t2) <= 0 ? t : t2;
    }

    @bq7
    @nxe(version = "1.1")
    private static final byte maxOf(byte b, byte b2) {
        return (byte) Math.max((int) b, (int) b2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final byte minOf(byte b, byte b2) {
        return (byte) Math.min((int) b, (int) b2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final short maxOf(short s, short s2) {
        return (short) Math.max((int) s, (int) s2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final short minOf(short s, short s2) {
        return (short) Math.min((int) s, (int) s2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final int maxOf(int i, int i2) {
        return Math.max(i, i2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final int minOf(int i, int i2) {
        return Math.min(i, i2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final long maxOf(long j, long j2) {
        return Math.max(j, j2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final long minOf(long j, long j2) {
        return Math.min(j, j2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final float maxOf(float f, float f2) {
        return Math.max(f, f2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final float minOf(float f, float f2) {
        return Math.min(f, f2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final double maxOf(double d, double d2) {
        return Math.max(d, d2);
    }

    @bq7
    @nxe(version = "1.1")
    private static final double minOf(double d, double d2) {
        return Math.min(d, d2);
    }

    @dza
    @nxe(version = "1.1")
    public static final <T extends Comparable<? super T>> T maxOf(@dza T t, @dza T t2, @dza T t3) {
        t08.checkNotNullParameter(t, "a");
        t08.checkNotNullParameter(t2, tqh.r);
        t08.checkNotNullParameter(t3, "c");
        return (T) maxOf(t, maxOf(t2, t3));
    }

    @dza
    @nxe(version = "1.1")
    public static final <T extends Comparable<? super T>> T minOf(@dza T t, @dza T t2, @dza T t3) {
        t08.checkNotNullParameter(t, "a");
        t08.checkNotNullParameter(t2, tqh.r);
        t08.checkNotNullParameter(t3, "c");
        return (T) minOf(t, minOf(t2, t3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final byte maxOf(byte b, byte b2, byte b3) {
        return (byte) Math.max((int) b, Math.max((int) b2, (int) b3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final byte minOf(byte b, byte b2, byte b3) {
        return (byte) Math.min((int) b, Math.min((int) b2, (int) b3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final short maxOf(short s, short s2, short s3) {
        return (short) Math.max((int) s, Math.max((int) s2, (int) s3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final short minOf(short s, short s2, short s3) {
        return (short) Math.min((int) s, Math.min((int) s2, (int) s3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final int maxOf(int i, int i2, int i3) {
        return Math.max(i, Math.max(i2, i3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final int minOf(int i, int i2, int i3) {
        return Math.min(i, Math.min(i2, i3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final long maxOf(long j, long j2, long j3) {
        return Math.max(j, Math.max(j2, j3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final long minOf(long j, long j2, long j3) {
        return Math.min(j, Math.min(j2, j3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final float maxOf(float f, float f2, float f3) {
        return Math.max(f, Math.max(f2, f3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final float minOf(float f, float f2, float f3) {
        return Math.min(f, Math.min(f2, f3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final double maxOf(double d, double d2, double d3) {
        return Math.max(d, Math.max(d2, d3));
    }

    @bq7
    @nxe(version = "1.1")
    private static final double minOf(double d, double d2, double d3) {
        return Math.min(d, Math.min(d2, d3));
    }

    @dza
    @nxe(version = "1.4")
    public static final <T extends Comparable<? super T>> T maxOf(@dza T t, @dza T... tArr) {
        t08.checkNotNullParameter(t, "a");
        t08.checkNotNullParameter(tArr, "other");
        for (T t2 : tArr) {
            t = (T) maxOf(t, t2);
        }
        return t;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T extends Comparable<? super T>> T minOf(@dza T t, @dza T... tArr) {
        t08.checkNotNullParameter(t, "a");
        t08.checkNotNullParameter(tArr, "other");
        for (T t2 : tArr) {
            t = (T) minOf(t, t2);
        }
        return t;
    }

    @nxe(version = "1.4")
    public static final byte maxOf(byte b, @dza byte... bArr) {
        t08.checkNotNullParameter(bArr, "other");
        for (byte b2 : bArr) {
            b = (byte) Math.max((int) b, (int) b2);
        }
        return b;
    }

    @nxe(version = "1.4")
    public static final byte minOf(byte b, @dza byte... bArr) {
        t08.checkNotNullParameter(bArr, "other");
        for (byte b2 : bArr) {
            b = (byte) Math.min((int) b, (int) b2);
        }
        return b;
    }

    @nxe(version = "1.4")
    public static final short maxOf(short s, @dza short... sArr) {
        t08.checkNotNullParameter(sArr, "other");
        for (short s2 : sArr) {
            s = (short) Math.max((int) s, (int) s2);
        }
        return s;
    }

    @nxe(version = "1.4")
    public static final short minOf(short s, @dza short... sArr) {
        t08.checkNotNullParameter(sArr, "other");
        for (short s2 : sArr) {
            s = (short) Math.min((int) s, (int) s2);
        }
        return s;
    }

    @nxe(version = "1.4")
    public static final int maxOf(int i, @dza int... iArr) {
        t08.checkNotNullParameter(iArr, "other");
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    @nxe(version = "1.4")
    public static final int minOf(int i, @dza int... iArr) {
        t08.checkNotNullParameter(iArr, "other");
        for (int i2 : iArr) {
            i = Math.min(i, i2);
        }
        return i;
    }

    @nxe(version = "1.4")
    public static final long maxOf(long j, @dza long... jArr) {
        t08.checkNotNullParameter(jArr, "other");
        for (long j2 : jArr) {
            j = Math.max(j, j2);
        }
        return j;
    }

    @nxe(version = "1.4")
    public static final long minOf(long j, @dza long... jArr) {
        t08.checkNotNullParameter(jArr, "other");
        for (long j2 : jArr) {
            j = Math.min(j, j2);
        }
        return j;
    }

    @nxe(version = "1.4")
    public static float maxOf(float f, @dza float... fArr) {
        t08.checkNotNullParameter(fArr, "other");
        for (float f2 : fArr) {
            f = Math.max(f, f2);
        }
        return f;
    }

    @nxe(version = "1.4")
    public static float minOf(float f, @dza float... fArr) {
        t08.checkNotNullParameter(fArr, "other");
        for (float f2 : fArr) {
            f = Math.min(f, f2);
        }
        return f;
    }

    @nxe(version = "1.4")
    public static final double maxOf(double d, @dza double... dArr) {
        t08.checkNotNullParameter(dArr, "other");
        for (double d2 : dArr) {
            d = Math.max(d, d2);
        }
        return d;
    }

    @nxe(version = "1.4")
    public static final double minOf(double d, @dza double... dArr) {
        t08.checkNotNullParameter(dArr, "other");
        for (double d2 : dArr) {
            d = Math.min(d, d2);
        }
        return d;
    }
}
