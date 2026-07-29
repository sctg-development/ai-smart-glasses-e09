package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface gz0<K, V> extends Map<K, V> {
    @vn1
    @tv1
    V forcePut(@kzb K key, @kzb V value);

    gz0<V, K> inverse();

    @vn1
    @tv1
    V put(@kzb K key, @kzb V value);

    @Override // java.util.Map
    void putAll(Map<? extends K, ? extends V> map);

    @Override // java.util.Map, defpackage.gz0
    Set<V> values();
}
