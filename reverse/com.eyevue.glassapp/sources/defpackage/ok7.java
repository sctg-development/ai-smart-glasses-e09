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
public final class ok7 implements Serializable {
    public static final ok7 d = new ok7(new int[0]);
    public final int[] a;
    public final transient int b;
    public final int c;

    public static class b extends AbstractList<Integer> implements RandomAccess, Serializable {
        public final ok7 a;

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
                if (obj instanceof Integer) {
                    int i2 = i + 1;
                    if (this.a.a[i] == ((Integer) obj).intValue()) {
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
            if (target instanceof Integer) {
                return this.a.indexOf(((Integer) target).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tv1 Object target) {
            if (target instanceof Integer) {
                return this.a.lastIndexOf(((Integer) target).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int fromIndex, int toIndex) {
            return this.a.subArray(fromIndex, toIndex).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.a.toString();
        }

        private b(ok7 parent) {
            this.a = parent;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int index) {
            return Integer.valueOf(this.a.get(index));
        }
    }

    public static c builder(int initialCapacity) {
        bqc.checkArgument(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new c(initialCapacity);
    }

    public static ok7 copyOf(int[] values) {
        return values.length == 0 ? d : new ok7(Arrays.copyOf(values, values.length));
    }

    private boolean isPartialView() {
        return this.b > 0 || this.c < this.a.length;
    }

    public static ok7 of() {
        return d;
    }

    public List<Integer> asList() {
        return new b();
    }

    public boolean contains(int target) {
        return indexOf(target) >= 0;
    }

    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ok7)) {
            return false;
        }
        ok7 ok7Var = (ok7) object;
        if (length() != ok7Var.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (get(i) != ok7Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public int get(int index) {
        bqc.checkElementIndex(index, length());
        return this.a[this.b + index];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i = this.b; i < this.c; i++) {
            iHashCode = (iHashCode * 31) + y08.hashCode(this.a[i]);
        }
        return iHashCode;
    }

    public int indexOf(int target) {
        for (int i = this.b; i < this.c; i++) {
            if (this.a[i] == target) {
                return i - this.b;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.c == this.b;
    }

    public int lastIndexOf(int target) {
        int i;
        int i2 = this.c;
        do {
            i2--;
            i = this.b;
            if (i2 < i) {
                return -1;
            }
        } while (this.a[i2] != target);
        return i2 - i;
    }

    public int length() {
        return this.c - this.b;
    }

    public Object readResolve() {
        return isEmpty() ? d : this;
    }

    public ok7 subArray(int startIndex, int endIndex) {
        bqc.checkPositionIndexes(startIndex, endIndex, length());
        if (startIndex == endIndex) {
            return d;
        }
        int[] iArr = this.a;
        int i = this.b;
        return new ok7(iArr, startIndex + i, i + endIndex);
    }

    public int[] toArray() {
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

    public ok7 trimmed() {
        return isPartialView() ? new ok7(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private ok7(int[] array) {
        this(array, 0, array.length);
    }

    public static ok7 copyOf(Collection<Integer> values) {
        return values.isEmpty() ? d : new ok7(y08.toArray(values));
    }

    public static ok7 of(int e0) {
        return new ok7(new int[]{e0});
    }

    public static final class c {
        public int[] a;
        public int b = 0;

        public c(int initialCapacity) {
            this.a = new int[initialCapacity];
        }

        private void ensureRoomFor(int numberToAdd) {
            int i = this.b + numberToAdd;
            int[] iArr = this.a;
            if (i > iArr.length) {
                this.a = Arrays.copyOf(iArr, expandedCapacity(iArr.length, i));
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
        public c add(int value) {
            ensureRoomFor(1);
            int[] iArr = this.a;
            int i = this.b;
            iArr[i] = value;
            this.b = i + 1;
            return this;
        }

        @vn1
        public c addAll(int[] values) {
            ensureRoomFor(values.length);
            System.arraycopy(values, 0, this.a, this.b, values.length);
            this.b += values.length;
            return this;
        }

        public ok7 build() {
            if (this.b == 0) {
                return ok7.d;
            }
            return new ok7(this.a, 0, this.b);
        }

        @vn1
        public c addAll(Iterable<Integer> values) {
            if (values instanceof Collection) {
                return addAll((Collection<Integer>) values);
            }
            Iterator<Integer> it = values.iterator();
            while (it.hasNext()) {
                add(it.next().intValue());
            }
            return this;
        }

        @vn1
        public c addAll(Collection<Integer> values) {
            ensureRoomFor(values.size());
            for (Integer num : values) {
                int[] iArr = this.a;
                int i = this.b;
                this.b = i + 1;
                iArr[i] = num.intValue();
            }
            return this;
        }

        @vn1
        public c addAll(ok7 values) {
            ensureRoomFor(values.length());
            System.arraycopy(values.a, values.b, this.a, this.b, values.length());
            this.b += values.length();
            return this;
        }
    }

    private ok7(int[] array, int start, int end) {
        this.a = array;
        this.b = start;
        this.c = end;
    }

    public static c builder() {
        return new c(10);
    }

    public static ok7 copyOf(Iterable<Integer> values) {
        if (values instanceof Collection) {
            return copyOf((Collection<Integer>) values);
        }
        return builder().addAll(values).build();
    }

    public static ok7 of(int e0, int e1) {
        return new ok7(new int[]{e0, e1});
    }

    public static ok7 of(int e0, int e1, int e2) {
        return new ok7(new int[]{e0, e1, e2});
    }

    public static ok7 of(int e0, int e1, int e2, int e3) {
        return new ok7(new int[]{e0, e1, e2, e3});
    }

    public static ok7 of(int e0, int e1, int e2, int e3, int e4) {
        return new ok7(new int[]{e0, e1, e2, e3, e4});
    }

    public static ok7 of(int e0, int e1, int e2, int e3, int e4, int e5) {
        return new ok7(new int[]{e0, e1, e2, e3, e4, e5});
    }

    public static ok7 of(int first, int... rest) {
        bqc.checkArgument(rest.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr = new int[rest.length + 1];
        iArr[0] = first;
        System.arraycopy(rest, 0, iArr, 1, rest.length);
        return new ok7(iArr);
    }
}
