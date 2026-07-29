package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class abc<K, V> implements Iterator<V>, fc8 {
    public static final int b = 8;

    @dza
    public final yac<K, V> a;

    public abc(@dza tac<K, V> tacVar) {
        this.a = new yac<>(tacVar.getFirstKey$runtime_release(), tacVar);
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
        this.a.remove();
    }
}
