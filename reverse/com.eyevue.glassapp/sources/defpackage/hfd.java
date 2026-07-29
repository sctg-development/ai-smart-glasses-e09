package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public class hfd<E> extends ck7<E> {
    public final gk7<E> d;
    public final qk7<? extends E> e;

    public hfd(gk7<E> delegate, qk7<? extends E> delegateList) {
        this.d = delegate;
        this.e = delegateList;
    }

    @Override // defpackage.qk7, defpackage.gk7
    @g17
    public int a(Object[] dst, int offset) {
        return this.e.a(dst, offset);
    }

    @Override // defpackage.gk7
    @tv1
    public Object[] b() {
        return this.e.b();
    }

    @Override // defpackage.gk7
    public int c() {
        return this.e.c();
    }

    @Override // defpackage.gk7
    public int d() {
        return this.e.d();
    }

    @Override // java.util.List
    public E get(int index) {
        return this.e.get(index);
    }

    @Override // defpackage.ck7
    public gk7<E> h() {
        return this.d;
    }

    public qk7<? extends E> i() {
        return this.e;
    }

    @Override // defpackage.ck7, defpackage.qk7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.qk7, java.util.List
    public l3h<E> listIterator(int i) {
        return this.e.listIterator(i);
    }

    public hfd(gk7<E> delegate, Object[] array) {
        this(delegate, qk7.e(array));
    }

    public hfd(gk7<E> delegate, Object[] array, int size) {
        this(delegate, qk7.f(array, size));
    }
}
