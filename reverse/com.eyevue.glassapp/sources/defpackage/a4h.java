package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ip4
public final class a4h {
    public static final long a = 4294967295L;

    public enum a implements Comparator<int[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(int[] left, int[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                int i2 = left[i];
                int i3 = right[i];
                if (i2 != i3) {
                    return a4h.compare(i2, i3);
                }
            }
            return left.length - right.length;
        }
    }

    private a4h() {
    }

    public static int a(int value) {
        return value ^ Integer.MIN_VALUE;
    }

    public static int checkedCast(long value) {
        bqc.checkArgument((value >> 32) == 0, "out of range: %s", value);
        return (int) value;
    }

    public static int compare(int a2, int b) {
        return y08.compare(a(a2), a(b));
    }

    @vn1
    public static int decode(String stringValue) {
        w0c w0cVarA = w0c.a(stringValue);
        try {
            return parseUnsignedInt(w0cVarA.a, w0cVarA.b);
        } catch (NumberFormatException e) {
            NumberFormatException numberFormatException = new NumberFormatException("Error parsing value: " + stringValue);
            numberFormatException.initCause(e);
            throw numberFormatException;
        }
    }

    public static int divide(int dividend, int divisor) {
        return (int) (toLong(dividend) / toLong(divisor));
    }

    public static String join(String separator, int... array) {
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

    public static Comparator<int[]> lexicographicalComparator() {
        return a.INSTANCE;
    }

    public static int max(int... array) {
        bqc.checkArgument(array.length > 0);
        int iA = a(array[0]);
        for (int i = 1; i < array.length; i++) {
            int iA2 = a(array[i]);
            if (iA2 > iA) {
                iA = iA2;
            }
        }
        return a(iA);
    }

    public static int min(int... array) {
        bqc.checkArgument(array.length > 0);
        int iA = a(array[0]);
        for (int i = 1; i < array.length; i++) {
            int iA2 = a(array[i]);
            if (iA2 < iA) {
                iA = iA2;
            }
        }
        return a(iA);
    }

    @vn1
    public static int parseUnsignedInt(String s) {
        return parseUnsignedInt(s, 10);
    }

    public static int remainder(int dividend, int divisor) {
        return (int) (toLong(dividend) % toLong(divisor));
    }

    public static int saturatedCast(long value) {
        if (value <= 0) {
            return 0;
        }
        if (value >= 4294967296L) {
            return -1;
        }
        return (int) value;
    }

    public static void sort(int[] array) {
        bqc.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sortDescending(int[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static long toLong(int value) {
        return ((long) value) & 4294967295L;
    }

    public static String toString(int x) {
        return toString(x, 10);
    }

    @vn1
    public static int parseUnsignedInt(String string, int radix) {
        bqc.checkNotNull(string);
        long j = Long.parseLong(string, radix);
        if ((4294967295L & j) == j) {
            return (int) j;
        }
        throw new NumberFormatException("Input " + string + " in base " + radix + " is not in the range of an unsigned integer");
    }

    public static String toString(int x, int radix) {
        return Long.toString(((long) x) & 4294967295L, radix);
    }

    public static void sort(int[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = a(array[i]);
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = a(array[fromIndex]);
            fromIndex++;
        }
    }

    public static void sortDescending(int[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = Integer.MAX_VALUE ^ array[i];
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = array[fromIndex] ^ Integer.MAX_VALUE;
            fromIndex++;
        }
    }
}
