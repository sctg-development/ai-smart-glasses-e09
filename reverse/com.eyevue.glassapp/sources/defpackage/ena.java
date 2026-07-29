package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ma4("Use ImmutableMultimap, HashMultimap, or another implementation")
@np4
public interface ena<K, V> {
    Map<K, Collection<V>> asMap();

    void clear();

    boolean containsEntry(@be2("K") @tv1 Object key, @be2(b15.X4) @tv1 Object value);

    boolean containsKey(@be2("K") @tv1 Object key);

    boolean containsValue(@be2(b15.X4) @tv1 Object value);

    Collection<Map.Entry<K, V>> entries();

    boolean equals(@tv1 Object obj);

    Collection<V> get(@kzb K key);

    int hashCode();

    boolean isEmpty();

    Set<K> keySet();

    nna<K> keys();

    @vn1
    boolean put(@kzb K key, @kzb V value);

    @vn1
    boolean putAll(ena<? extends K, ? extends V> multimap);

    @vn1
    boolean putAll(@kzb K key, Iterable<? extends V> values);

    @vn1
    boolean remove(@be2("K") @tv1 Object key, @be2(b15.X4) @tv1 Object value);

    @vn1
    Collection<V> removeAll(@be2("K") @tv1 Object key);

    @vn1
    Collection<V> replaceValues(@kzb K key, Iterable<? extends V> values);

    int size();

    Collection<V> values();
}
