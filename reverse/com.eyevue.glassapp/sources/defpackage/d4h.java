package defpackage;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ip4
public final class d4h {
    public static final long a = -1;

    public enum a implements Comparator<long[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(long[] left, long[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                long j = left[i];
                long j2 = right[i];
                if (j != j2) {
                    return d4h.compare(j, j2);
                }
            }
            return left.length - right.length;
        }
    }

    public static final class b {
        public static final long[] a = new long[37];
        public static final int[] b = new int[37];
        public static final int[] c = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i = 2; i <= 36; i++) {
                long j = i;
                a[i] = d4h.divide(-1L, j);
                b[i] = (int) d4h.remainder(-1L, j);
                c[i] = bigInteger.toString(i).length() - 1;
            }
        }

        private b() {
        }

        public static boolean a(long current, int digit, int radix) {
            if (current < 0) {
                return true;
            }
            long j = a[radix];
            if (current < j) {
                return false;
            }
            return current > j || digit > b[radix];
        }
    }

    private d4h() {
    }

    public static int compare(long a2, long b2) {
        return z89.compare(flip(a2), flip(b2));
    }

    @vn1
    public static long decode(String stringValue) {
        w0c w0cVarA = w0c.a(stringValue);
        try {
            return parseUnsignedLong(w0cVarA.a, w0cVarA.b);
        } catch (NumberFormatException e) {
            NumberFormatException numberFormatException = new NumberFormatException("Error parsing value: " + stringValue);
            numberFormatException.initCause(e);
            throw numberFormatException;
        }
    }

    public static long divide(long dividend, long divisor) {
        if (divisor < 0) {
            return compare(dividend, divisor) < 0 ? 0L : 1L;
        }
        if (dividend >= 0) {
            return dividend / divisor;
        }
        long j = ((dividend >>> 1) / divisor) << 1;
        return j + ((long) (compare(dividend - (j * divisor), divisor) < 0 ? 0 : 1));
    }

    private static long flip(long a2) {
        return a2 ^ Long.MIN_VALUE;
    }

    public static String join(String separator, long... array) {
        bqc.checkNotNull(separator);
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(array.length * 5);
        sb.append(toString(array[0]));
        for (int i = 1; i < array.length; i++) {
            sb.append(separator);
            sb.append(toString(array[i]));
        }
        return sb.toString();
    }

    public static Comparator<long[]> lexicographicalComparator() {
        return a.INSTANCE;
    }

    public static long max(long... array) {
        bqc.checkArgument(array.length > 0);
        long jFlip = flip(array[0]);
        for (int i = 1; i < array.length; i++) {
            long jFlip2 = flip(array[i]);
            if (jFlip2 > jFlip) {
                jFlip = jFlip2;
            }
        }
        return flip(jFlip);
    }

    public static long min(long... array) {
        bqc.checkArgument(array.length > 0);
        long jFlip = flip(array[0]);
        for (int i = 1; i < array.length; i++) {
            long jFlip2 = flip(array[i]);
            if (jFlip2 < jFlip) {
                jFlip = jFlip2;
            }
        }
        return flip(jFlip);
    }

    @vn1
    public static long parseUnsignedLong(String string) {
        return parseUnsignedLong(string, 10);
    }

    public static long remainder(long dividend, long divisor) {
        if (divisor < 0) {
            return compare(dividend, divisor) < 0 ? dividend : dividend - divisor;
        }
        if (dividend >= 0) {
            return dividend % divisor;
        }
        long j = dividend - ((((dividend >>> 1) / divisor) << 1) * divisor);
        if (compare(j, divisor) < 0) {
            divisor = 0;
        }
        return j - divisor;
    }

    public static void sort(long[] array) {
        bqc.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sortDescending(long[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static String toString(long x) {
        return toString(x, 10);
    }

    @vn1
    public static long parseUnsignedLong(String string, int radix) {
        bqc.checkNotNull(string);
        if (string.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if (radix < 2 || radix > 36) {
            throw new NumberFormatException("illegal radix: " + radix);
        }
        int i = b.c[radix] - 1;
        long j = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            int iDigit = Character.digit(string.charAt(i2), radix);
            if (iDigit == -1) {
                throw new NumberFormatException(string);
            }
            if (i2 > i && b.a(j, iDigit, radix)) {
                throw new NumberFormatException("Too large for unsigned long: " + string);
            }
            j = (j * ((long) radix)) + ((long) iDigit);
        }
        return j;
    }

    public static String toString(long x, int radix) {
        bqc.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        if (x == 0) {
            return u33.l;
        }
        if (x > 0) {
            return Long.toString(x, radix);
        }
        int i = 64;
        char[] cArr = new char[64];
        int i2 = radix - 1;
        if ((radix & i2) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(radix);
            do {
                i--;
                cArr[i] = Character.forDigit(((int) x) & i2, radix);
                x >>>= iNumberOfTrailingZeros;
            } while (x != 0);
        } else {
            long jDivide = (radix & 1) == 0 ? (x >>> 1) / ((long) (radix >>> 1)) : divide(x, radix);
            long j = radix;
            int i3 = 63;
            cArr[63] = Character.forDigit((int) (x - (jDivide * j)), radix);
            while (jDivide > 0) {
                i3--;
                cArr[i3] = Character.forDigit((int) (jDivide % j), radix);
                jDivide /= j;
            }
            i = i3;
        }
        return new String(cArr, i, 64 - i);
    }

    public static void sort(long[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = flip(array[i]);
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = flip(array[fromIndex]);
            fromIndex++;
        }
    }

    public static void sortDescending(long[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = Long.MAX_VALUE ^ array[i];
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = array[fromIndex] ^ Long.MAX_VALUE;
            fromIndex++;
        }
    }
}
