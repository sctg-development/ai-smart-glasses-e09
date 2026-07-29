package defpackage;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@up4
public final class ld4 {
    public static final double a = -2.147483648E9d;
    public static final double b = 2.147483647E9d;
    public static final double c = -9.223372036854776E18d;
    public static final double d = 9.223372036854776E18d;

    @nkh
    public static final int f = 170;
    public static final double e = Math.log(2.0d);

    @nkh
    public static final double[] g = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private ld4() {
    }

    @g17
    public static double a(double x, RoundingMode mode) {
        if (!qd4.d(x)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(isMathematicalInteger(x));
                return x;
            case 2:
                return (x >= 0.0d || isMathematicalInteger(x)) ? x : ((long) x) - 1;
            case 3:
                return (x <= 0.0d || isMathematicalInteger(x)) ? x : ((long) x) + 1;
            case 4:
                return x;
            case 5:
                if (isMathematicalInteger(x)) {
                    return x;
                }
                return ((long) x) + ((long) (x > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(x);
            case 7:
                double dRint = Math.rint(x);
                return Math.abs(x - dRint) == 0.5d ? x + Math.copySign(0.5d, x) : dRint;
            case 8:
                double dRint2 = Math.rint(x);
                return Math.abs(x - dRint2) == 0.5d ? x : dRint2;
            default:
                throw new AssertionError();
        }
    }

    @g17
    @vn1
    private static double checkFinite(double argument) {
        bqc.checkArgument(qd4.d(argument));
        return argument;
    }

    public static double factorial(int n) {
        gq9.e("n", n);
        if (n > 170) {
            return Double.POSITIVE_INFINITY;
        }
        double d2 = 1.0d;
        for (int i = (n & (-16)) + 1; i <= n; i++) {
            d2 *= (double) i;
        }
        return d2 * g[n >> 4];
    }

    public static int fuzzyCompare(double a2, double b2, double tolerance) {
        if (fuzzyEquals(a2, b2, tolerance)) {
            return 0;
        }
        if (a2 < b2) {
            return -1;
        }
        if (a2 > b2) {
            return 1;
        }
        return Boolean.compare(Double.isNaN(a2), Double.isNaN(b2));
    }

    public static boolean fuzzyEquals(double a2, double b2, double tolerance) {
        gq9.d("tolerance", tolerance);
        return Math.copySign(a2 - b2, 1.0d) <= tolerance || a2 == b2 || (Double.isNaN(a2) && Double.isNaN(b2));
    }

    @g17
    public static boolean isMathematicalInteger(double x) {
        return qd4.d(x) && (x == 0.0d || 52 - Long.numberOfTrailingZeros(qd4.c(x)) <= Math.getExponent(x));
    }

    @g17
    public static boolean isPowerOfTwo(double x) {
        if (x <= 0.0d || !qd4.d(x)) {
            return false;
        }
        long jC = qd4.c(x);
        return (jC & (jC - 1)) == 0;
    }

    public static double log2(double x) {
        return Math.log(x) / e;
    }

    @g17
    @Deprecated
    public static double mean(double... values) {
        bqc.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        double dCheckFinite = checkFinite(values[0]);
        long j = 1;
        for (int i = 1; i < values.length; i++) {
            checkFinite(values[i]);
            j++;
            dCheckFinite += (values[i] - dCheckFinite) / j;
        }
        return dCheckFinite;
    }

    @g17
    public static BigInteger roundToBigInteger(double x, RoundingMode mode) {
        double dA = a(x, mode);
        if (((-9.223372036854776E18d) - dA < 1.0d) && (dA < 9.223372036854776E18d)) {
            return BigInteger.valueOf((long) dA);
        }
        BigInteger bigIntegerShiftLeft = BigInteger.valueOf(qd4.c(dA)).shiftLeft(Math.getExponent(dA) - 52);
        return dA < 0.0d ? bigIntegerShiftLeft.negate() : bigIntegerShiftLeft;
    }

    @g17
    public static int roundToInt(double x, RoundingMode mode) {
        double dA = a(x, mode);
        gq9.a((dA > -2.147483649E9d) & (dA < 2.147483648E9d), x, mode);
        return (int) dA;
    }

    @g17
    public static long roundToLong(double x, RoundingMode mode) {
        double dA = a(x, mode);
        gq9.a(((-9.223372036854776E18d) - dA < 1.0d) & (dA < 9.223372036854776E18d), x, mode);
        return (long) dA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @g17
    public static int log2(double x, RoundingMode mode) {
        boolean zIsPowerOfTwo;
        boolean z = false;
        bqc.checkArgument(x > 0.0d && qd4.d(x), "x must be positive and finite");
        int exponent = Math.getExponent(x);
        if (!qd4.e(x)) {
            return log2(x * 4.503599627370496E15d, mode) - 52;
        }
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(isPowerOfTwo(x));
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z = !isPowerOfTwo(x);
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z = exponent < 0;
                zIsPowerOfTwo = isPowerOfTwo(x);
                z &= !zIsPowerOfTwo;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z = exponent >= 0;
                zIsPowerOfTwo = isPowerOfTwo(x);
                z &= !zIsPowerOfTwo;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dG = qd4.g(x);
                if (dG * dG > 2.0d) {
                    z = true;
                }
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }

    @Deprecated
    public static double mean(int... values) {
        bqc.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long j = 0;
        for (int i : values) {
            j += (long) i;
        }
        return j / ((double) values.length);
    }

    @Deprecated
    public static double mean(long... values) {
        bqc.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        double d2 = values[0];
        long j = 1;
        for (int i = 1; i < values.length; i++) {
            j++;
            d2 += (values[i] - d2) / j;
        }
        return d2;
    }

    @g17
    @Deprecated
    public static double mean(Iterable<? extends Number> values) {
        return mean(values.iterator());
    }

    @g17
    @Deprecated
    public static double mean(Iterator<? extends Number> values) {
        bqc.checkArgument(values.hasNext(), "Cannot take mean of 0 values");
        double dCheckFinite = checkFinite(values.next().doubleValue());
        long j = 1;
        while (values.hasNext()) {
            j++;
            dCheckFinite += (checkFinite(values.next().doubleValue()) - dCheckFinite) / j;
        }
        return dCheckFinite;
    }
}
