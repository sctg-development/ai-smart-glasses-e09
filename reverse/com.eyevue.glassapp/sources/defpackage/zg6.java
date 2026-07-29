package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public abstract class zg6<K, V> extends th6<K, V> implements NavigableMap<K, V> {

    public class a extends lg9.q<K, V> {

        /* JADX INFO: renamed from: zg6$a$a, reason: collision with other inner class name */
        public class C0819a implements Iterator<Map.Entry<K, V>> {

            @tv1
            public Map.Entry<K, V> a = null;

            @tv1
            public Map.Entry<K, V> b;

            public C0819a() {
                this.b = a.this.m().lastEntry();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b != null;
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.a == null) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                a.this.m().remove(this.a.getKey());
                this.a = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                Map.Entry<K, V> entry = this.b;
                if (entry == null) {
                    throw new NoSuchElementException();
                }
                this.a = entry;
                this.b = a.this.m().lowerEntry(this.b.getKey());
                return entry;
            }
        }

        public a() {
        }

        @Override // lg9.q
        public Iterator<Map.Entry<K, V>> l() {
            return new C0819a();
        }

        @Override // lg9.q
        public NavigableMap<K, V> m() {
            return zg6.this;
        }
    }

    public class b extends lg9.e0<K, V> {
        public b() {
            super(zg6.this);
        }
    }

    @tv1
    public Map.Entry<K, V> A(@kzb K key) {
        return headMap(key, false).lastEntry();
    }

    @tv1
    public K B(@kzb K k) {
        return (K) lg9.s(lowerEntry(k));
    }

    @tv1
    public Map.Entry<K, V> C() {
        return (Map.Entry) f48.h(entrySet().iterator());
    }

    @tv1
    public Map.Entry<K, V> D() {
        return (Map.Entry) f48.h(descendingMap().entrySet().iterator());
    }

    public SortedMap<K, V> E(@kzb K fromKey) {
        return tailMap(fromKey, true);
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> ceilingEntry(@kzb K key) {
        return m().ceilingEntry(key);
    }

    @Override // java.util.NavigableMap
    @tv1
    public K ceilingKey(@kzb K key) {
        return m().ceilingKey(key);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return m().descendingKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        return m().descendingMap();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> firstEntry() {
        return m().firstEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> floorEntry(@kzb K key) {
        return m().floorEntry(key);
    }

    @Override // java.util.NavigableMap
    @tv1
    public K floorKey(@kzb K key) {
        return m().floorKey(key);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(@kzb K toKey, boolean inclusive) {
        return m().headMap(toKey, inclusive);
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> higherEntry(@kzb K key) {
        return m().higherEntry(key);
    }

    @Override // java.util.NavigableMap
    @tv1
    public K higherKey(@kzb K key) {
        return m().higherKey(key);
    }

    @Override // defpackage.th6
    public SortedMap<K, V> l(@kzb K fromKey, @kzb K toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> lastEntry() {
        return m().lastEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> lowerEntry(@kzb K key) {
        return m().lowerEntry(key);
    }

    @Override // java.util.NavigableMap
    @tv1
    public K lowerKey(@kzb K key) {
        return m().lowerKey(key);
    }

    @Override // defpackage.th6
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract NavigableMap<K, V> m();

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        return m().navigableKeySet();
    }

    @tv1
    public Map.Entry<K, V> o(@kzb K key) {
        return tailMap(key, true).firstEntry();
    }

    @tv1
    public K p(@kzb K k) {
        return (K) lg9.s(ceilingEntry(k));
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> pollFirstEntry() {
        return m().pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> pollLastEntry() {
        return m().pollLastEntry();
    }

    public NavigableSet<K> q() {
        return descendingMap().navigableKeySet();
    }

    @tv1
    public Map.Entry<K, V> r() {
        return (Map.Entry) e48.getFirst(entrySet(), null);
    }

    public K s() {
        Map.Entry<K, V> entryFirstEntry = firstEntry();
        if (entryFirstEntry != null) {
            return entryFirstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
        return m().subMap(fromKey, fromInclusive, toKey, toInclusive);
    }

    @tv1
    public Map.Entry<K, V> t(@kzb K key) {
        return headMap(key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(@kzb K fromKey, boolean inclusive) {
        return m().tailMap(fromKey, inclusive);
    }

    @tv1
    public K u(@kzb K k) {
        return (K) lg9.s(floorEntry(k));
    }

    public SortedMap<K, V> v(@kzb K toKey) {
        return headMap(toKey, false);
    }

    @tv1
    public Map.Entry<K, V> w(@kzb K key) {
        return tailMap(key, false).firstEntry();
    }

    @tv1
    public K x(@kzb K k) {
        return (K) lg9.s(higherEntry(k));
    }

    @tv1
    public Map.Entry<K, V> y() {
        return (Map.Entry) e48.getFirst(descendingMap().entrySet(), null);
    }

    public K z() {
        Map.Entry<K, V> entryLastEntry = lastEntry();
        if (entryLastEntry != null) {
            return entryLastEntry.getKey();
        }
        throw new NoSuchElementException();
    }
}
