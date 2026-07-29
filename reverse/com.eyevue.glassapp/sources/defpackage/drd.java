package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class drd<T> extends wqb<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final wqb<? super T> c;

    public drd(wqb<? super T> forwardOrder) {
        this.c = (wqb) bqc.checkNotNull(forwardOrder);
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(@kzb T a, @kzb T b) {
        return this.c.compare(b, a);
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof drd) {
            return this.c.equals(((drd) object).c);
        }
        return false;
    }

    public int hashCode() {
        return -this.c.hashCode();
    }

    @Override // defpackage.wqb
    public <E extends T> E max(@kzb E e, @kzb E e2) {
        return (E) this.c.min(e, e2);
    }

    @Override // defpackage.wqb
    public <E extends T> E min(@kzb E e, @kzb E e2) {
        return (E) this.c.max(e, e2);
    }

    @Override // defpackage.wqb
    public <S extends T> wqb<S> reverse() {
        return this.c;
    }

    public String toString() {
        return this.c + ".reverse()";
    }

    @Override // defpackage.wqb
    public <E extends T> E max(@kzb E e, @kzb E e2, @kzb E e3, E... eArr) {
        return (E) this.c.min(e, e2, e3, eArr);
    }

    @Override // defpackage.wqb
    public <E extends T> E min(@kzb E e, @kzb E e2, @kzb E e3, E... eArr) {
        return (E) this.c.max(e, e2, e3, eArr);
    }

    @Override // defpackage.wqb
    public <E extends T> E max(Iterator<E> it) {
        return (E) this.c.min(it);
    }

    @Override // defpackage.wqb
    public <E extends T> E min(Iterator<E> it) {
        return (E) this.c.max(it);
    }

    @Override // defpackage.wqb
    public <E extends T> E max(Iterable<E> iterable) {
        return (E) this.c.min(iterable);
    }

    @Override // defpackage.wqb
    public <E extends T> E min(Iterable<E> iterable) {
        return (E) this.c.max(iterable);
    }
}
