package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@ip4
public final class yd4 extends zd4 {
    public static final int a = 8;

    @g17
    public static final Pattern b = fpPattern();

    @d17
    public static class a extends AbstractList<Double> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        public final double[] a;
        public final int b;
        public final int c;

        public a(double[] array) {
            this(array, 0, array.length);
        }

        public double[] a() {
            return Arrays.copyOfRange(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object target) {
            return (target instanceof Double) && yd4.indexOf(this.a, ((Double) target).doubleValue(), this.b, this.c) != -1;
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
                iHashCode = (iHashCode * 31) + yd4.hashCode(this.a[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tv1 Object target) {
            int iIndexOf;
            if (!(target instanceof Double) || (iIndexOf = yd4.indexOf(this.a, ((Double) target).doubleValue(), this.b, this.c)) < 0) {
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
            if (!(target instanceof Double) || (iLastIndexOf = yd4.lastIndexOf(this.a, ((Double) target).doubleValue(), this.b, this.c)) < 0) {
                return -1;
            }
            return iLastIndexOf - this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c - this.b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.emptyList();
            }
            double[] dArr = this.a;
            int i = this.b;
            return new a(dArr, fromIndex + i, i + toIndex);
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

        public a(double[] array, int start, int end) {
            this.a = array;
            this.b = start;
            this.c = end;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int index) {
            bqc.checkElementIndex(index, size());
            return Double.valueOf(this.a[this.b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        public Double set(int index, Double element) {
            bqc.checkElementIndex(index, size());
            double[] dArr = this.a;
            int i = this.b;
            double d = dArr[i + index];
            dArr[i + index] = ((Double) bqc.checkNotNull(element)).doubleValue();
            return Double.valueOf(d);
        }
    }

    public static final class b extends rz2<String, Double> implements Serializable {
        public static final rz2<String, Double> c = new b();
        private static final long serialVersionUID = 1;

        private b() {
        }

        private Object readResolve() {
            return c;
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String d(Double value) {
            return value.toString();
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Double e(String value) {
            return Double.valueOf(value);
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }
    }

    public enum c implements Comparator<double[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Doubles.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(double[] left, double[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i = 0; i < iMin; i++) {
                int iCompare = Double.compare(left[i], right[i]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }
    }

    private yd4() {
    }

    public static List<Double> asList(double... backingArray) {
        return backingArray.length == 0 ? Collections.emptyList() : new a(backingArray);
    }

    private static int checkNoOverflow(long result) {
        int i = (int) result;
        bqc.checkArgument(result == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i;
    }

    @xp7(replacement = "Double.compare(a, b)")
    public static int compare(double a2, double b2) {
        return Double.compare(a2, b2);
    }

    public static double[] concat(double[]... arrays) {
        long length = 0;
        for (double[] dArr : arrays) {
            length += (long) dArr.length;
        }
        double[] dArr2 = new double[checkNoOverflow(length)];
        int length2 = 0;
        for (double[] dArr3 : arrays) {
            System.arraycopy(dArr3, 0, dArr2, length2, dArr3.length);
            length2 += dArr3.length;
        }
        return dArr2;
    }

    public static double constrainToRange(double value, double min, double max) {
        if (min <= max) {
            return Math.min(Math.max(value, min), max);
        }
        throw new IllegalArgumentException(hlf.lenientFormat("min (%s) must be less than or equal to max (%s)", Double.valueOf(min), Double.valueOf(max)));
    }

    public static boolean contains(double[] array, double target) {
        for (double d : array) {
            if (d == target) {
                return true;
            }
        }
        return false;
    }

    public static double[] ensureCapacity(double[] array, int minLength, int padding) {
        bqc.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        bqc.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    @g17
    private static Pattern fpPattern() {
        return Pattern.compile(("[+-]?(?:NaN|Infinity|" + ("(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?") + if7.g + ("0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?") + wja.d).replace("#", "+"));
    }

    public static int hashCode(double value) {
        return Double.valueOf(value).hashCode();
    }

    public static int indexOf(double[] array, double target) {
        return indexOf(array, target, 0, array.length);
    }

    public static boolean isFinite(double value) {
        return Double.NEGATIVE_INFINITY < value && value < Double.POSITIVE_INFINITY;
    }

    public static String join(String separator, double... array) {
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

    public static int lastIndexOf(double[] array, double target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    public static Comparator<double[]> lexicographicalComparator() {
        return c.INSTANCE;
    }

    @g17("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static double max(double... array) {
        bqc.checkArgument(array.length > 0);
        double dMax = array[0];
        for (int i = 1; i < array.length; i++) {
            dMax = Math.max(dMax, array[i]);
        }
        return dMax;
    }

    @g17("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static double min(double... array) {
        bqc.checkArgument(array.length > 0);
        double dMin = array[0];
        for (int i = 1; i < array.length; i++) {
            dMin = Math.min(dMin, array[i]);
        }
        return dMin;
    }

    public static void reverse(double[] array) {
        bqc.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void rotate(double[] array, int distance) {
        rotate(array, distance, 0, array.length);
    }

    public static void sortDescending(double[] array) {
        bqc.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static rz2<String, Double> stringConverter() {
        return b.c;
    }

    public static double[] toArray(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).a();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = ((Number) bqc.checkNotNull(array[i])).doubleValue();
        }
        return dArr;
    }

    @g17
    @tv1
    public static Double tryParse(String string) {
        if (!b.matcher(string).matches()) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(string));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(double[] array, double target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(double[] array, double target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void rotate(double[] array, int distance, int fromIndex, int toIndex) {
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

    public static int indexOf(double[] array, double[] target) {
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

    public static void reverse(double[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = toIndex - 1; fromIndex < i; i--) {
            double d = array[fromIndex];
            array[fromIndex] = array[i];
            array[i] = d;
            fromIndex++;
        }
    }

    public static void sortDescending(double[] array, int fromIndex, int toIndex) {
        bqc.checkNotNull(array);
        bqc.checkPositionIndexes(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }
}
