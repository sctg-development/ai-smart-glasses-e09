package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public final class i79 extends e4<Long> implements cx7.j, RandomAccess, qtc {
    public static final i79 e = new i79(new long[0], 0, false);
    public long[] c;
    public int d;

    public i79() {
        this(new long[10], 0, true);
    }

    public static i79 emptyList() {
        return e;
    }

    private void ensureIndexInRange(int index) {
        if (index < 0 || index >= this.d) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        }
    }

    private String makeOutOfBoundsExceptionMessage(int index) {
        return "Index:" + index + ", Size:" + this.d;
    }

    @Override // defpackage.e4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        a();
        cx7.a(collection);
        if (!(collection instanceof i79)) {
            return super.addAll(collection);
        }
        i79 i79Var = (i79) collection;
        int i = i79Var.d;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.c;
        if (i3 > jArr.length) {
            this.c = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(i79Var.c, 0, this.c, this.d, i79Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // cx7.j
    public void addLong(long element) {
        a();
        int i = this.d;
        long[] jArr = this.c;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.c = jArr2;
        }
        long[] jArr3 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        jArr3[i2] = element;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof i79)) {
            return super.equals(o);
        }
        i79 i79Var = (i79) o;
        if (this.d != i79Var.d) {
            return false;
        }
        long[] jArr = i79Var.c;
        for (int i = 0; i < this.d; i++) {
            if (this.c[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // cx7.j
    public long getLong(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i = 0; i < this.d; i++) {
            iHashLong = (iHashLong * 31) + cx7.hashLong(this.c[i]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) element).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.c[i] == jLongValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        a();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.c;
        System.arraycopy(jArr, toIndex, jArr, fromIndex, this.d - toIndex);
        this.d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // cx7.j
    public long setLong(int index, long element) {
        a();
        ensureIndexInRange(index);
        long[] jArr = this.c;
        long j = jArr[index];
        jArr[index] = element;
        return j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    private i79(long[] other, int size, boolean isMutable) {
        super(isMutable);
        this.c = other;
        this.d = size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int index) {
        return Long.valueOf(getLong(index));
    }

    @Override // cx7.k, cx7.c
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public cx7.k<Long> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new i79(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Long remove(int index) {
        a();
        ensureIndexInRange(index);
        long[] jArr = this.c;
        long j = jArr[index];
        int i = this.d;
        if (index < i - 1) {
            System.arraycopy(jArr, index + 1, jArr, index, (i - index) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Long set(int index, Long element) {
        return Long.valueOf(setLong(index, element.longValue()));
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long element) {
        addLong(element.longValue());
        return true;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public void add(int index, Long element) {
        addLong(index, element.longValue());
    }

    private void addLong(int index, long element) {
        int i;
        a();
        if (index >= 0 && index <= (i = this.d)) {
            long[] jArr = this.c;
            if (i < jArr.length) {
                System.arraycopy(jArr, index, jArr, index + 1, i - index);
            } else {
                long[] jArr2 = new long[((i * 3) / 2) + 1];
                System.arraycopy(jArr, 0, jArr2, 0, index);
                System.arraycopy(this.c, index, jArr2, index + 1, this.d - index);
                this.c = jArr2;
            }
            this.c[index] = element;
            this.d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
    }
}
