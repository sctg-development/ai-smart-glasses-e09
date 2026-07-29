package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pff<K, V> extends nff<K, V> implements Iterator<V>, fc8 {
    public pff(@dza r7f<K, V> r7fVar, @dza Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(r7fVar, it);
    }

    @Override // java.util.Iterator
    public V next() {
        Map.Entry<K, V> entryD = d();
        if (entryD == null) {
            throw new IllegalStateException();
        }
        a();
        return entryD.getValue();
    }
}
