package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
@d17
@zj7
@ip4
public final class jk7 implements Serializable {
    public static final jk7 d = new jk7(new double[0]);
    public final double[] a;
    public final transient int b;
    public final int c;

    public static class b extends AbstractList<Double> implements RandomAccess, Serializable {
        public final jk7 a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object target) {
            return indexOf(target) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tv1 Object object) {
            if (object instanceof b) {
                return this.a.equals(((b) object).a);
            }
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (size() != list.size()) {
                return false;
            }
            int i = this.a.b;
            for (Object obj : list) {
                if (obj instanceof Double) {
                    int i2 = i + 1;
                    if (jk7.areEqual(this.a.a[i], ((Double) obj).doubleValue())) {
                        i = i2;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tv1 Object target) {
            if (target instanceof Double) {
                return this.a.indexOf(((Double) target).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tv1 Object target) {
            if (target instanceof Double) {
                return this.a.lastIndexOf(((Double) target).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int fromIndex, int toIndex) {
            return this.a.subArray(fromIndex, toIndex).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.a.toString();
        }

        private b(jk7 parent) {
            this.a = parent;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int index) {
            return Double.valueOf(this.a.get(index));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean areEqual(double a2, double b2) {
        return Double.doubleToLongBits(a2) == Double.doubleToLongBits(b2);
    }

    public static c builder(int initialCapacity) {
        bqc.checkArgument(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new c(initialCapacity);
    }

    public static jk7 copyOf(double[] values) {
        return values.length == 0 ? d : new jk7(Arrays.copyOf(values, values.length));
    }

    private boolean isPartialView() {
        return this.b > 0 || this.c < this.a.length;
    }

    public static jk7 of() {
        return d;
    }

    public List<Double> asList() {
        return new b();
    }

    public boolean contains(double target) {
        return indexOf(target) >= 0;
    }

    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof jk7)) {
            return false;
        }
        jk7 jk7Var = (jk7) object;
        if (length() != jk7Var.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (!areEqual(get(i), jk7Var.get(i))) {
                return false;
            }
        }
        return true;
    }

    public double get(int index) {
        bqc.checkElementIndex(index, length());
        return this.a[this.b + index];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i = this.b; i < this.c; i++) {
            iHashCode = (iHashCode * 31) + yd4.hashCode(this.a[i]);
        }
        return iHashCode;
    }

    public int indexOf(double target) {
        for (int i = this.b; i < this.c; i++) {
            if (areEqual(this.a[i], target)) {
                return i - this.b;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.c == this.b;
    }

    public int lastIndexOf(double target) {
        int i = this.c;
        do {
            i--;
            if (i < this.b) {
                return -1;
            }
        } while (!areEqual(this.a[i], target));
        return i - this.b;
    }

    public int length() {
        return this.c - this.b;
    }

    public Object readResolve() {
        return isEmpty() ? d : this;
    }

    public jk7 subArray(int startIndex, int endIndex) {
        bqc.checkPositionIndexes(startIndex, endIndex, length());
        if (startIndex == endIndex) {
            return d;
        }
        double[] dArr = this.a;
        int i = this.b;
        return new jk7(dArr, startIndex + i, i + endIndex);
    }

    public double[] toArray() {
        return Arrays.copyOfRange(this.a, this.b, this.c);
    }

    public String toString() {
        if (isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(length() * 5);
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

    public jk7 trimmed() {
        return isPartialView() ? new jk7(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private jk7(double[] array) {
        this(array, 0, array.length);
    }

    public static jk7 of(double e0) {
        return new jk7(new double[]{e0});
    }

    public static final class c {
        public double[] a;
        public int b = 0;

        public c(int initialCapacity) {
            this.a = new double[initialCapacity];
        }

        private void ensureRoomFor(int numberToAdd) {
            int i = this.b + numberToAdd;
            double[] dArr = this.a;
            if (i > dArr.length) {
                this.a = Arrays.copyOf(dArr, expandedCapacity(dArr.length, i));
            }
        }

        private static int expandedCapacity(int oldCapacity, int minCapacity) {
            if (minCapacity < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = oldCapacity + (oldCapacity >> 1) + 1;
            if (iHighestOneBit < minCapacity) {
                iHighestOneBit = Integer.highestOneBit(minCapacity - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        @vn1
        public c add(double value) {
            ensureRoomFor(1);
            double[] dArr = this.a;
            int i = this.b;
            dArr[i] = value;
            this.b = i + 1;
            return this;
        }

        @vn1
        public c addAll(double[] values) {
            ensureRoomFor(values.length);
            System.arraycopy(values, 0, this.a, this.b, values.length);
            this.b += values.length;
            return this;
        }

        public jk7 build() {
            if (this.b == 0) {
                return jk7.d;
            }
            return new jk7(this.a, 0, this.b);
        }

        @vn1
        public c addAll(Iterable<Double> values) {
            if (values instanceof Collection) {
                return addAll((Collection<Double>) values);
            }
            Iterator<Double> it = values.iterator();
            while (it.hasNext()) {
                add(it.next().doubleValue());
            }
            return this;
        }

        @vn1
        public c addAll(Collection<Double> values) {
            ensureRoomFor(values.size());
            for (Double d : values) {
                double[] dArr = this.a;
                int i = this.b;
                this.b = i + 1;
                dArr[i] = d.doubleValue();
            }
            return this;
        }

        @vn1
        public c addAll(jk7 values) {
            ensureRoomFor(values.length());
            System.arraycopy(values.a, values.b, this.a, this.b, values.length());
            this.b += values.length();
            return this;
        }
    }

    private jk7(double[] array, int start, int end) {
        this.a = array;
        this.b = start;
        this.c = end;
    }

    public static c builder() {
        return new c(10);
    }

    public static jk7 of(double e0, double e1) {
        return new jk7(new double[]{e0, e1});
    }

    public static jk7 copyOf(Collection<Double> values) {
        return values.isEmpty() ? d : new jk7(yd4.toArray(values));
    }

    public static jk7 of(double e0, double e1, double e2) {
        return new jk7(new double[]{e0, e1, e2});
    }

    public static jk7 copyOf(Iterable<Double> values) {
        if (values instanceof Collection) {
            return copyOf((Collection<Double>) values);
        }
        return builder().addAll(values).build();
    }

    public static jk7 of(double e0, double e1, double e2, double e3) {
        return new jk7(new double[]{e0, e1, e2, e3});
    }

    public static jk7 of(double e0, double e1, double e2, double e3, double e4) {
        return new jk7(new double[]{e0, e1, e2, e3, e4});
    }

    public static jk7 of(double e0, double e1, double e2, double e3, double e4, double e5) {
        return new jk7(new double[]{e0, e1, e2, e3, e4, e5});
    }

    public static jk7 of(double first, double... rest) {
        bqc.checkArgument(rest.length <= 2147483646, "the total number of elements must fit in an int");
        double[] dArr = new double[rest.length + 1];
        dArr[0] = first;
        System.arraycopy(rest, 0, dArr, 1, rest.length);
        return new jk7(dArr);
    }
}
