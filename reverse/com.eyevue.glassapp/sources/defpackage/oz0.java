package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@up4
public final class oz0 {

    @nkh
    public static final int a = 256;

    @nkh
    public static final BigInteger b = new BigInteger("16a09e667f3bcc908b2fb1366ea957d3e3adec17512775099da2f590b0667322a", 16);
    public static final double c = Math.log(10.0d);
    public static final double d = Math.log(2.0d);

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

    @g17
    public static class b extends rdg<BigInteger> {
        public static final b a = new b();

        private b() {
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public BigInteger a(BigInteger a2, BigInteger b) {
            return a2.subtract(b);
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public double c(BigInteger bigInteger) {
            return qd4.a(bigInteger);
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int d(BigInteger bigInteger) {
            return bigInteger.signum();
        }

        @Override // defpackage.rdg
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BigInteger e(double d, RoundingMode mode) {
            return ld4.roundToBigInteger(d, mode);
        }
    }

    private oz0() {
    }

    @g17
    public static boolean a(BigInteger x) {
        return x.bitLength() <= 63;
    }

    public static BigInteger b(List<BigInteger> nums) {
        return c(nums, 0, nums.size());
    }

    public static BigInteger binomial(int n, int k) {
        gq9.e("n", n);
        gq9.e("k", k);
        int i = 1;
        bqc.checkArgument(k <= n, "k (%s) > n (%s)", k, n);
        if (k > (n >> 1)) {
            k = n - k;
        }
        int[] iArr = e89.h;
        if (k < iArr.length && n <= iArr[k]) {
            return BigInteger.valueOf(e89.binomial(n, k));
        }
        BigInteger bigIntegerDivide = BigInteger.ONE;
        long j = n;
        int iLog2 = e89.log2(j, RoundingMode.CEILING);
        long j2 = 1;
        while (true) {
            int i2 = iLog2;
            while (i < k) {
                int i3 = n - i;
                i++;
                i2 += iLog2;
                if (i2 >= 63) {
                    bigIntegerDivide = bigIntegerDivide.multiply(BigInteger.valueOf(j)).divide(BigInteger.valueOf(j2));
                    j = i3;
                    j2 = i;
                } else {
                    j *= (long) i3;
                    j2 *= (long) i;
                }
            }
            return bigIntegerDivide.multiply(BigInteger.valueOf(j)).divide(BigInteger.valueOf(j2));
        }
    }

    public static BigInteger c(List<BigInteger> nums, int start, int end) {
        int i = end - start;
        if (i == 0) {
            return BigInteger.ONE;
        }
        if (i == 1) {
            return nums.get(start);
        }
        if (i == 2) {
            return nums.get(start).multiply(nums.get(start + 1));
        }
        if (i == 3) {
            return nums.get(start).multiply(nums.get(start + 1)).multiply(nums.get(start + 2));
        }
        int i2 = (end + start) >>> 1;
        return c(nums, start, i2).multiply(c(nums, i2, end));
    }

    public static BigInteger ceilingPowerOfTwo(BigInteger x) {
        return BigInteger.ZERO.setBit(log2(x, RoundingMode.CEILING));
    }

    @g17
    public static BigInteger divide(BigInteger p, BigInteger q, RoundingMode mode) {
        return new BigDecimal(p).divide(new BigDecimal(q), 0, mode).toBigIntegerExact();
    }

    public static BigInteger factorial(int n) {
        gq9.e("n", n);
        long[] jArr = e89.g;
        if (n < jArr.length) {
            return BigInteger.valueOf(jArr[n]);
        }
        RoundingMode roundingMode = RoundingMode.CEILING;
        ArrayList arrayList = new ArrayList(cu7.divide(cu7.log2(n, roundingMode) * n, 64, roundingMode));
        int length = jArr.length;
        long j = jArr[length - 1];
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long j2 = j >> iNumberOfTrailingZeros;
        RoundingMode roundingMode2 = RoundingMode.FLOOR;
        int iLog2 = e89.log2(j2, roundingMode2) + 1;
        long j3 = length;
        int iLog3 = e89.log2(j3, roundingMode2);
        int i = iLog3 + 1;
        int i2 = 1 << iLog3;
        while (j3 <= n) {
            if ((j3 & ((long) i2)) != 0) {
                i2 <<= 1;
                i++;
            }
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j3);
            long j4 = j3 >> iNumberOfTrailingZeros2;
            iNumberOfTrailingZeros += iNumberOfTrailingZeros2;
            if ((i - iNumberOfTrailingZeros2) + iLog2 >= 64) {
                arrayList.add(BigInteger.valueOf(j2));
                j2 = 1;
            }
            j2 *= j4;
            iLog2 = e89.log2(j2, RoundingMode.FLOOR) + 1;
            j3++;
        }
        if (j2 > 1) {
            arrayList.add(BigInteger.valueOf(j2));
        }
        return b(arrayList).shiftLeft(iNumberOfTrailingZeros);
    }

    public static BigInteger floorPowerOfTwo(BigInteger x) {
        return BigInteger.ZERO.setBit(log2(x, RoundingMode.FLOOR));
    }

    public static boolean isPowerOfTwo(BigInteger x) {
        bqc.checkNotNull(x);
        return x.signum() > 0 && x.getLowestSetBit() == x.bitLength() - 1;
    }

    @g17
    public static int log10(BigInteger x, RoundingMode mode) {
        int iCompareTo;
        gq9.j("x", x);
        if (a(x)) {
            return e89.log10(x.longValue(), mode);
        }
        int iLog2 = (int) ((((double) log2(x, RoundingMode.FLOOR)) * d) / c);
        BigInteger bigInteger = BigInteger.TEN;
        BigInteger bigIntegerPow = bigInteger.pow(iLog2);
        int iCompareTo2 = bigIntegerPow.compareTo(x);
        if (iCompareTo2 > 0) {
            do {
                iLog2--;
                bigIntegerPow = bigIntegerPow.divide(BigInteger.TEN);
                iCompareTo = bigIntegerPow.compareTo(x);
            } while (iCompareTo > 0);
        } else {
            BigInteger bigIntegerMultiply = bigInteger.multiply(bigIntegerPow);
            int i = iCompareTo2;
            int iCompareTo3 = bigIntegerMultiply.compareTo(x);
            while (iCompareTo3 <= 0) {
                iLog2++;
                BigInteger bigIntegerMultiply2 = BigInteger.TEN.multiply(bigIntegerMultiply);
                int iCompareTo4 = bigIntegerMultiply2.compareTo(x);
                bigIntegerPow = bigIntegerMultiply;
                bigIntegerMultiply = bigIntegerMultiply2;
                i = iCompareTo3;
                iCompareTo3 = iCompareTo4;
            }
            iCompareTo = i;
        }
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(iCompareTo == 0);
            case 2:
            case 3:
                return iLog2;
            case 4:
            case 5:
                return bigIntegerPow.equals(x) ? iLog2 : iLog2 + 1;
            case 6:
            case 7:
            case 8:
                return x.pow(2).compareTo(bigIntegerPow.pow(2).multiply(BigInteger.TEN)) <= 0 ? iLog2 : iLog2 + 1;
            default:
                throw new AssertionError();
        }
    }

    public static int log2(BigInteger x, RoundingMode mode) {
        gq9.j("x", (BigInteger) bqc.checkNotNull(x));
        int iBitLength = x.bitLength();
        int i = iBitLength - 1;
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(isPowerOfTwo(x));
            case 2:
            case 3:
                return i;
            case 4:
            case 5:
                return isPowerOfTwo(x) ? i : iBitLength;
            case 6:
            case 7:
            case 8:
                if (i < 256) {
                    return x.compareTo(b.shiftRight(256 - i)) <= 0 ? i : iBitLength;
                }
                return x.pow(2).bitLength() + (-1) < (i * 2) + 1 ? i : iBitLength;
            default:
                throw new AssertionError();
        }
    }

    @g17
    public static double roundToDouble(BigInteger x, RoundingMode mode) {
        return b.a.b(x, mode);
    }

    @g17
    public static BigInteger sqrt(BigInteger x, RoundingMode mode) {
        gq9.g("x", x);
        if (a(x)) {
            return BigInteger.valueOf(e89.sqrt(x.longValue(), mode));
        }
        BigInteger bigIntegerSqrtFloor = sqrtFloor(x);
        switch (a.a[mode.ordinal()]) {
            case 1:
                gq9.k(bigIntegerSqrtFloor.pow(2).equals(x));
            case 2:
            case 3:
                return bigIntegerSqrtFloor;
            case 4:
            case 5:
                int iIntValue = bigIntegerSqrtFloor.intValue();
                return (iIntValue * iIntValue == x.intValue() && bigIntegerSqrtFloor.pow(2).equals(x)) ? bigIntegerSqrtFloor : bigIntegerSqrtFloor.add(BigInteger.ONE);
            case 6:
            case 7:
            case 8:
                return bigIntegerSqrtFloor.pow(2).add(bigIntegerSqrtFloor).compareTo(x) >= 0 ? bigIntegerSqrtFloor : bigIntegerSqrtFloor.add(BigInteger.ONE);
            default:
                throw new AssertionError();
        }
    }

    @g17
    private static BigInteger sqrtApproxWithDoubles(BigInteger x) {
        return ld4.roundToBigInteger(Math.sqrt(qd4.a(x)), RoundingMode.HALF_EVEN);
    }

    @g17
    private static BigInteger sqrtFloor(BigInteger x) {
        BigInteger bigIntegerShiftLeft;
        int iLog2 = log2(x, RoundingMode.FLOOR);
        if (iLog2 < 1023) {
            bigIntegerShiftLeft = sqrtApproxWithDoubles(x);
        } else {
            int i = (iLog2 - 52) & (-2);
            bigIntegerShiftLeft = sqrtApproxWithDoubles(x.shiftRight(i)).shiftLeft(i >> 1);
        }
        BigInteger bigIntegerShiftRight = bigIntegerShiftLeft.add(x.divide(bigIntegerShiftLeft)).shiftRight(1);
        if (bigIntegerShiftLeft.equals(bigIntegerShiftRight)) {
            return bigIntegerShiftLeft;
        }
        while (true) {
            BigInteger bigIntegerShiftRight2 = bigIntegerShiftRight.add(x.divide(bigIntegerShiftRight)).shiftRight(1);
            if (bigIntegerShiftRight2.compareTo(bigIntegerShiftRight) >= 0) {
                return bigIntegerShiftRight;
            }
            bigIntegerShiftRight = bigIntegerShiftRight2;
        }
    }
}
