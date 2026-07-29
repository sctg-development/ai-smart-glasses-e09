package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class jfd<E> extends qk7<E> {
    public static final qk7<Object> f = new jfd(new Object[0], 0);

    @nkh
    public final transient Object[] d;
    public final transient int e;

    public jfd(Object[] array, int size) {
        this.d = array;
        this.e = size;
    }

    @Override // defpackage.qk7, defpackage.gk7
    public int a(Object[] dst, int dstOff) {
        System.arraycopy(this.d, 0, dst, dstOff, this.e);
        return dstOff + this.e;
    }

    @Override // defpackage.gk7
    public Object[] b() {
        return this.d;
    }

    @Override // defpackage.gk7
    public int c() {
        return this.e;
    }

    @Override // defpackage.gk7
    public int d() {
        return 0;
    }

    @Override // java.util.List
    public E get(int i) {
        bqc.checkElementIndex(i, this.e);
        E e = (E) this.d[i];
        Objects.requireNonNull(e);
        return e;
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.e;
    }

    @Override // defpackage.qk7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }
}
