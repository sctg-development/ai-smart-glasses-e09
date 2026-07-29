package defpackage;

import java.math.RoundingMode;
import okhttp3.internal.connection.RealConnection;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@up4
public final class e89 {

    @nkh
    public static final long a = 4611686018427387904L;

    @nkh
    public static final long b = -5402926248376769404L;

    @nkh
    public static final long f = 3037000499L;
    public static final int j = -545925251;

    @nkh
    public static final byte[] c = {19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    @g17
    @nkh
    public static final long[] d = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, ij1.k, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    @g17
    @nkh
    public static final long[] e = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};
    public static final long[] g = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};
    public static final int[] h = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, MediaPlayer.Event.EndReached, qm2.o, cea.F, 143, 125, 111, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    @nkh
    public static final int[] i = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, 287, 214, cea.F, 139, 119, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};
    public static final long[][] k = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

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
                a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b {
        public static final b a = new a("SMALL", 0);
        public static final b b = new C0332b("LARGE", 1);
        public static final /* synthetic */ b[] c = $values();

        public final enum a extends b {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // e89.b
            public long a(long a, long b, long m) {
                return (a * b) % m;
            }

            @Override // e89.b
            public long b(long a, long m) {
                return (a * a) % m;
            }
        }

        /* JADX INFO: renamed from: e89$b$b, reason: collision with other inner class name */
        public final enum C0332b extends b {
            public C0332b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            private long plusMod(long a, long b, long m) {
                long j = a + b;
                return a >= m - b ? j - m : j;
            }

            private long times2ToThe32Mod(long a, long m) {
                int i = 32;
                do {
                    int iMin = Math.min(i, Long.numberOfLeadingZeros(a));
                    a = d4h.remainder(a << iMin, m);
                    i -= iMin;
                } while (i > 0);
                return a;
            }

            @Override // e89.b
            public long a(long a, long b, long m) {
                long j = a >>> 32;
                long j2 = b >>> 32;
                long j3 = a & 4294967295L;
                long j4 = b & 4294967295L;
                long jTimes2ToThe32Mod = times2ToThe32Mod(j * j2, m) + (j * j4);
                if (jTimes2ToThe32Mod < 0) {
                    jTimes2ToThe32Mod = d4h.remainder(jTimes2ToThe32Mod, m);
                }
                return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + (j2 * j3), m), d4h.remainder(j3 * j4, m), m);
            }

            @Override // e89.b
            public long b(long a, long m) {
                long j = a >>> 32;
                long j2 = a & 4294967295L;
                long jTimes2ToThe32Mod = times2ToThe32Mod(j * j, m);
                long jRemainder = j * j2 * 2;
                if (jRemainder < 0) {
                    jRemainder = d4h.remainder(jRemainder, m);
                }
                return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + jRemainder, m), d4h.remainder(j2 * j2, m), m);
            }
        }

        private static /* synthetic */ b[] $values() {
            return new b[]{a, b};
        }

        private b(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static boolean c(long base, long n) {
            return (n <= e89.f ? a : b).testWitness(base, n);
        }

        private long powMod(long a2, long p, long m) {
            long jA = 1;
            while (p != 0) {
                if ((p & 1) != 0) {
                    jA = a(jA, a2, m);
                }
                a2 = b(a2, m);
                p >>= 1;
            }
            return jA;
        }

        private boolean testWitness(long base, long n) {
            long j = n - 1;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
            long j2 = j >> iNumberOfTrailingZeros;
            long j3 = base % n;
            if (j3 == 0) {
                return true;
            }
            long jPowMod = powMod(j3, j2, n);
            if (jPowMod == 1) {
                return true;
            }
            int i = 0;
            while (jPowMod != j) {
                i++;
                if (i == iNumberOfTrailingZeros) {
                    return false;
                }
                jPowMod = b(jPowMod, n);
            }
            return true;
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) c.clone();
        }

        public abstract long a(long a2, long b2, long m);

        public abstract long b(long a2, long m);

        public /* synthetic */ b(String str, int i, a aVar) {
            this(str, i);
        }
    }

    private e89() {
    }

    public static boolean a(long x) {
        return ((long) ((int) x)) == x;
    }

    @nkh
    public static int b(long x, long y) {
        return (int) ((~(~(x - y))) >>> 63);
    }

    public static long binomial(int n, int k2) {
        gq9.e("n", n);
        gq9.e("k", k2);
        bqc.checkArgument(k2 <= n, "k (%s) > n (%s)", k2, n);
        if (k2 > (n >> 1)) {
            k2 = n - k2;
        }
        long jD = 1;
        if (k2 == 0) {
            return 1L;
        }
        if (k2 == 1) {
            return n;
        }
        long[] jArr = g;
        if (n < jArr.length) {
            return jArr[n] / (jArr[k2] * jArr[n - k2]);
        }
        int[] iArr = h;
        if (k2 >= iArr.length || n > iArr[k2]) {
            return Long.MAX_VALUE;
        }
        int[] iArr2 = i;
        if (k2 < iArr2.length && n <= iArr2[k2]) {
            int i2 = n - 1;
            long j2 = n;
            for (int i3 = 2; i3 <= k2; i3++) {
                j2 = (j2 * ((long) i2)) / ((long) i3);
                i2--;
            }
            return j2;
        }
        long j3 = n;
        int iLog2 = log2(j3, RoundingMode.CEILING);
        int i4 = n - 1;
        int i5 = iLog2;
        int i6 = 2;
        long j4 = j3;
        long j5 = 1;
        while (i6 <= k2) {
            i5 += iLog2;
            if (i5 < 63) {
                j4 *= (long) i4;
                j5 *= (long) i6;
            } else {
                jD = d(jD, j4, j5);
                j4 = i4;
                j5 = i6;
                i5 = iLog2;
            }
            i6++;
            i4--;
        }
        return d(jD, j4, j5);
    }

    @g17
    public static int c(long x) {
        byte b2 = c[Long.numberOfLeadingZeros(x)];
        return b2 - b(x, d[b2]);
    }

    public static long ceilingPowerOfTwo(long x) {
        gq9.i("x", x);
        if (x <= 4611686018427387904L) {
            return 1 << (-Long.numberOfLeadingZeros(x - 1));
        }
        throw new ArithmeticException("ceilingPowerOfTwo(" + x + ") is not representable as a long");
    }

    public static long checkedAdd(long a2, long b2) {
        long j2 = a2 + b2;
        gq9.c(((a2 ^ b2) < 0) | ((a2 ^ j2) >= 0), "checkedAdd", a2, b2);
        return j2;
    }

    public static long checkedMultiply(long a2, long b2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(a2) + Long.numberOfLeadingZeros(~a2) + Long.numberOfLeadingZeros(b2) + Long.numberOfLeadingZeros(~b2);
        if (iNumberOfLeadingZeros > 65) {
            return a2 * b2;
        }
        gq9.c(iNumberOfLeadingZeros >= 64, "checkedMultiply", a2, b2);
        gq9.c((a2 >= 0) | (b2 != Long.MIN_VALUE), "checkedMultiply", a2, b2);
        long j2 = a2 * b2;
        gq9.c(a2 == 0 || j2 / a2 == b2, "checkedMultiply", a2, b2);
        return j2;
    }

    @g17
    public static long checkedPow(long b2, int k2) {
        gq9.e("exponent", k2);
        long jCheckedMultiply = 1;
        if ((b2 >= -2) && (b2 <= 2)) {
            int i2 = (int) b2;
            if (i2 == -2) {
                gq9.c(k2 < 64, "checkedPow", b2, k2);
                return (k2 & 1) == 0 ? 1 << k2 : (-1) << k2;
            }
            if (i2 == -1) {
                return (k2 & 1) == 0 ? 1L : -1L;
            }
            if (i2 == 0) {
                return k2 == 0 ? 1L : 0L;
            }
            if (i2 == 1) {
                return 1L;
            }
            if (i2 != 2) {
                throw new AssertionError();
            }
            gq9.c(k2 < 63, "checkedPow", b2, k2);
            return 1 << k2;
        }
        long j2 = b2;
        int i3 = k2;
        while (i3 != 0) {
            if (i3 == 1) {
                return checkedMultiply(jCheckedMultiply, j2);
            }
            if ((i3 & 1) != 0) {
                jCheckedMultiply = checkedMultiply(jCheckedMultiply, j2);
            }
            long j3 = jCheckedMultiply;
            int i4 = i3 >> 1;
            if (i4 > 0) {
                gq9.c(-3037000499L <= j2 && j2 <= f, "checkedPow", j2, i4);
                j2 *= j2;
            }
            i3 = i4;
            jCheckedMultiply = j3;
        }
        return jCheckedMultiply;
    }

    @g17
    public static long checkedSubtract(long a2, long b2) {
        long j2 = a2 - b2;
        gq9.c(((a2 ^ b2) >= 0) | ((a2 ^ j2) >= 0), "checkedSubtract", a2, b2);
        return j2;
    }

    public static long d(long x, long numerator, long denominator) {
        if (x == 1) {
            return numerator / denominator;
        }
        long jGcd = gcd(x, denominator);
        return (x / jGcd) * (numerator / (denominator / jGcd));
    }

    @g17
    public static long divide(long p, long q, RoundingMode mode) {
        bqc.checkNotNull(mode);
        long j2 = p / q;
        long j3 = p - (q * j2);
        if (j3 == 0) {
            return j2;
        }
        int i2 = ((int) ((p ^ q) >> 63)) | 1;
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(j3 == 0);
                return j2;
            case 2:
                return j2;
            case 3:
                if (i2 >= 0) {
                    return j2;
                }
                break;
            case 4:
                break;
            case 5:
                if (i2 <= 0) {
                    return j2;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j3);
                long jAbs2 = jAbs - (Math.abs(q) - jAbs);
                if (jAbs2 == 0) {
                    if (mode != RoundingMode.HALF_UP && (mode != RoundingMode.HALF_EVEN || (1 & j2) == 0)) {
                        return j2;
                    }
                } else if (jAbs2 <= 0) {
                    return j2;
                }
            default:
                throw new AssertionError();
        }
        return j2 + ((long) i2);
    }

    @g17
    public static long factorial(int n) {
        gq9.e("n", n);
        long[] jArr = g;
        if (n < jArr.length) {
            return jArr[n];
        }
        return Long.MAX_VALUE;
    }

    public static long floorPowerOfTwo(long x) {
        gq9.i("x", x);
        return 1 << (63 - Long.numberOfLeadingZeros(x));
    }

    public static long gcd(long a2, long b2) {
        gq9.f("a", a2);
        gq9.f(tqh.r, b2);
        if (a2 == 0) {
            return b2;
        }
        if (b2 == 0) {
            return a2;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(a2);
        long jNumberOfTrailingZeros = a2 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(b2);
        long j2 = b2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j2) {
            long j3 = jNumberOfTrailingZeros - j2;
            long j4 = (j3 >> 63) & j3;
            long j5 = (j3 - j4) - j4;
            j2 += j4;
            jNumberOfTrailingZeros = j5 >> Long.numberOfTrailingZeros(j5);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static boolean isPowerOfTwo(long x) {
        return (x > 0) & ((x & (x - 1)) == 0);
    }

    @g17
    public static boolean isPrime(long n) {
        if (n < 2) {
            gq9.f("n", n);
            return false;
        }
        if (n < 66) {
            return ((722865708377213483 >> (((int) n) + (-2))) & 1) != 0;
        }
        if (((1 << ((int) (n % 30))) & j) != 0 || n % 7 == 0 || n % 11 == 0 || n % 13 == 0) {
            return false;
        }
        if (n < 289) {
            return true;
        }
        for (long[] jArr : k) {
            if (n <= jArr[0]) {
                for (int i2 = 1; i2 < jArr.length; i2++) {
                    if (!b.c(jArr[i2], n)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new AssertionError();
    }

    @g17
    public static int log10(long x, RoundingMode mode) {
        int iB;
        gq9.i("x", x);
        int iC = c(x);
        long j2 = d[iC];
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(x == j2);
            case 2:
            case 3:
                return iC;
            case 4:
            case 5:
                iB = b(j2, x);
                return iC + iB;
            case 6:
            case 7:
            case 8:
                iB = b(e[iC], x);
                return iC + iB;
            default:
                throw new AssertionError();
        }
    }

    public static int log2(long x, RoundingMode mode) {
        gq9.i("x", x);
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(isPowerOfTwo(x));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 64 - Long.numberOfLeadingZeros(x - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(x);
                return (63 - iNumberOfLeadingZeros) + b(b >>> iNumberOfLeadingZeros, x);
            default:
                throw new AssertionError("impossible");
        }
        return 63 - Long.numberOfLeadingZeros(x);
    }

    public static long mean(long x, long y) {
        return (x & y) + ((x ^ y) >> 1);
    }

    @g17
    public static int mod(long x, int m) {
        return (int) mod(x, m);
    }

    @g17
    public static long pow(long b2, int k2) {
        gq9.e("exponent", k2);
        if (-2 > b2 || b2 > 2) {
            long j2 = 1;
            while (k2 != 0) {
                if (k2 == 1) {
                    return j2 * b2;
                }
                j2 *= (k2 & 1) == 0 ? 1L : b2;
                b2 *= b2;
                k2 >>= 1;
            }
            return j2;
        }
        int i2 = (int) b2;
        if (i2 == -2) {
            if (k2 < 64) {
                return (k2 & 1) == 0 ? 1 << k2 : -(1 << k2);
            }
            return 0L;
        }
        if (i2 == -1) {
            return (k2 & 1) == 0 ? 1L : -1L;
        }
        if (i2 == 0) {
            return k2 == 0 ? 1L : 0L;
        }
        if (i2 == 1) {
            return 1L;
        }
        if (i2 != 2) {
            throw new AssertionError();
        }
        if (k2 < 64) {
            return 1 << k2;
        }
        return 0L;
    }

    @g17
    public static double roundToDouble(long x, RoundingMode mode) {
        double dNextUp;
        long jCeil;
        double d2 = x;
        long jFloor = (long) d2;
        int iCompare = jFloor == Long.MAX_VALUE ? -1 : Long.compare(x, jFloor);
        int[] iArr = a.a;
        switch (iArr[mode.ordinal()]) {
            case 1:
                gq9.k(iCompare == 0);
                return d2;
            case 2:
                if (x >= 0) {
                    return iCompare >= 0 ? d2 : qd4.f(d2);
                }
                return iCompare <= 0 ? d2 : Math.nextUp(d2);
            case 3:
                return iCompare >= 0 ? d2 : qd4.f(d2);
            case 4:
                if (x >= 0) {
                    return iCompare <= 0 ? d2 : Math.nextUp(d2);
                }
                return iCompare >= 0 ? d2 : qd4.f(d2);
            case 5:
                return iCompare <= 0 ? d2 : Math.nextUp(d2);
            case 6:
            case 7:
            case 8:
                if (iCompare >= 0) {
                    dNextUp = Math.nextUp(d2);
                    jCeil = (long) Math.ceil(dNextUp);
                } else {
                    double dF = qd4.f(d2);
                    jFloor = (long) Math.floor(dF);
                    dNextUp = d2;
                    d2 = dF;
                    jCeil = jFloor;
                }
                long j2 = x - jFloor;
                long j3 = jCeil - x;
                if (jCeil == Long.MAX_VALUE) {
                    j3++;
                }
                int iCompare2 = Long.compare(j2, j3);
                if (iCompare2 < 0) {
                    return d2;
                }
                if (iCompare2 > 0) {
                    return dNextUp;
                }
                int i2 = iArr[mode.ordinal()];
                if (i2 == 6) {
                    return x >= 0 ? d2 : dNextUp;
                }
                if (i2 == 7) {
                    return x >= 0 ? dNextUp : d2;
                }
                if (i2 == 8) {
                    return (qd4.c(d2) & 1) == 0 ? d2 : dNextUp;
                }
                throw new AssertionError("impossible");
            default:
                throw new AssertionError("impossible");
        }
    }

    public static long saturatedAdd(long a2, long b2) {
        long j2 = a2 + b2;
        return (((b2 ^ a2) > 0L ? 1 : ((b2 ^ a2) == 0L ? 0 : -1)) < 0) | ((a2 ^ j2) >= 0) ? j2 : ((j2 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    public static long saturatedMultiply(long a2, long b2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(a2) + Long.numberOfLeadingZeros(~a2) + Long.numberOfLeadingZeros(b2) + Long.numberOfLeadingZeros(~b2);
        if (iNumberOfLeadingZeros > 65) {
            return a2 * b2;
        }
        long j2 = ((a2 ^ b2) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((b2 == Long.MIN_VALUE) & (a2 < 0))) {
            return j2;
        }
        long j3 = a2 * b2;
        return (a2 == 0 || j3 / a2 == b2) ? j3 : j2;
    }

    public static long saturatedPow(long b2, int k2) {
        gq9.e("exponent", k2);
        long jSaturatedMultiply = 1;
        if (!(b2 >= -2) || !(b2 <= 2)) {
            long j2 = ((b2 >>> 63) & ((long) (k2 & 1))) + Long.MAX_VALUE;
            while (k2 != 0) {
                if (k2 == 1) {
                    return saturatedMultiply(jSaturatedMultiply, b2);
                }
                if ((k2 & 1) != 0) {
                    jSaturatedMultiply = saturatedMultiply(jSaturatedMultiply, b2);
                }
                k2 >>= 1;
                if (k2 > 0) {
                    if ((-3037000499L > b2) || (b2 > f)) {
                        return j2;
                    }
                    b2 *= b2;
                }
            }
            return jSaturatedMultiply;
        }
        int i2 = (int) b2;
        if (i2 == -2) {
            if (k2 >= 64) {
                return ((long) (k2 & 1)) + Long.MAX_VALUE;
            }
            return (k2 & 1) == 0 ? 1 << k2 : (-1) << k2;
        }
        if (i2 == -1) {
            return (k2 & 1) == 0 ? 1L : -1L;
        }
        if (i2 == 0) {
            return k2 == 0 ? 1L : 0L;
        }
        if (i2 == 1) {
            return 1L;
        }
        if (i2 != 2) {
            throw new AssertionError();
        }
        if (k2 >= 63) {
            return Long.MAX_VALUE;
        }
        return 1 << k2;
    }

    public static long saturatedSubtract(long a2, long b2) {
        long j2 = a2 - b2;
        return (((b2 ^ a2) > 0L ? 1 : ((b2 ^ a2) == 0L ? 0 : -1)) >= 0) | ((a2 ^ j2) >= 0) ? j2 : ((j2 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    @g17
    public static long sqrt(long j2, RoundingMode roundingMode) {
        gq9.f("x", j2);
        if (a(j2)) {
            return cu7.sqrt((int) j2, roundingMode);
        }
        long jSqrt = (long) Math.sqrt(j2);
        long j3 = jSqrt * jSqrt;
        switch (a.a[roundingMode.ordinal()]) {
            case 1:
                gq9.k(j3 == j2);
                return jSqrt;
            case 2:
            case 3:
                return j2 < j3 ? jSqrt - 1 : jSqrt;
            case 4:
            case 5:
                return j2 > j3 ? jSqrt + 1 : jSqrt;
            case 6:
            case 7:
            case 8:
                long j4 = jSqrt - ((long) (j2 < j3 ? 1 : 0));
                return j4 + ((long) b((j4 * j4) + j4, j2));
            default:
                throw new AssertionError();
        }
    }

    @g17
    public static long mod(long x, long m) {
        if (m <= 0) {
            throw new ArithmeticException("Modulus must be positive");
        }
        long j2 = x % m;
        return j2 >= 0 ? j2 : j2 + m;
    }
}
