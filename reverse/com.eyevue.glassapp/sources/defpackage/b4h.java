package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "UnsignedKt")
public final class b4h {
    @o1d
    public static final int doubleToUInt(double d) {
        if (Double.isNaN(d) || d <= uintToDouble(0)) {
            return 0;
        }
        if (d >= uintToDouble(-1)) {
            return -1;
        }
        return d <= 2.147483647E9d ? qxg.m4029constructorimpl((int) d) : qxg.m4029constructorimpl(qxg.m4029constructorimpl((int) (d - ((double) Integer.MAX_VALUE))) + qxg.m4029constructorimpl(Integer.MAX_VALUE));
    }

    @o1d
    public static final long doubleToULong(double d) {
        if (Double.isNaN(d) || d <= ulongToDouble(0L)) {
            return 0L;
        }
        if (d >= ulongToDouble(-1L)) {
            return -1L;
        }
        return d < 9.223372036854776E18d ? iyg.m2347constructorimpl((long) d) : iyg.m2347constructorimpl(iyg.m2347constructorimpl((long) (d - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    @bq7
    @o1d
    private static final int floatToUInt(float f) {
        return doubleToUInt(f);
    }

    @bq7
    @o1d
    private static final long floatToULong(float f) {
        return doubleToULong(f);
    }

    @o1d
    public static final int uintCompare(int i, int i2) {
        return t08.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    @o1d
    /* JADX INFO: renamed from: uintDivide-J1ME1BU, reason: not valid java name */
    public static final int m868uintDivideJ1ME1BU(int i, int i2) {
        return qxg.m4029constructorimpl((int) ((((long) i) & 4294967295L) / (((long) i2) & 4294967295L)));
    }

    @o1d
    /* JADX INFO: renamed from: uintRemainder-J1ME1BU, reason: not valid java name */
    public static final int m869uintRemainderJ1ME1BU(int i, int i2) {
        return qxg.m4029constructorimpl((int) ((((long) i) & 4294967295L) % (((long) i2) & 4294967295L)));
    }

    @o1d
    public static final double uintToDouble(int i) {
        return ((double) (Integer.MAX_VALUE & i)) + (((double) ((i >>> 31) << 30)) * ((double) 2));
    }

    @bq7
    @o1d
    private static final float uintToFloat(int i) {
        return (float) uintToDouble(i);
    }

    @bq7
    @o1d
    private static final long uintToLong(int i) {
        return ((long) i) & 4294967295L;
    }

    @bq7
    private static final String uintToString(int i) {
        return String.valueOf(((long) i) & 4294967295L);
    }

    @bq7
    @o1d
    private static final long uintToULong(int i) {
        return iyg.m2347constructorimpl(((long) i) & 4294967295L);
    }

    @o1d
    public static final int ulongCompare(long j, long j2) {
        return t08.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    @o1d
    /* JADX INFO: renamed from: ulongDivide-eb3DHEI, reason: not valid java name */
    public static final long m870ulongDivideeb3DHEI(long j, long j2) {
        if (j2 < 0) {
            return Long.compareUnsigned(j, j2) < 0 ? iyg.m2347constructorimpl(0L) : iyg.m2347constructorimpl(1L);
        }
        if (j >= 0) {
            return iyg.m2347constructorimpl(j / j2);
        }
        long j3 = ((j >>> 1) / j2) << 1;
        return iyg.m2347constructorimpl(j3 + ((long) (Long.compareUnsigned(iyg.m2347constructorimpl(j - (j3 * j2)), iyg.m2347constructorimpl(j2)) < 0 ? 0 : 1)));
    }

    @o1d
    /* JADX INFO: renamed from: ulongRemainder-eb3DHEI, reason: not valid java name */
    public static final long m871ulongRemaindereb3DHEI(long j, long j2) {
        if (j2 < 0) {
            return Long.compareUnsigned(j, j2) < 0 ? j : iyg.m2347constructorimpl(j - j2);
        }
        if (j >= 0) {
            return iyg.m2347constructorimpl(j % j2);
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (Long.compareUnsigned(iyg.m2347constructorimpl(j3), iyg.m2347constructorimpl(j2)) < 0) {
            j2 = 0;
        }
        return iyg.m2347constructorimpl(j3 - j2);
    }

    @o1d
    public static final double ulongToDouble(long j) {
        return ((j >>> 11) * ((double) 2048)) + (j & 2047);
    }

    @bq7
    @o1d
    private static final float ulongToFloat(long j) {
        return (float) ulongToDouble(j);
    }

    @bq7
    private static final String ulongToString(long j) {
        return ulongToString(j, 10);
    }

    @bq7
    private static final String uintToString(int i, int i2) {
        return ulongToString(((long) i) & 4294967295L, i2);
    }

    @dza
    public static final String ulongToString(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, pu1.checkRadix(i));
            t08.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j4, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
