package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class vac<K, V> implements Iterator<Map.Entry<K, V>>, fc8 {
    public static final int b = 8;

    @dza
    public final yac<K, V> a;

    public vac(@dza tac<K, V> tacVar) {
        this.a = new yac<>(tacVar.getFirstKey$runtime_release(), tacVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.a.remove();
    }

    @Override // java.util.Iterator
    @dza
    public Map.Entry<K, V> next() {
        return new ipa(this.a.getBuilder$runtime_release().getHashMapBuilder$runtime_release(), this.a.getLastIteratedKey$runtime_release(), this.a.next());
    }
}
