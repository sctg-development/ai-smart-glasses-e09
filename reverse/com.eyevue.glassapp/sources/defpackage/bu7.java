package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class bu7<E> {
    public static final int b = 8;

    @dza
    public final SparseArray<E> a;

    private bu7(SparseArray<E> sparseArray) {
        this.a = sparseArray;
    }

    public final void clear() {
        this.a.clear();
    }

    public final boolean contains(int i) {
        return this.a.indexOfKey(i) >= 0;
    }

    @k1b
    public final E get(int i) {
        return this.a.get(i);
    }

    public final int getSize() {
        return this.a.size();
    }

    public final void remove(int i) {
        this.a.remove(i);
    }

    public final void set(int i, E e) {
        this.a.put(i, e);
    }

    public final E get(int i, E e) {
        return this.a.get(i, e);
    }

    public bu7(int i) {
        this(new SparseArray(i));
    }

    public /* synthetic */ bu7(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
