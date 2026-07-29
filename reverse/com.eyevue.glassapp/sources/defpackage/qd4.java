package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
@g17
@up4
public final class qd4 {
    public static final long a = 4503599627370495L;
    public static final long b = 9218868437227405312L;
    public static final long c = Long.MIN_VALUE;
    public static final int d = 52;
    public static final int e = 1023;
    public static final long f = 4503599627370496L;

    @nkh
    public static final long g = 4607182418800017408L;

    private qd4() {
    }

    public static double a(BigInteger x) {
        BigInteger bigIntegerAbs = x.abs();
        int iBitLength = bigIntegerAbs.bitLength();
        int i = iBitLength - 1;
        if (i < 63) {
            return x.longValue();
        }
        if (i > 1023) {
            return ((double) x.signum()) * Double.POSITIVE_INFINITY;
        }
        int i2 = iBitLength - 54;
        long jLongValue = bigIntegerAbs.shiftRight(i2).longValue();
        long j = jLongValue >> 1;
        long j2 = a & j;
        if ((jLongValue & 1) != 0 && ((j & 1) != 0 || bigIntegerAbs.getLowestSetBit() < i2)) {
            j2++;
        }
        return Double.longBitsToDouble(((((long) (iBitLength + zn.b0)) << 52) + j2) | (((long) x.signum()) & Long.MIN_VALUE));
    }

    public static double b(double value) {
        bqc.checkArgument(!Double.isNaN(value));
        return Math.max(value, 0.0d);
    }

    public static long c(double d2) {
        bqc.checkArgument(d(d2), "not a normal value");
        int exponent = Math.getExponent(d2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2) & a;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | f;
    }

    public static boolean d(double d2) {
        return Math.getExponent(d2) <= 1023;
    }

    public static boolean e(double d2) {
        return Math.getExponent(d2) >= -1022;
    }

    public static double f(double d2) {
        return -Math.nextUp(-d2);
    }

    public static double g(double x) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(x) & a) | g);
    }
}
