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
public final class fu5 extends gu5 {
    public static final int a = 4;

    @d17
    public static class a extends AbstractList<Float> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        public final float[] a;
        public final int b;
        public final int c;

        public a(float[] array) {
            this(array, 0, array.length);
        }

        public float[] a() {
            return Arrays.copyOfRange(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object target) {
            return (target instanceof Float) && fu5.indexOf(this.a, ((Float) target).floatValue(), this.b, this.c) != -1;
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
                iHashCode = (iHashCode * 31) + fu5.hashCode(this.a[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tv1 Object target) {
            int iIndexOf;
            if (!(target instanceof Float) || (iIndexOf = fu5.indexOf(this.a, ((Float) target).floatValue(), this.b, this.c)) < 0) {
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
            if (!(target instanceof Float) || (iLastIndexOf = fu5.lastIndexOf(this.a, ((Float) target).floatValue(), this.b, this.c)) < 0) {
                return -1;
            }
            return iLastIndexOf - this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c - this.b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Float> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            float[] fArr = this.a;
            int i = this.b;
            return new a(fArr, fromIndex + i, i + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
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

        public a(float[] array, int start, int end) {
            this.a = array;
            this.b = start;
            this.c = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Float get(int index) {
            bqc.checkElementIndex(index, size());
            return Float.valueOf(this.a[this.b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Float set(int index, Float element) {
            bqc.checkElementIndex(index, size());
            float[] fArr = this.a;
            int i = this.b;
            float f = fArr[i + index];
            fArr[i + index] = ((Float) bqc.checkNotNull(element)).floatValue();
            return Float.valueOf(f);
        }
    }

    public static final class b extends rz2<String, Float> implements Serializable {
        public static final rz2<String, Float> c = new b();
        private static final long serialVersionUID = 1;

        private b() {
        }

        private Object readResolve() {
            return c;
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String d(Float value) {
            return value.toString();
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Float e(String value) {
            return Float.valueOf(value);
        }

        public String toString() {
            return "Floats.stringConverter()";
        }
    }

    public enum c implements Comparator<float[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Floats.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(float[] left, float[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                int iCompare = Float.compare(left[i], right[i]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }
    }

    private fu5() {
    }

    public static List<Float> asList(float... backingArray) {
        return backingArray.length == 0 ? Collections.emptyList() : new a(backingArray);
    }

    private static int checkNoOverflow(long result) {
        int i = (int) result;
        bqc.checkArgument(result == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i;
    }

    @xp7(replacement = "Float.compare(a, b)")
    public static int compare(float a2, float b2) {
        return Float.compare(a2, b2);
    }

    public static float[] concat(float[]... arrays) {
        long length = 0;
        for (float[] fArr : arrays) {
            length += (long) fArr.length;
        }
        float[] fArr2 = new float[checkNoOverflow(length)];
        int length2 = 0;
        for (float[] fArr3 : arrays) {
            System.arraycopy(fArr3, 0, fArr2, length2, fArr3.length);
            length2 += fArr3.length;
        }
        return fArr2;
    }

    public static float constrainToRange(float value, float min, float max) {
        if (min <= max) {
            return Math.min(Math.max(value, min), max);
        }
        throw new IllegalArgumentException(hlf.lenientFormat("min (%s) must be less than or equal to max (%s)", Float.valueOf(min), Float.valueOf(max)));
    }

    public static boolean contains(float[] array, float target) {
        for (float f : array) {
            if (f == target) {
                return true;
            }
        }
        return false;
    }

    public static float[] ensureCapacity(float[] array, int minLength, int padding) {
        bqc.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        bqc.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    public static int hashCode(float value) {
        return Float.valueOf(value).hashCode();
    }

    public static int indexOf(float[] array, float target) {
        return indexOf(array, target, 0, array.length);
    }

    public static boolean isFinite(float value) {
        return Float.NEGATIVE_INFINITY < value && value < Float.POSITIVE_INFINITY;
    }

    public static String join(String separator, float... array) {
        bqc.checkNotNull(separator);
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(array.length * 12);
        sb.append(array[0]);
        for (int i = 1; i < array.length; i++) {
            sb.append(separator);
            sb.append(array[i]);
        }
        return sb.toString();
    }

    public static int lastIndexOf(float[] array, float target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    public static Comparator<float[]> lexicographicalComparator() {
        return c.INSTANCE;
    }

    @g17("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static float max(float... array) {
        bqc.checkArgument(array.length > 0);
        float fMax = array[0];
        for (int i = 1; i < array.length; i++) {
            fMax = Math.max(fMax, array[i]);
        }
        return fMax;
    }

    @g17("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static float min(float... array) {
        bqc.checkArgument(array.length > 0);
        float fMin = array[0];
        for (int i = 1; i < array.length; i++) {
            fMin = Math.min(fMin, array[i]);
        }
        return fMin;
    }

    public static void reverse(float[] array) {
        bqc.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void rotate(float[] array, int distance) {
        rotate(array, distance, 0, array.length);
    }

    public static void sortDescending(float[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static rz2<String, Float> stringConverter() {
        return b.c;
    }

    public static float[] toArray(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).a();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = ((Number) bqc.checkNotNull(array[i])).floatValue();
        }
        return fArr;
    }

    @g17
    @tv1
    public static Float tryParse(String string) {
        if (!yd4.b.matcher(string).matches()) {
            return null;
        }
        try {
            return Float.valueOf(Float.parseFloat(string));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(float[] array, float target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(float[] array, float target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void rotate(float[] array, int distance, int fromIndex, int toIndex) {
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

    public static int indexOf(float[] array, float[] target) {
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

    public static void reverse(float[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = toIndex - 1; fromIndex < i; i--) {
            float f = array[fromIndex];
            array[fromIndex] = array[i];
            array[i] = f;
            fromIndex++;
        }
    }

    public static void sortDescending(float[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }
}
