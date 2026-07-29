package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class lze<E> extends m2<E> {
    public static final int e = 0;
    public final E d;

    public lze(E e2, int i) {
        super(i, 1);
        this.d = e2;
    }

    @Override // defpackage.m2, java.util.ListIterator, java.util.Iterator
    public E next() {
        checkHasNext$runtime_release();
        setIndex(getIndex() + 1);
        return this.d;
    }

    @Override // java.util.ListIterator
    public E previous() {
        checkHasPrevious$runtime_release();
        setIndex(getIndex() - 1);
        return this.d;
    }
}
