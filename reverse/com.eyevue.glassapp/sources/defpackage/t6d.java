package defpackage;

import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@g17
@ma4("Use ImmutableRangeMap or TreeRangeMap")
@np4
public interface t6d<K extends Comparable, V> {
    Map<p6d<K>, V> asDescendingMapOfRanges();

    Map<p6d<K>, V> asMapOfRanges();

    void clear();

    boolean equals(@tv1 Object o);

    @tv1
    V get(K key);

    @tv1
    Map.Entry<p6d<K>, V> getEntry(K key);

    int hashCode();

    void put(p6d<K> range, V value);

    void putAll(t6d<K, ? extends V> rangeMap);

    void putCoalescing(p6d<K> range, V value);

    void remove(p6d<K> range);

    p6d<K> span();

    t6d<K, V> subRangeMap(p6d<K> range);

    String toString();
}
