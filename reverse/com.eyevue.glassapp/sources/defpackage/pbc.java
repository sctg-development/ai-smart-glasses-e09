package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class pbc<T> extends m2<T> {
    public static final int f = 8;

    @dza
    public final T[] d;

    @dza
    public final wrg<T> e;

    public pbc(@dza Object[] objArr, @dza T[] tArr, int i, int i2, int i3) {
        super(i, i2);
        this.d = tArr;
        int iRootSize = m9h.rootSize(i2);
        this.e = new wrg<>(objArr, y6d.coerceAtMost(i, iRootSize), iRootSize, i3);
    }

    @Override // defpackage.m2, java.util.ListIterator, java.util.Iterator
    public T next() {
        checkHasNext$runtime_release();
        if (this.e.hasNext()) {
            setIndex(getIndex() + 1);
            return this.e.next();
        }
        T[] tArr = this.d;
        int index = getIndex();
        setIndex(index + 1);
        return tArr[index - this.e.getSize()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        checkHasPrevious$runtime_release();
        if (getIndex() <= this.e.getSize()) {
            setIndex(getIndex() - 1);
            return this.e.previous();
        }
        T[] tArr = this.d;
        setIndex(getIndex() - 1);
        return tArr[getIndex() - this.e.getSize()];
    }
}
