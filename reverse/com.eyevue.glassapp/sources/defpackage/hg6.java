package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class hg6<T> extends ch6 implements Iterator<T> {
    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract Iterator<T> p();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return p().hasNext();
    }

    @Override // java.util.Iterator
    @vn1
    @kzb
    public T next() {
        return p().next();
    }

    @Override // java.util.Iterator
    public void remove() {
        p().remove();
    }
}
