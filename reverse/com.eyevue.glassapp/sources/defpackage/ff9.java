package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ff9<K, V> implements Map.Entry<K, V>, cc8 {
    public final K a;
    public final V b;

    public ff9(K k, V v) {
        this.a = k;
        this.b = v;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
