package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public abstract class l3<K, V> extends lg9.a0<K, V> implements NavigableMap<K, V> {

    public final class b extends lg9.q<K, V> {
        private b() {
        }

        @Override // lg9.q
        public Iterator<Map.Entry<K, V>> l() {
            return l3.this.b();
        }

        @Override // lg9.q
        public NavigableMap<K, V> m() {
            return l3.this;
        }
    }

    public abstract Iterator<Map.Entry<K, V>> b();

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> ceilingEntry(@kzb K key) {
        return tailMap(key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K ceilingKey(@kzb K k) {
        return (K) lg9.s(ceilingEntry(k));
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        return new b();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> firstEntry() {
        return (Map.Entry) f48.getNext(a(), null);
    }

    @Override // java.util.SortedMap
    @kzb
    public K firstKey() {
        Map.Entry<K, V> entryFirstEntry = firstEntry();
        if (entryFirstEntry != null) {
            return entryFirstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> floorEntry(@kzb K key) {
        return headMap(key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K floorKey(@kzb K k) {
        return (K) lg9.s(floorEntry(k));
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tv1
    public abstract V get(@tv1 Object key);

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap<K, V> headMap(@kzb K toKey) {
        return headMap(toKey, false);
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> higherEntry(@kzb K key) {
        return tailMap(key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K higherKey(@kzb K k) {
        return (K) lg9.s(higherEntry(k));
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set<K> keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> lastEntry() {
        return (Map.Entry) f48.getNext(b(), null);
    }

    @Override // java.util.SortedMap
    @kzb
    public K lastKey() {
        Map.Entry<K, V> entryLastEntry = lastEntry();
        if (entryLastEntry != null) {
            return entryLastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> lowerEntry(@kzb K key) {
        return headMap(key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K lowerKey(@kzb K k) {
        return (K) lg9.s(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        return new lg9.e0(this);
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> pollFirstEntry() {
        return (Map.Entry) f48.h(a());
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> pollLastEntry() {
        return (Map.Entry) f48.h(b());
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap<K, V> subMap(@kzb K fromKey, @kzb K toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap<K, V> tailMap(@kzb K fromKey) {
        return tailMap(fromKey, true);
    }
}
