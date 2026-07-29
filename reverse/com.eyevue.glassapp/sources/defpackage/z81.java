package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class z81 extends f4<Boolean> implements bx7.a, RandomAccess, rtc {
    public static final z81 e = new z81(new boolean[0], 0, false);
    public boolean[] c;
    public int d;

    public z81() {
        this(new boolean[10], 0, true);
    }

    public static z81 emptyList() {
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
    public boolean addAll(Collection<? extends Boolean> collection) {
        a();
        bx7.a(collection);
        if (!(collection instanceof z81)) {
            return super.addAll(collection);
        }
        z81 z81Var = (z81) collection;
        int i = z81Var.d;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.c;
        if (i3 > zArr.length) {
            this.c = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(z81Var.c, 0, this.c, this.d, z81Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // bx7.a
    public void addBoolean(boolean element) {
        a();
        int i = this.d;
        boolean[] zArr = this.c;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.c = zArr2;
        }
        boolean[] zArr3 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        zArr3[i2] = element;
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
        if (!(o instanceof z81)) {
            return super.equals(o);
        }
        z81 z81Var = (z81) o;
        if (this.d != z81Var.d) {
            return false;
        }
        boolean[] zArr = z81Var.c;
        for (int i = 0; i < this.d; i++) {
            if (this.c[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // bx7.a
    public boolean getBoolean(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashBoolean = 1;
        for (int i = 0; i < this.d; i++) {
            iHashBoolean = (iHashBoolean * 31) + bx7.hashBoolean(this.c[i]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) element).booleanValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.c[i] == zBooleanValue) {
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
        boolean[] zArr = this.c;
        System.arraycopy(zArr, toIndex, zArr, fromIndex, this.d - toIndex);
        this.d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // bx7.a
    public boolean setBoolean(int index, boolean element) {
        a();
        ensureIndexInRange(index);
        boolean[] zArr = this.c;
        boolean z = zArr[index];
        zArr[index] = element;
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    private z81(boolean[] other, int size, boolean isMutable) {
        super(isMutable);
        this.c = other;
        this.d = size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int index) {
        return Boolean.valueOf(getBoolean(index));
    }

    @Override // bx7.l
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public bx7.l<Boolean> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new z81(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public Boolean remove(int index) {
        a();
        ensureIndexInRange(index);
        boolean[] zArr = this.c;
        boolean z = zArr[index];
        int i = this.d;
        if (index < i - 1) {
            System.arraycopy(zArr, index + 1, zArr, index, (i - index) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public Boolean set(int index, Boolean element) {
        return Boolean.valueOf(setBoolean(index, element.booleanValue()));
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean element) {
        addBoolean(element.booleanValue());
        return true;
    }

    @Override // defpackage.f4, java.util.AbstractList, java.util.List
    public void add(int index, Boolean element) {
        addBoolean(index, element.booleanValue());
    }

    private void addBoolean(int index, boolean element) {
        int i;
        a();
        if (index >= 0 && index <= (i = this.d)) {
            boolean[] zArr = this.c;
            if (i < zArr.length) {
                System.arraycopy(zArr, index, zArr, index + 1, i - index);
            } else {
                boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
                System.arraycopy(zArr, 0, zArr2, 0, index);
                System.arraycopy(this.c, index, zArr2, index + 1, this.d - index);
                this.c = zArr2;
            }
            this.c[index] = element;
            this.d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
    }
}
