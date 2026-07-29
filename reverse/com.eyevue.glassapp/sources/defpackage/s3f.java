package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class s3f<E> extends ml7<E> {
    public final transient E m;

    public s3f(E e) {
        this.m = (E) bqc.checkNotNull(e);
    }

    @Override // defpackage.gk7
    public int a(Object[] dst, int offset) {
        dst[offset] = this.m;
        return offset + 1;
    }

    @Override // defpackage.ml7, defpackage.gk7
    public qk7<E> asList() {
        return qk7.of((Object) this.m);
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object target) {
        return this.m.equals(target);
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return g2.k + this.m.toString() + g2.l;
    }

    @Override // defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return f48.singletonIterator(this.m);
    }
}
