package defpackage;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class qbc<T> extends m2<T> implements ListIterator<T>, hc8 {
    public static final int C = 8;

    @dza
    public final obc<T> d;
    public int e;

    @k1b
    public wrg<? extends T> f;
    public int m;

    public qbc(@dza obc<T> obcVar, int i) {
        super(i, obcVar.size());
        this.d = obcVar;
        this.e = obcVar.getModCount$runtime_release();
        this.m = -1;
        setupTrieIterator();
    }

    private final void checkForComodification() {
        if (this.e != this.d.getModCount$runtime_release()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void checkHasIterated() {
        if (this.m == -1) {
            throw new IllegalStateException();
        }
    }

    private final void reset() {
        setSize(this.d.size());
        this.e = this.d.getModCount$runtime_release();
        this.m = -1;
        setupTrieIterator();
    }

    private final void setupTrieIterator() {
        Object[] root$runtime_release = this.d.getRoot$runtime_release();
        if (root$runtime_release == null) {
            this.f = null;
            return;
        }
        int iRootSize = m9h.rootSize(this.d.size());
        int iCoerceAtMost = y6d.coerceAtMost(getIndex(), iRootSize);
        int rootShift$runtime_release = (this.d.getRootShift$runtime_release() / 5) + 1;
        wrg<? extends T> wrgVar = this.f;
        if (wrgVar == null) {
            this.f = new wrg<>(root$runtime_release, iCoerceAtMost, iRootSize, rootShift$runtime_release);
        } else {
            t08.checkNotNull(wrgVar);
            wrgVar.reset$runtime_release(root$runtime_release, iCoerceAtMost, iRootSize, rootShift$runtime_release);
        }
    }

    @Override // defpackage.m2, java.util.ListIterator
    public void add(T t) {
        checkForComodification();
        this.d.add(getIndex(), t);
        setIndex(getIndex() + 1);
        reset();
    }

    @Override // defpackage.m2, java.util.ListIterator, java.util.Iterator
    public T next() {
        checkForComodification();
        checkHasNext$runtime_release();
        this.m = getIndex();
        wrg<? extends T> wrgVar = this.f;
        if (wrgVar == null) {
            Object[] tail$runtime_release = this.d.getTail$runtime_release();
            int index = getIndex();
            setIndex(index + 1);
            return (T) tail$runtime_release[index];
        }
        if (wrgVar.hasNext()) {
            setIndex(getIndex() + 1);
            return wrgVar.next();
        }
        Object[] tail$runtime_release2 = this.d.getTail$runtime_release();
        int index2 = getIndex();
        setIndex(index2 + 1);
        return (T) tail$runtime_release2[index2 - wrgVar.getSize()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        checkForComodification();
        checkHasPrevious$runtime_release();
        this.m = getIndex() - 1;
        wrg<? extends T> wrgVar = this.f;
        if (wrgVar == null) {
            Object[] tail$runtime_release = this.d.getTail$runtime_release();
            setIndex(getIndex() - 1);
            return (T) tail$runtime_release[getIndex()];
        }
        if (getIndex() <= wrgVar.getSize()) {
            setIndex(getIndex() - 1);
            return wrgVar.previous();
        }
        Object[] tail$runtime_release2 = this.d.getTail$runtime_release();
        setIndex(getIndex() - 1);
        return (T) tail$runtime_release2[getIndex() - wrgVar.getSize()];
    }

    @Override // defpackage.m2, java.util.ListIterator, java.util.Iterator
    public void remove() {
        checkForComodification();
        checkHasIterated();
        this.d.remove(this.m);
        if (this.m < getIndex()) {
            setIndex(this.m);
        }
        reset();
    }

    @Override // defpackage.m2, java.util.ListIterator
    public void set(T t) {
        checkForComodification();
        checkHasIterated();
        this.d.set(this.m, t);
        this.e = this.d.getModCount$runtime_release();
        setupTrieIterator();
    }
}
