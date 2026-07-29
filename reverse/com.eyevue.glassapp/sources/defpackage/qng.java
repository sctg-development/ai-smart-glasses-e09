package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class qng<F, T> extends png<F, T> implements ListIterator<T> {
    public qng(ListIterator<? extends F> backingIterator) {
        super(backingIterator);
    }

    private ListIterator<? extends F> backingIterator() {
        return (ListIterator) this.a;
    }

    @Override // java.util.ListIterator
    public void add(@kzb T element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return backingIterator().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return backingIterator().nextIndex();
    }

    @Override // java.util.ListIterator
    @kzb
    public final T previous() {
        return a(backingIterator().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return backingIterator().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(@kzb T element) {
        throw new UnsupportedOperationException();
    }
}
