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
@d17(emulated = true)
@ip4
public final class y08 extends z08 {
    public static final int a = 4;
    public static final int b = 1073741824;

    @d17
    public static class a extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        public final int[] a;
        public final int b;
        public final int c;

        public a(int[] array) {
            this(array, 0, array.length);
        }

        public int[] a() {
            return Arrays.copyOfRange(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object target) {
            return (target instanceof Integer) && y08.indexOf(this.a, ((Integer) target).intValue(), this.b, this.c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tv1 Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof a)) {
                return super.equals(object);
            }
            a aVar = (a) object;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.a[this.b + i] != aVar.a[aVar.b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode = 1;
            for (int i = this.b; i < this.c; i++) {
                iHashCode = (iHashCode * 31) + y08.hashCode(this.a[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tv1 Object target) {
            int iIndexOf;
            if (!(target instanceof Integer) || (iIndexOf = y08.indexOf(this.a, ((Integer) target).intValue(), this.b, this.c)) < 0) {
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
            if (!(target instanceof Integer) || (iLastIndexOf = y08.lastIndexOf(this.a, ((Integer) target).intValue(), this.b, this.c)) < 0) {
                return -1;
            }
            return iLastIndexOf - this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c - this.b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            int[] iArr = this.a;
            int i = this.b;
            return new a(iArr, fromIndex + i, i + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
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

        public a(int[] array, int start, int end) {
            this.a = array;
            this.b = start;
            this.c = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int index) {
            bqc.checkElementIndex(index, size());
            return Integer.valueOf(this.a[this.b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer set(int index, Integer element) {
            bqc.checkElementIndex(index, size());
            int[] iArr = this.a;
            int i = this.b;
            int i2 = iArr[i + index];
            iArr[i + index] = ((Integer) bqc.checkNotNull(element)).intValue();
            return Integer.valueOf(i2);
        }
    }

    public static final class b extends rz2<String, Integer> implements Serializable {
        public static final rz2<String, Integer> c = new b();
        private static final long serialVersionUID = 1;

        private b() {
        }

        private Object readResolve() {
            return c;
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String d(Integer value) {
            return value.toString();
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer e(String value) {
            return Integer.decode(value);
        }

        public String toString() {
            return "Ints.stringConverter()";
        }
    }

    public enum c implements Comparator<int[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Ints.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(int[] left, int[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                int iCompare = Integer.compare(left[i], right[i]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }
    }

    private y08() {
    }

    public static List<Integer> asList(int... backingArray) {
        return backingArray.length == 0 ? Collections.emptyList() : new a(backingArray);
    }

    private static int checkNoOverflow(long result) {
        int i = (int) result;
        bqc.checkArgument(result == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i;
    }

    public static int checkedCast(long value) {
        int i = (int) value;
        bqc.checkArgument(((long) i) == value, "Out of range: %s", value);
        return i;
    }

    @xp7(replacement = "Integer.compare(a, b)")
    public static int compare(int a2, int b2) {
        return Integer.compare(a2, b2);
    }

    public static int[] concat(int[]... arrays) {
        long length = 0;
        for (int[] iArr : arrays) {
            length += (long) iArr.length;
        }
        int[] iArr2 = new int[checkNoOverflow(length)];
        int length2 = 0;
        for (int[] iArr3 : arrays) {
            System.arraycopy(iArr3, 0, iArr2, length2, iArr3.length);
            length2 += iArr3.length;
        }
        return iArr2;
    }

    public static int constrainToRange(int value, int min, int max) {
        bqc.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return Math.min(Math.max(value, min), max);
    }

    public static boolean contains(int[] array, int target) {
        for (int i : array) {
            if (i == target) {
                return true;
            }
        }
        return false;
    }

    public static int[] ensureCapacity(int[] array, int minLength, int padding) {
        bqc.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        bqc.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    public static int fromByteArray(byte[] bytes) {
        bqc.checkArgument(bytes.length >= 4, "array too small: %s < %s", bytes.length, 4);
        return fromBytes(bytes[0], bytes[1], bytes[2], bytes[3]);
    }

    public static int fromBytes(byte b1, byte b2, byte b3, byte b4) {
        return (b1 << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    public static int hashCode(int value) {
        return value;
    }

    public static int indexOf(int[] array, int target) {
        return indexOf(array, target, 0, array.length);
    }

    public static String join(String separator, int... array) {
        bqc.checkNotNull(separator);
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(array.length * 5);
        sb.append(array[0]);
        for (int i = 1; i < array.length; i++) {
            sb.append(separator);
            sb.append(array[i]);
        }
        return sb.toString();
    }

    public static int lastIndexOf(int[] array, int target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    public static Comparator<int[]> lexicographicalComparator() {
        return c.INSTANCE;
    }

    @g17("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static int max(int... array) {
        bqc.checkArgument(array.length > 0);
        int i = array[0];
        for (int i2 = 1; i2 < array.length; i2++) {
            int i3 = array[i2];
            if (i3 > i) {
                i = i3;
            }
        }
        return i;
    }

    @g17("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static int min(int... array) {
        bqc.checkArgument(array.length > 0);
        int i = array[0];
        for (int i2 = 1; i2 < array.length; i2++) {
            int i3 = array[i2];
            if (i3 < i) {
                i = i3;
            }
        }
        return i;
    }

    public static void reverse(int[] array) {
        bqc.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void rotate(int[] array, int distance) {
        rotate(array, distance, 0, array.length);
    }

    public static int saturatedCast(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }

    public static void sortDescending(int[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static rz2<String, Integer> stringConverter() {
        return b.c;
    }

    public static int[] toArray(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).a();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ((Number) bqc.checkNotNull(array[i])).intValue();
        }
        return iArr;
    }

    public static byte[] toByteArray(int value) {
        return new byte[]{(byte) (value >> 24), (byte) (value >> 16), (byte) (value >> 8), (byte) value};
    }

    @tv1
    public static Integer tryParse(String string) {
        return tryParse(string, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(int[] array, int target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(int[] array, int target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void rotate(int[] array, int distance, int fromIndex, int toIndex) {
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
    public static Integer tryParse(String string, int radix) {
        Long lTryParse = z89.tryParse(string, radix);
        if (lTryParse == null || lTryParse.longValue() != lTryParse.intValue()) {
            return null;
        }
        return Integer.valueOf(lTryParse.intValue());
    }

    public static int indexOf(int[] array, int[] target) {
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

    public static void reverse(int[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = toIndex - 1; fromIndex < i; i--) {
            int i2 = array[fromIndex];
            array[fromIndex] = array[i];
            array[i] = i2;
            fromIndex++;
        }
    }

    public static void sortDescending(int[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }
}
