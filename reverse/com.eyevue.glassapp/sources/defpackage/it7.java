package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public final class it7 extends e4<Integer> implements cx7.h, RandomAccess, qtc {
    public static final it7 e = new it7(new int[0], 0, false);
    public int[] c;
    public int d;

    public it7() {
        this(new int[10], 0, true);
    }

    public static it7 emptyList() {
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
    public boolean addAll(Collection<? extends Integer> collection) {
        a();
        cx7.a(collection);
        if (!(collection instanceof it7)) {
            return super.addAll(collection);
        }
        it7 it7Var = (it7) collection;
        int i = it7Var.d;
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
        System.arraycopy(it7Var.c, 0, this.c, this.d, it7Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // cx7.h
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

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof it7)) {
            return super.equals(o);
        }
        it7 it7Var = (it7) o;
        if (this.d != it7Var.d) {
            return false;
        }
        int[] iArr = it7Var.c;
        for (int i = 0; i < this.d; i++) {
            if (this.c[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // cx7.h
    public int getInt(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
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

    @Override // cx7.h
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

    private it7(int[] other, int size, boolean isMutable) {
        super(isMutable);
        this.c = other;
        this.d = size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int index) {
        return Integer.valueOf(getInt(index));
    }

    @Override // cx7.k, cx7.c
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public cx7.k<Integer> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new it7(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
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

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Integer set(int index, Integer element) {
        return Integer.valueOf(setInt(index, element.intValue()));
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer element) {
        addInt(element.intValue());
        return true;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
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
