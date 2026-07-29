package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class jt7 extends f4<Integer> implements bx7.g, RandomAccess, rtc {
    public static final jt7 e = new jt7(new int[0], 0, false);
    public int[] c;
    public int d;

    public jt7() {
        this(new int[10], 0, true);
    }

    public static jt7 emptyList() {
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

    @Override // defpackage.f4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        bx7.a(collection);
        if (!(collection instanceof jt7)) {
            return super.addAll(collection);
        }
        jt7 jt7Var = (jt7) collection;
        int i = jt7Var.d;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.c;
        if (i3 > iArr.length) {
            this.c = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(jt7Var.c, 0, this.c, this.d, jt7Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // bx7.g
    public void addInt(int element) {
        a();
        int i = this.d;
        int[] iArr = this.c;
        if (i == iArr.length) {
            int[] iArr2 = new int[((i * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.c = iArr2;
        }
        int[] iArr3 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        iArr3[i2] = element;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof jt7)) {
            return super.equals(o);
        }
        jt7 jt7Var = (jt7) o;
        if (this.d != jt7Var.d) {
            return false;
        }
        int[] iArr = jt7Var.c;
        for (int i = 0; i < this.d; i++) {
            if (this.c[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // bx7.g
    public int getInt(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.d; i2++) {
            i = (i * 31) + this.c[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) element).intValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.c[i] == iIntValue) {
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
        int[] iArr = this.c;
        System.arraycopy(iArr, toIndex, iArr, fromIndex, this.d - toIndex);
        this.d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // bx7.g
    public int setInt(int index, int element) {
        a();
        ensureIndexInRange(index);
        int[] iArr = this.c;
        int i = iArr[index];
        iArr[index] = element;
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    private jt7(int[] other, int size, boolean isMutable) {
        super(isMutable);
        this.c = other;
        this.d = size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int index) {
        return Integer.valueOf(getInt(index));
    }

    @Override // bx7.l
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public bx7.l<Integer> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new jt7(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public Integer remove(int index) {
        a();
        ensureIndexInRange(index);
        int[] iArr = this.c;
        int i = iArr[index];
        int i2 = this.d;
        if (index < i2 - 1) {
            System.arraycopy(iArr, index + 1, iArr, index, (i2 - index) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i);
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public Integer set(int index, Integer element) {
        return Integer.valueOf(setInt(index, element.intValue()));
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer element) {
        addInt(element.intValue());
        return true;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public void add(int index, Integer element) {
        addInt(index, element.intValue());
    }

    private void addInt(int index, int element) {
        int i;
        a();
        if (index >= 0 && index <= (i = this.d)) {
            int[] iArr = this.c;
            if (i < iArr.length) {
                System.arraycopy(iArr, index, iArr, index + 1, i - index);
            } else {
                int[] iArr2 = new int[((i * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, index);
                System.arraycopy(this.c, index, iArr2, index + 1, this.d - index);
                this.c = iArr2;
            }
            this.c[index] = element;
            this.d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
    }
}
