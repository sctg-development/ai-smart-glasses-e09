package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class hbc<K, V> implements Iterator<V>, cc8 {
    public static final int b = 8;

    @dza
    public final fbc<K, V> a;

    public hbc(@dza sac<K, V> sacVar) {
        this.a = new fbc<>(sacVar.getFirstKey$runtime_release(), sacVar.getHashMap$runtime_release());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public V next() {
        return this.a.next().getValue();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
