package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class ug6<K, V> extends ch6 implements Map.Entry<K, V> {
    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a */
    public abstract Map.Entry<K, V> m();

    public boolean b(@tv1 Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        return v3b.equal(getKey(), entry.getKey()) && v3b.equal(getValue(), entry.getValue());
    }

    public int c() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public String d() {
        return getKey() + "=" + getValue();
    }

    public boolean equals(@tv1 Object object) {
        return m().equals(object);
    }

    @Override // java.util.Map.Entry
    @kzb
    public K getKey() {
        return m().getKey();
    }

    @kzb
    public V getValue() {
        return m().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return m().hashCode();
    }

    @vn1
    @kzb
    public V setValue(@kzb V value) {
        return m().setValue(value);
    }
}
