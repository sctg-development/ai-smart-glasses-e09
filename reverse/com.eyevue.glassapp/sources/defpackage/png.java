package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class png<F, T> implements Iterator<T> {
    public final Iterator<? extends F> a;

    public png(Iterator<? extends F> backingIterator) {
        this.a = (Iterator) bqc.checkNotNull(backingIterator);
    }

    @kzb
    public abstract T a(@kzb F from);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    @kzb
    public final T next() {
        return a(this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
