package defpackage;

import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class qf6<K, V> extends tg6<K, V> implements ConcurrentMap<K, V> {
    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract ConcurrentMap<K, V> m();

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    @tv1
    public V putIfAbsent(K key, V value) {
        return m().putIfAbsent(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    public boolean remove(@tv1 Object key, @tv1 Object value) {
        return m().remove(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    @tv1
    public V replace(K key, V value) {
        return m().replace(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @vn1
    public boolean replace(K key, V oldValue, V newValue) {
        return m().replace(key, oldValue, newValue);
    }
}
