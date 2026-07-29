package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@ip4
public final class nu1 {
    public static final int a = 2;

    @d17
    public static class a extends AbstractList<Character> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        public final char[] a;
        public final int b;
        public final int c;

        public a(char[] array) {
            this(array, 0, array.length);
        }

        public char[] a() {
            return Arrays.copyOfRange(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object target) {
            return (target instanceof Character) && nu1.indexOf(this.a, ((Character) target).charValue(), this.b, this.c) != -1;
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
                iHashCode = (iHashCode * 31) + nu1.hashCode(this.a[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tv1 Object target) {
            int iIndexOf;
            if (!(target instanceof Character) || (iIndexOf = nu1.indexOf(this.a, ((Character) target).charValue(), this.b, this.c)) < 0) {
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
            if (!(target instanceof Character) || (iLastIndexOf = nu1.lastIndexOf(this.a, ((Character) target).charValue(), this.b, this.c)) < 0) {
                return -1;
            }
            return iLastIndexOf - this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c - this.b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Character> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            char[] cArr = this.a;
            int i = this.b;
            return new a(cArr, fromIndex + i, i + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 3);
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

        public a(char[] array, int start, int end) {
            this.a = array;
            this.b = start;
            this.c = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Character get(int index) {
            bqc.checkElementIndex(index, size());
            return Character.valueOf(this.a[this.b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Character set(int index, Character element) {
            bqc.checkElementIndex(index, size());
            char[] cArr = this.a;
            int i = this.b;
            char c = cArr[i + index];
            cArr[i + index] = ((Character) bqc.checkNotNull(element)).charValue();
            return Character.valueOf(c);
        }
    }

    public enum b implements Comparator<char[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Chars.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(char[] left, char[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                int iCompare = Character.compare(left[i], right[i]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }
    }

    private nu1() {
    }

    public static List<Character> asList(char... backingArray) {
        return backingArray.length == 0 ? Collections.emptyList() : new a(backingArray);
    }

    private static int checkNoOverflow(long result) {
        int i = (int) result;
        bqc.checkArgument(result == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i;
    }

    public static char checkedCast(long value) {
        char c = (char) value;
        bqc.checkArgument(((long) c) == value, "Out of range: %s", value);
        return c;
    }

    @xp7(replacement = "Character.compare(a, b)")
    public static int compare(char a2, char b2) {
        return Character.compare(a2, b2);
    }

    public static char[] concat(char[]... arrays) {
        long length = 0;
        for (char[] cArr : arrays) {
            length += (long) cArr.length;
        }
        char[] cArr2 = new char[checkNoOverflow(length)];
        int length2 = 0;
        for (char[] cArr3 : arrays) {
            System.arraycopy(cArr3, 0, cArr2, length2, cArr3.length);
            length2 += cArr3.length;
        }
        return cArr2;
    }

    public static char constrainToRange(char value, char min, char max) {
        bqc.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        if (value < min) {
            return min;
        }
        return value < max ? value : max;
    }

    public static boolean contains(char[] array, char target) {
        for (char c : array) {
            if (c == target) {
                return true;
            }
        }
        return false;
    }

    public static char[] ensureCapacity(char[] array, int minLength, int padding) {
        bqc.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        bqc.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    @g17
    public static char fromByteArray(byte[] bytes) {
        bqc.checkArgument(bytes.length >= 2, "array too small: %s < %s", bytes.length, 2);
        return fromBytes(bytes[0], bytes[1]);
    }

    @g17
    public static char fromBytes(byte b1, byte b2) {
        return (char) ((b1 << 8) | (b2 & 255));
    }

    public static int hashCode(char value) {
        return value;
    }

    public static int indexOf(char[] array, char target) {
        return indexOf(array, target, 0, array.length);
    }

    public static String join(String separator, char... array) {
        bqc.checkNotNull(separator);
        int length = array.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder((separator.length() * (length - 1)) + length);
        sb.append(array[0]);
        for (int i = 1; i < length; i++) {
            sb.append(separator);
            sb.append(array[i]);
        }
        return sb.toString();
    }

    public static int lastIndexOf(char[] array, char target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    public static Comparator<char[]> lexicographicalComparator() {
        return b.INSTANCE;
    }

    public static char max(char... array) {
        bqc.checkArgument(array.length > 0);
        char c = array[0];
        for (int i = 1; i < array.length; i++) {
            char c2 = array[i];
            if (c2 > c) {
                c = c2;
            }
        }
        return c;
    }

    public static char min(char... array) {
        bqc.checkArgument(array.length > 0);
        char c = array[0];
        for (int i = 1; i < array.length; i++) {
            char c2 = array[i];
            if (c2 < c) {
                c = c2;
            }
        }
        return c;
    }

    public static void reverse(char[] array) {
        bqc.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void rotate(char[] array, int distance) {
        rotate(array, distance, 0, array.length);
    }

    public static char saturatedCast(long value) {
        if (value > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            return (char) 65535;
        }
        if (value < 0) {
            return (char) 0;
        }
        return (char) value;
    }

    public static void sortDescending(char[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static char[] toArray(Collection<Character> collection) {
        if (collection instanceof a) {
            return ((a) collection).a();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = ((Character) bqc.checkNotNull(array[i])).charValue();
        }
        return cArr;
    }

    @g17
    public static byte[] toByteArray(char value) {
        return new byte[]{(byte) (value >> '\b'), (byte) value};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(char[] array, char target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(char[] array, char target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void rotate(char[] array, int distance, int fromIndex, int toIndex) {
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

    public static int indexOf(char[] array, char[] target) {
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

    public static void reverse(char[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = toIndex - 1; fromIndex < i; i--) {
            char c = array[fromIndex];
            array[fromIndex] = array[i];
            array[i] = c;
            fromIndex++;
        }
    }

    public static void sortDescending(char[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }
}
