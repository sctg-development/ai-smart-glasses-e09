package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class kbc<E> implements Iterator<E>, cc8 {
    public static final int d = 8;

    @k1b
    public Object a;

    @dza
    public final Map<E, dv8> b;
    public int c;

    public kbc(@k1b Object obj, @dza Map<E, dv8> map) {
        this.a = obj;
        this.b = map;
    }

    private final void checkHasNext() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public final int getIndex$runtime_release() {
        return this.c;
    }

    @dza
    public final Map<E, dv8> getMap$runtime_release() {
        return this.b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c < this.b.size();
    }

    @Override // java.util.Iterator
    public E next() {
        checkHasNext();
        E e = (E) this.a;
        this.c++;
        dv8 dv8Var = this.b.get(e);
        if (dv8Var != null) {
            this.a = dv8Var.getNext();
            return e;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + e + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime_release(int i) {
        this.c = i;
    }
}
