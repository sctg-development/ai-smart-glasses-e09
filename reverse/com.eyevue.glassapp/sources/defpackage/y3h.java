package defpackage;

import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@ip4
public final class y3h {
    public static final byte a = -128;
    public static final byte b = -1;
    public static final int c = 255;

    @nkh
    public static class a {
        public static final String a = a.class.getName() + "$UnsafeComparator";
        public static final Comparator<byte[]> b = a();

        /* JADX INFO: renamed from: y3h$a$a, reason: collision with other inner class name */
        public enum EnumC0787a implements Comparator<byte[]> {
            INSTANCE;

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
            }

            @Override // java.util.Comparator
            public int compare(byte[] left, byte[] right) {
                int iMin = Math.min(left.length, right.length);
                for (int i = 0; i < iMin; i++) {
                    int iCompare = y3h.compare(left[i], right[i]);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                }
                return left.length - right.length;
            }
        }

        @nkh
        public enum b implements Comparator<byte[]> {
            INSTANCE;

            public static final boolean b = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
            public static final Unsafe c;
            public static final int d;

            /* JADX INFO: renamed from: y3h$a$b$a, reason: collision with other inner class name */
            public class C0788a implements PrivilegedExceptionAction<Unsafe> {
                @Override // java.security.PrivilegedExceptionAction
                public Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            }

            static {
                Unsafe unsafe = getUnsafe();
                c = unsafe;
                int iArrayBaseOffset = unsafe.arrayBaseOffset(byte[].class);
                d = iArrayBaseOffset;
                if (!"64".equals(System.getProperty("sun.arch.data.model")) || iArrayBaseOffset % 8 != 0 || unsafe.arrayIndexScale(byte[].class) != 1) {
                    throw new Error();
                }
            }

            private static Unsafe getUnsafe() {
                try {
                    try {
                        return Unsafe.getUnsafe();
                    } catch (PrivilegedActionException e2) {
                        throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
                    }
                } catch (SecurityException unused) {
                    return (Unsafe) AccessController.doPrivileged(new C0788a());
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }

            @Override // java.util.Comparator
            public int compare(byte[] left, byte[] right) {
                int iMin = Math.min(left.length, right.length);
                int i = iMin & (-8);
                int i2 = 0;
                while (i2 < i) {
                    Unsafe unsafe = c;
                    int i3 = d;
                    long j = i2;
                    long j2 = unsafe.getLong(left, ((long) i3) + j);
                    long j3 = unsafe.getLong(right, ((long) i3) + j);
                    if (j2 != j3) {
                        if (b) {
                            return Long.compareUnsigned(j2, j3);
                        }
                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j2 ^ j3) & (-8);
                        return ((int) ((j2 >>> iNumberOfTrailingZeros) & 255)) - ((int) ((j3 >>> iNumberOfTrailingZeros) & 255));
                    }
                    i2 += 8;
                }
                while (i2 < iMin) {
                    int iCompare = y3h.compare(left[i2], right[i2]);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    i2++;
                }
                return left.length - right.length;
            }
        }

        public static Comparator<byte[]> a() {
            try {
                Object[] enumConstants = Class.forName(a).getEnumConstants();
                Objects.requireNonNull(enumConstants);
                return (Comparator) enumConstants[0];
            } catch (Throwable unused) {
                return y3h.a();
            }
        }
    }

    private y3h() {
    }

    @nkh
    public static Comparator<byte[]> a() {
        return a.EnumC0787a.INSTANCE;
    }

    @vn1
    public static byte checkedCast(long value) {
        bqc.checkArgument((value >> 8) == 0, "out of range: %s", value);
        return (byte) value;
    }

    public static int compare(byte a2, byte b2) {
        return toInt(a2) - toInt(b2);
    }

    private static byte flip(byte b2) {
        return (byte) (b2 ^ 128);
    }

    public static String join(String separator, byte... array) {
        bqc.checkNotNull(separator);
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(array.length * (separator.length() + 3));
        sb.append(toInt(array[0]));
        for (int i = 1; i < array.length; i++) {
            sb.append(separator);
            sb.append(toString(array[i]));
        }
        return sb.toString();
    }

    public static Comparator<byte[]> lexicographicalComparator() {
        return a.b;
    }

    public static byte max(byte... array) {
        bqc.checkArgument(array.length > 0);
        int i = toInt(array[0]);
        for (int i2 = 1; i2 < array.length; i2++) {
            int i3 = toInt(array[i2]);
            if (i3 > i) {
                i = i3;
            }
        }
        return (byte) i;
    }

    public static byte min(byte... array) {
        bqc.checkArgument(array.length > 0);
        int i = toInt(array[0]);
        for (int i2 = 1; i2 < array.length; i2++) {
            int i3 = toInt(array[i2]);
            if (i3 < i) {
                i = i3;
            }
        }
        return (byte) i;
    }

    @vn1
    public static byte parseUnsignedByte(String string) {
        return parseUnsignedByte(string, 10);
    }

    public static byte saturatedCast(long value) {
        if (value > toInt((byte) -1)) {
            return (byte) -1;
        }
        if (value < 0) {
            return (byte) 0;
        }
        return (byte) value;
    }

    public static void sort(byte[] array) {
        bqc.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sortDescending(byte[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static int toInt(byte value) {
        return value & 255;
    }

    public static String toString(byte x) {
        return toString(x, 10);
    }

    @vn1
    public static byte parseUnsignedByte(String string, int radix) {
        int i = Integer.parseInt((String) bqc.checkNotNull(string), radix);
        if ((i >> 8) == 0) {
            return (byte) i;
        }
        throw new NumberFormatException("out of range: " + i);
    }

    public static String toString(byte x, int radix) {
        bqc.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        return Integer.toString(toInt(x), radix);
    }

    public static void sort(byte[] array, int fromIndex, int toIndex) {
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

    public static void sortDescending(byte[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = (byte) (array[i] ^ 127);
        }
        Arrays.sort(array, fromIndex, toIndex);
        while (fromIndex < toIndex) {
            array[fromIndex] = (byte) (array[fromIndex] ^ 127);
            fromIndex++;
        }
    }
}
