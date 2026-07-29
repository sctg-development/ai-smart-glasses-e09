package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class wg6<K, V> extends ch6 implements ena<K, V> {
    public Map<K, Collection<V>> asMap() {
        return m().asMap();
    }

    public void clear() {
        m().clear();
    }

    @Override // defpackage.ena
    public boolean containsEntry(@tv1 Object key, @tv1 Object value) {
        return m().containsEntry(key, value);
    }

    @Override // defpackage.ena
    public boolean containsKey(@tv1 Object key) {
        return m().containsKey(key);
    }

    @Override // defpackage.ena
    public boolean containsValue(@tv1 Object value) {
        return m().containsValue(value);
    }

    @Override // defpackage.ch6
    /* JADX INFO: renamed from: delegate */
    public abstract ena<K, V> m();

    public Collection<Map.Entry<K, V>> entries() {
        return m().entries();
    }

    @Override // defpackage.ena
    public boolean equals(@tv1 Object object) {
        return object == this || m().equals(object);
    }

    public Collection<V> get(@kzb K key) {
        return m().get(key);
    }

    @Override // defpackage.ena
    public int hashCode() {
        return m().hashCode();
    }

    @Override // defpackage.ena
    public boolean isEmpty() {
        return m().isEmpty();
    }

    public Set<K> keySet() {
        return m().keySet();
    }

    public nna<K> keys() {
        return m().keys();
    }

    @vn1
    public boolean put(@kzb K key, @kzb V value) {
        return m().put(key, value);
    }

    @vn1
    public boolean putAll(@kzb K key, Iterable<? extends V> values) {
        return m().putAll(key, values);
    }

    @vn1
    public boolean remove(@tv1 Object key, @tv1 Object value) {
        return m().remove(key, value);
    }

    @vn1
    public Collection<V> removeAll(@tv1 Object key) {
        return m().removeAll(key);
    }

    @vn1
    public Collection<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return m().replaceValues(key, values);
    }

    @Override // defpackage.ena
    public int size() {
        return m().size();
    }

    public Collection<V> values() {
        return m().values();
    }

    @vn1
    public boolean putAll(ena<? extends K, ? extends V> multimap) {
        return m().putAll(multimap);
    }
}
