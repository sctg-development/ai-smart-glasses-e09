package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cbc<K, V> implements Iterator<Map.Entry<? extends K, ? extends V>>, cc8 {
    public static final int b = 8;

    @dza
    public final fbc<K, V> a;

    public cbc(@dza sac<K, V> sacVar) {
        this.a = new fbc<>(sacVar.getFirstKey$runtime_release(), sacVar.getHashMap$runtime_release());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @dza
    public Map.Entry<K, V> next() {
        return new ef9(this.a.getNextKey$runtime_release(), this.a.next().getValue());
    }
}
