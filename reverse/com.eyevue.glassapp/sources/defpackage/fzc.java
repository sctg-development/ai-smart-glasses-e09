package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public final class fzc<E> extends e4<E> implements RandomAccess {
    public static final fzc<Object> e = new fzc<>(new Object[0], 0, false);
    public E[] c;
    public int d;

    public fzc() {
        this(new Object[10], 0, true);
    }

    private static <E> E[] createArray(int i) {
        return (E[]) new Object[i];
    }

    public static <E> fzc<E> emptyList() {
        return (fzc<E>) e;
    }

    private void ensureIndexInRange(int index) {
        if (index < 0 || index >= this.d) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        }
    }

    private String makeOutOfBoundsExceptionMessage(int index) {
        return "Index:" + index + ", Size:" + this.d;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        a();
        int i = this.d;
        E[] eArr = this.c;
        if (i == eArr.length) {
            this.c = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        eArr2[i2] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public E remove(int index) {
        a();
        ensureIndexInRange(index);
        E[] eArr = this.c;
        E e2 = eArr[index];
        int i = this.d;
        if (index < i - 1) {
            System.arraycopy(eArr, index + 1, eArr, index, (i - index) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        a();
        ensureIndexInRange(index);
        E[] eArr = this.c;
        E e2 = eArr[index];
        eArr[index] = element;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    private fzc(E[] array, int size, boolean isMutable) {
        super(isMutable);
        this.c = array;
        this.d = size;
    }

    @Override // cx7.k, cx7.c
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public fzc<E> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new fzc<>(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        int i2;
        a();
        if (i >= 0 && i <= (i2 = this.d)) {
            E[] eArr = this.c;
            if (i2 < eArr.length) {
                System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
            } else {
                E[] eArr2 = (E[]) createArray(((i2 * 3) / 2) + 1);
                System.arraycopy(this.c, 0, eArr2, 0, i);
                System.arraycopy(this.c, i, eArr2, i + 1, this.d - i);
                this.c = eArr2;
            }
            this.c[i] = e2;
            this.d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i));
    }
}
