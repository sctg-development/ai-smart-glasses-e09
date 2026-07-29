package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ebc<K, V> implements Iterator<K>, cc8 {
    public static final int b = 8;

    @dza
    public final fbc<K, V> a;

    public ebc(@dza sac<K, V> sacVar) {
        this.a = new fbc<>(sacVar.getFirstKey$runtime_release(), sacVar.getHashMap$runtime_release());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public K next() {
        K k = (K) this.a.getNextKey$runtime_release();
        this.a.next();
        return k;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
