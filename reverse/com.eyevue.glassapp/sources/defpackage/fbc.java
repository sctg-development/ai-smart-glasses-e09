package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class fbc<K, V> implements Iterator<av8<V>>, cc8 {
    public static final int d = 8;

    @k1b
    public Object a;

    @dza
    public final Map<K, av8<V>> b;
    public int c;

    public fbc(@k1b Object obj, @dza Map<K, av8<V>> map) {
        this.a = obj;
        this.b = map;
    }

    public final int getIndex$runtime_release() {
        return this.c;
    }

    @k1b
    public final Object getNextKey$runtime_release() {
        return this.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c < this.b.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime_release(int i) {
        this.c = i;
    }

    public final void setNextKey$runtime_release(@k1b Object obj) {
        this.a = obj;
    }

    @Override // java.util.Iterator
    @dza
    public av8<V> next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        av8<V> av8Var = this.b.get(this.a);
        if (av8Var != null) {
            av8<V> av8Var2 = av8Var;
            this.c++;
            this.a = av8Var2.getNext();
            return av8Var2;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.a + ") has changed after it was added to the persistent map.");
    }
}
