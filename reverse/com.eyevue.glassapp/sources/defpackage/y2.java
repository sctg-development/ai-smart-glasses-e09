package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class y2<K, V> implements Map.Entry<K, V> {
    @Override // java.util.Map.Entry
    public boolean equals(@tv1 Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        return v3b.equal(getKey(), entry.getKey()) && v3b.equal(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    @kzb
    public abstract K getKey();

    @Override // java.util.Map.Entry
    @kzb
    public abstract V getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    @kzb
    public V setValue(@kzb V value) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
