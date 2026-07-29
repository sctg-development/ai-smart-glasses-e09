package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class d2<T> extends i3h<T> {
    public a a = a.NOT_READY;

    @tv1
    public T b;

    public enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    private boolean tryToComputeNext() {
        this.a = a.FAILED;
        this.b = computeNext();
        if (this.a == a.DONE) {
            return false;
        }
        this.a = a.READY;
        return true;
    }

    @vn1
    @tv1
    public final T a() {
        this.a = a.DONE;
        return null;
    }

    @tv1
    public abstract T computeNext();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        bqc.checkState(this.a != a.FAILED);
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return tryToComputeNext();
        }
        return false;
    }

    @Override // java.util.Iterator
    @vn1
    @kzb
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = a.NOT_READY;
        T t = (T) w1b.a(this.b);
        this.b = null;
        return t;
    }

    @kzb
    public final T peek() {
        if (hasNext()) {
            return (T) w1b.a(this.b);
        }
        throw new NoSuchElementException();
    }
}
