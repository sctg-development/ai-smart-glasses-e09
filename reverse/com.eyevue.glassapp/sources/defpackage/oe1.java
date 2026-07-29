package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class oe1<T> extends m2<T> {
    public static final int e = 8;

    @dza
    public final T[] d;

    public oe1(@dza T[] tArr, int i, int i2) {
        super(i, i2);
        this.d = tArr;
    }

    @Override // defpackage.m2, java.util.ListIterator, java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T[] tArr = this.d;
        int index = getIndex();
        setIndex(index + 1);
        return tArr[index];
    }

    @Override // java.util.ListIterator
    public T previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        T[] tArr = this.d;
        setIndex(getIndex() - 1);
        return tArr[getIndex()];
    }
}
