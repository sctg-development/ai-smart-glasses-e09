package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ip4
public final class z89 {
    public static final int a = 8;
    public static final long b = 4611686018427387904L;

    public static final class a {
        public static final byte[] a;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < 10; i++) {
                bArr[i + 48] = (byte) i;
            }
            for (int i2 = 0; i2 < 26; i2++) {
                byte b = (byte) (i2 + 10);
                bArr[i2 + 65] = b;
                bArr[i2 + 97] = b;
            }
            a = bArr;
        }

        private a() {
        }

        public static int a(char c) {
            if (c < 128) {
                return a[c];
            }
            return -1;
        }
    }

    public enum b implements Comparator<long[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Longs.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(long[] left, long[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                int iCompare = Long.compare(left[i], right[i]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }
    }

    @d17
    public static class c extends AbstractList<Long> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        public final long[] a;
        public final int b;
        public final int c;

        public c(long[] array) {
            this(array, 0, array.length);
        }

        public long[] a() {
            return Arrays.copyOfRange(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object target) {
            return (target instanceof Long) && z89.indexOf(this.a, ((Long) target).longValue(), this.b, this.c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tv1 Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof c)) {
                return super.equals(object);
            }
            c cVar = (c) object;
            int size = size();
            if (cVar.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.a[this.b + i] != cVar.a[cVar.b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode = 1;
            for (int i = this.b; i < this.c; i++) {
                iHashCode = (iHashCode * 31) + z89.hashCode(this.a[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tv1 Object target) {
            int iIndexOf;
            if (!(target instanceof Long) || (iIndexOf = z89.indexOf(this.a, ((Long) target).longValue(), this.b, this.c)) < 0) {
                return -1;
            }
            return iIndexOf - this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tv1 Object target) {
            int iLastIndexOf;
            if (!(target instanceof Long) || (iLastIndexOf = z89.lastIndexOf(this.a, ((Long) target).longValue(), this.b, this.c)) < 0) {
                return -1;
            }
            return iLastIndexOf - this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c - this.b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            long[] jArr = this.a;
            int i = this.b;
            return new c(jArr, fromIndex + i, i + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 10);
            sb.append(g2.k);
            sb.append(this.a[this.b]);
            int i = this.b;
            while (true) {
                i++;
                if (i >= this.c) {
                    sb.append(g2.l);
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.a[i]);
            }
        }

        public c(long[] array, int start, int end) {
            this.a = array;
            this.b = start;
            this.c = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int index) {
            bqc.checkElementIndex(index, size());
            return Long.valueOf(this.a[this.b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Long set(int index, Long element) {
            bqc.checkElementIndex(index, size());
            long[] jArr = this.a;
            int i = this.b;
            long j = jArr[i + index];
            jArr[i + index] = ((Long) bqc.checkNotNull(element)).longValue();
            return Long.valueOf(j);
        }
    }

    public static final class d extends rz2<String, Long> implements Serializable {
        public static final rz2<String, Long> c = new d();
        private static final long serialVersionUID = 1;

        private d() {
        }

        private Object readResolve() {
            return c;
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String d(Long value) {
            return value.toString();
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Long e(String value) {
            return Long.decode(value);
        }

        public String toString() {
            return "Longs.stringConverter()";
        }
    }

    private z89() {
    }

    public static List<Long> asList(long... backingArray) {
        return backingArray.length == 0 ? Collections.emptyList() : new c(backingArray);
    }

    private static int checkNoOverflow(long result) {
        int i = (int) result;
        bqc.checkArgument(result == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i;
    }

    @xp7(replacement = "Long.compare(a, b)")
    public static int compare(long a2, long b2) {
        return Long.compare(a2, b2);
    }

    public static long[] concat(long[]... arrays) {
        long length = 0;
        for (long[] jArr : arrays) {
            length += (long) jArr.length;
        }
        long[] jArr2 = new long[checkNoOverflow(length)];
        int length2 = 0;
        for (long[] jArr3 : arrays) {
            System.arraycopy(jArr3, 0, jArr2, length2, jArr3.length);
            length2 += jArr3.length;
        }
        return jArr2;
    }

    public static long constrainToRange(long value, long min, long max) {
        bqc.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return Math.min(Math.max(value, min), max);
    }

    public static boolean contains(long[] array, long target) {
        for (long j : array) {
            if (j == target) {
                return true;
            }
        }
        return false;
    }

    public static long[] ensureCapacity(long[] array, int minLength, int padding) {
        bqc.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        bqc.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    public static long fromByteArray(byte[] bytes) {
        bqc.checkArgument(bytes.length >= 8, "array too small: %s < %s", bytes.length, 8);
        return fromBytes(bytes[0], bytes[1], bytes[2], bytes[3], bytes[4], bytes[5], bytes[6], bytes[7]);
    }

    public static long fromBytes(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
        return ((((long) b2) & 255) << 48) | ((((long) b1) & 255) << 56) | ((((long) b3) & 255) << 40) | ((((long) b4) & 255) << 32) | ((((long) b5) & 255) << 24) | ((((long) b6) & 255) << 16) | ((((long) b7) & 255) << 8) | (((long) b8) & 255);
    }

    public static int hashCode(long value) {
        return (int) (value ^ (value >>> 32));
    }

    public static int indexOf(long[] array, long target) {
        return indexOf(array, target, 0, array.length);
    }

    public static String join(String separator, long... array) {
        bqc.checkNotNull(separator);
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(array.length * 10);
        sb.append(array[0]);
        for (int i = 1; i < array.length; i++) {
            sb.append(separator);
            sb.append(array[i]);
        }
        return sb.toString();
    }

    public static int lastIndexOf(long[] array, long target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    public static Comparator<long[]> lexicographicalComparator() {
        return b.INSTANCE;
    }

    public static long max(long... array) {
        bqc.checkArgument(array.length > 0);
        long j = array[0];
        for (int i = 1; i < array.length; i++) {
            long j2 = array[i];
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    public static long min(long... array) {
        bqc.checkArgument(array.length > 0);
        long j = array[0];
        for (int i = 1; i < array.length; i++) {
            long j2 = array[i];
            if (j2 < j) {
                j = j2;
            }
        }
        return j;
    }

    public static void reverse(long[] array) {
        bqc.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void rotate(long[] array, int distance) {
        rotate(array, distance, 0, array.length);
    }

    public static void sortDescending(long[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static rz2<String, Long> stringConverter() {
        return d.c;
    }

    public static long[] toArray(Collection<? extends Number> collection) {
        if (collection instanceof c) {
            return ((c) collection).a();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = ((Number) bqc.checkNotNull(array[i])).longValue();
        }
        return jArr;
    }

    public static byte[] toByteArray(long value) {
        byte[] bArr = new byte[8];
        for (int i = 7; i >= 0; i--) {
            bArr[i] = (byte) (255 & value);
            value >>= 8;
        }
        return bArr;
    }

    @tv1
    public static Long tryParse(String string) {
        return tryParse(string, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(long[] array, long target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(long[] array, long target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void rotate(long[] array, int distance, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        if (array.length <= 1) {
            return;
        }
        int i = toIndex - fromIndex;
        int i2 = (-distance) % i;
        if (i2 < 0) {
            i2 += i;
        }
        int i3 = i2 + fromIndex;
        if (i3 == fromIndex) {
            return;
        }
        reverse(array, fromIndex, i3);
        reverse(array, i3, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    @tv1
    public static Long tryParse(String string, int radix) {
        if (((String) bqc.checkNotNull(string)).isEmpty()) {
            return null;
        }
        if (radix < 2 || radix > 36) {
            throw new IllegalArgumentException("radix must be between MIN_RADIX and MAX_RADIX but was " + radix);
        }
        int i = string.charAt(0) == '-' ? 1 : 0;
        if (i == string.length()) {
            return null;
        }
        int i2 = i + 1;
        int iA = a.a(string.charAt(i));
        if (iA < 0 || iA >= radix) {
            return null;
        }
        long j = -iA;
        long j2 = radix;
        long j3 = Long.MIN_VALUE / j2;
        while (i2 < string.length()) {
            int i3 = i2 + 1;
            int iA2 = a.a(string.charAt(i2));
            if (iA2 < 0 || iA2 >= radix || j < j3) {
                return null;
            }
            long j4 = j * j2;
            long j5 = iA2;
            if (j4 < j5 - Long.MIN_VALUE) {
                return null;
            }
            j = j4 - j5;
            i2 = i3;
        }
        if (i != 0) {
            return Long.valueOf(j);
        }
        if (j == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(-j);
    }

    public static int indexOf(long[] array, long[] target) {
        bqc.checkNotNull(array, "array");
        bqc.checkNotNull(target, "target");
        if (target.length == 0) {
            return 0;
        }
        for (int i = 0; i < (array.length - target.length) + 1; i++) {
            for (int i2 = 0; i2 < target.length; i2++) {
                if (array[i + i2] != target[i2]) {
                }
            }
            return i;
        }
        return -1;
    }

    public static void reverse(long[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = toIndex - 1; fromIndex < i; i--) {
            long j = array[fromIndex];
            array[fromIndex] = array[i];
            array[i] = j;
            fromIndex++;
        }
    }

    public static void sortDescending(long[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }
}
