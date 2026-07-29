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
public final class tk7 implements Serializable {
    public static final tk7 d = new tk7(new long[0]);
    public final long[] a;
    public final transient int b;
    public final int c;

    public static class b extends AbstractList<Long> implements RandomAccess, Serializable {
        public final tk7 a;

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
                if (obj instanceof Long) {
                    int i2 = i + 1;
                    if (this.a.a[i] == ((Long) obj).longValue()) {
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
            if (target instanceof Long) {
                return this.a.indexOf(((Long) target).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tv1 Object target) {
            if (target instanceof Long) {
                return this.a.lastIndexOf(((Long) target).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int fromIndex, int toIndex) {
            return this.a.subArray(fromIndex, toIndex).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.a.toString();
        }

        private b(tk7 parent) {
            this.a = parent;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int index) {
            return Long.valueOf(this.a.get(index));
        }
    }

    public static c builder(int initialCapacity) {
        bqc.checkArgument(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new c(initialCapacity);
    }

    public static tk7 copyOf(long[] values) {
        return values.length == 0 ? d : new tk7(Arrays.copyOf(values, values.length));
    }

    private boolean isPartialView() {
        return this.b > 0 || this.c < this.a.length;
    }

    public static tk7 of() {
        return d;
    }

    public List<Long> asList() {
        return new b();
    }

    public boolean contains(long target) {
        return indexOf(target) >= 0;
    }

    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof tk7)) {
            return false;
        }
        tk7 tk7Var = (tk7) object;
        if (length() != tk7Var.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (get(i) != tk7Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public long get(int index) {
        bqc.checkElementIndex(index, length());
        return this.a[this.b + index];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i = this.b; i < this.c; i++) {
            iHashCode = (iHashCode * 31) + z89.hashCode(this.a[i]);
        }
        return iHashCode;
    }

    public int indexOf(long target) {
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

    public int lastIndexOf(long target) {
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

    public tk7 subArray(int startIndex, int endIndex) {
        bqc.checkPositionIndexes(startIndex, endIndex, length());
        if (startIndex == endIndex) {
            return d;
        }
        long[] jArr = this.a;
        int i = this.b;
        return new tk7(jArr, startIndex + i, i + endIndex);
    }

    public long[] toArray() {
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

    public tk7 trimmed() {
        return isPartialView() ? new tk7(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private tk7(long[] array) {
        this(array, 0, array.length);
    }

    public static tk7 of(long e0) {
        return new tk7(new long[]{e0});
    }

    public static final class c {
        public long[] a;
        public int b = 0;

        public c(int initialCapacity) {
            this.a = new long[initialCapacity];
        }

        private void ensureRoomFor(int numberToAdd) {
            int i = this.b + numberToAdd;
            long[] jArr = this.a;
            if (i > jArr.length) {
                this.a = Arrays.copyOf(jArr, expandedCapacity(jArr.length, i));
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
        public c add(long value) {
            ensureRoomFor(1);
            long[] jArr = this.a;
            int i = this.b;
            jArr[i] = value;
            this.b = i + 1;
            return this;
        }

        @vn1
        public c addAll(long[] values) {
            ensureRoomFor(values.length);
            System.arraycopy(values, 0, this.a, this.b, values.length);
            this.b += values.length;
            return this;
        }

        public tk7 build() {
            if (this.b == 0) {
                return tk7.d;
            }
            return new tk7(this.a, 0, this.b);
        }

        @vn1
        public c addAll(Iterable<Long> values) {
            if (values instanceof Collection) {
                return addAll((Collection<Long>) values);
            }
            Iterator<Long> it = values.iterator();
            while (it.hasNext()) {
                add(it.next().longValue());
            }
            return this;
        }

        @vn1
        public c addAll(Collection<Long> values) {
            ensureRoomFor(values.size());
            for (Long l : values) {
                long[] jArr = this.a;
                int i = this.b;
                this.b = i + 1;
                jArr[i] = l.longValue();
            }
            return this;
        }

        @vn1
        public c addAll(tk7 values) {
            ensureRoomFor(values.length());
            System.arraycopy(values.a, values.b, this.a, this.b, values.length());
            this.b += values.length();
            return this;
        }
    }

    private tk7(long[] array, int start, int end) {
        this.a = array;
        this.b = start;
        this.c = end;
    }

    public static c builder() {
        return new c(10);
    }

    public static tk7 of(long e0, long e1) {
        return new tk7(new long[]{e0, e1});
    }

    public static tk7 copyOf(Collection<Long> values) {
        return values.isEmpty() ? d : new tk7(z89.toArray(values));
    }

    public static tk7 of(long e0, long e1, long e2) {
        return new tk7(new long[]{e0, e1, e2});
    }

    public static tk7 copyOf(Iterable<Long> values) {
        if (values instanceof Collection) {
            return copyOf((Collection<Long>) values);
        }
        return builder().addAll(values).build();
    }

    public static tk7 of(long e0, long e1, long e2, long e3) {
        return new tk7(new long[]{e0, e1, e2, e3});
    }

    public static tk7 of(long e0, long e1, long e2, long e3, long e4) {
        return new tk7(new long[]{e0, e1, e2, e3, e4});
    }

    public static tk7 of(long e0, long e1, long e2, long e3, long e4, long e5) {
        return new tk7(new long[]{e0, e1, e2, e3, e4, e5});
    }

    public static tk7 of(long first, long... rest) {
        bqc.checkArgument(rest.length <= 2147483646, "the total number of elements must fit in an int");
        long[] jArr = new long[rest.length + 1];
        jArr[0] = first;
        System.arraycopy(rest, 0, jArr, 1, rest.length);
        return new tk7(jArr);
    }
}
