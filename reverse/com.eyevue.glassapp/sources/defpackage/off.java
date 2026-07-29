package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class off<K, V> extends nff<K, V> implements Iterator<K>, fc8 {
    public off(@dza r7f<K, V> r7fVar, @dza Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(r7fVar, it);
    }

    @Override // java.util.Iterator
    public K next() {
        Map.Entry<K, V> entryD = d();
        if (entryD == null) {
            throw new IllegalStateException();
        }
        a();
        return entryD.getKey();
    }
}
