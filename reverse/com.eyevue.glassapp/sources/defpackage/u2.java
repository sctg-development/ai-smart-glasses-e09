package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class u2<K, V> extends f3<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    public transient Map<K, Collection<V>> f;
    public transient int m;

    public class a extends u2<K, V>.d<V> {
        public a() {
            super();
        }

        @Override // u2.d
        @kzb
        public V a(@kzb K key, @kzb V value) {
            return value;
        }
    }

    public class b extends u2<K, V>.d<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // u2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(@kzb K key, @kzb V value) {
            return lg9.immutableEntry(key, value);
        }
    }

    public class c extends lg9.r0<K, Collection<V>> {
        public final transient Map<K, Collection<V>> d;

        public class a extends lg9.s<K, Collection<V>> {
            public a() {
            }

            @Override // lg9.s
            public Map<K, Collection<V>> a() {
                return c.this;
            }

            @Override // lg9.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tv1 Object o) {
                return p82.d(c.this.d.entrySet(), o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // lg9.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object o) {
                if (!contains(o)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o;
                Objects.requireNonNull(entry);
                u2.this.removeValuesForKey(entry.getKey());
                return true;
            }
        }

        public class b implements Iterator<Map.Entry<K, Collection<V>>> {
            public final Iterator<Map.Entry<K, Collection<V>>> a;

            @tv1
            public Collection<V> b;

            public b() {
                this.a = c.this.d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                bqc.checkState(this.b != null, "no calls to next() since the last call to remove()");
                this.a.remove();
                u2.m(u2.this, this.b.size());
                this.b.clear();
                this.b = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.a.next();
                this.b = next.getValue();
                return c.this.b(next);
            }
        }

        public c(Map<K, Collection<V>> submap) {
            this.d = submap;
        }

        public Map.Entry<K, Collection<V>> b(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return lg9.immutableEntry(key, u2.this.w(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.d == u2.this.f) {
                u2.this.clear();
            } else {
                f48.b(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return lg9.x(this.d, key);
        }

        @Override // lg9.r0
        public Set<Map.Entry<K, Collection<V>>> createEntrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@tv1 Object object) {
            return this == object || this.d.equals(object);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.d.hashCode();
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return u2.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.d.toString();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Collection<V> get(@tv1 Object key) {
            Collection<V> collection = (Collection) lg9.y(this.d, key);
            if (collection == null) {
                return null;
            }
            return u2.this.w(key, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Collection<V> remove(@tv1 Object key) {
            Collection<V> collectionRemove = this.d.remove(key);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionP = u2.this.p();
            collectionP.addAll(collectionRemove);
            u2.m(u2.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionP;
        }
    }

    public abstract class d<T> implements Iterator<T> {
        public final Iterator<Map.Entry<K, Collection<V>>> a;

        @tv1
        public K b = null;

        @tv1
        public Collection<V> c = null;
        public Iterator<V> d = f48.f();

        public d() {
            this.a = u2.this.f.entrySet().iterator();
        }

        public abstract T a(@kzb K key, @kzb V value);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.d.hasNext();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            if (!this.d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.a.next();
                this.b = next.getKey();
                Collection<V> value = next.getValue();
                this.c = value;
                this.d = value.iterator();
            }
            return a(w1b.a(this.b), this.d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.d.remove();
            Collection<V> collection = this.c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.a.remove();
            }
            u2.k(u2.this);
        }
    }

    public class e extends lg9.b0<K, Collection<V>> {

        public class a implements Iterator<K> {

            @tv1
            public Map.Entry<K, Collection<V>> a;
            public final /* synthetic */ Iterator b;
            public final /* synthetic */ e c;

            public a(final e this$1, final Iterator val$entryIterator) {
                this.b = val$entryIterator;
                this.c = this$1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            @kzb
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.b.next();
                this.a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                bqc.checkState(this.a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.a.getValue();
                this.b.remove();
                u2.m(u2.this, value.size());
                value.clear();
                this.a = null;
            }
        }

        public e(final Map<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f48.b(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c) {
            return b().keySet().containsAll(c);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object object) {
            return this == object || b().keySet().equals(object);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return b().keySet().hashCode();
        }

        @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, b().entrySet().iterator());
        }

        @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object key) {
            int size;
            Collection<V> collectionRemove = b().remove(key);
            if (collectionRemove != null) {
                size = collectionRemove.size();
                collectionRemove.clear();
                u2.m(u2.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    public final class f extends u2<K, V>.i implements NavigableMap<K, Collection<V>> {
        public f(NavigableMap<K, Collection<V>> submap) {
            super(submap);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> ceilingEntry(@kzb K key) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = d().ceilingEntry(key);
            if (entryCeilingEntry == null) {
                return null;
            }
            return b(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K ceilingKey(@kzb K key) {
            return d().ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(d().descendingMap());
        }

        @Override // u2.i, lg9.r0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> createKeySet() {
            return new g(d());
        }

        @tv1
        public Map.Entry<K, Collection<V>> f(Iterator<Map.Entry<K, Collection<V>>> entryIterator) {
            if (!entryIterator.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = entryIterator.next();
            Collection<V> collectionP = u2.this.p();
            collectionP.addAll(next.getValue());
            entryIterator.remove();
            return lg9.immutableEntry(next.getKey(), u2.this.v(collectionP));
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = d().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return b(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> floorEntry(@kzb K key) {
            Map.Entry<K, Collection<V>> entryFloorEntry = d().floorEntry(key);
            if (entryFloorEntry == null) {
                return null;
            }
            return b(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K floorKey(@kzb K key) {
            return d().floorKey(key);
        }

        @Override // u2.i
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) super.d();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> higherEntry(@kzb K key) {
            Map.Entry<K, Collection<V>> entryHigherEntry = d().higherEntry(key);
            if (entryHigherEntry == null) {
                return null;
            }
            return b(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K higherKey(@kzb K key) {
            return d().higherKey(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = d().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return b(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> lowerEntry(@kzb K key) {
            Map.Entry<K, Collection<V>> entryLowerEntry = d().lowerEntry(key);
            if (entryLowerEntry == null) {
                return null;
            }
            return b(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K lowerKey(@kzb K key) {
            return d().lowerKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return f(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return f(descendingMap().entrySet().iterator());
        }

        @Override // u2.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(@kzb K toKey) {
            return headMap(toKey, false);
        }

        @Override // u2.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(@kzb K fromKey, @kzb K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // u2.i, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(@kzb K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(@kzb K toKey, boolean inclusive) {
            return new f(d().headMap(toKey, inclusive));
        }

        @Override // u2.i, u2.c, lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
            return new f(d().subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(@kzb K fromKey, boolean inclusive) {
            return new f(d().tailMap(fromKey, inclusive));
        }
    }

    public final class g extends u2<K, V>.j implements NavigableSet<K> {
        public g(NavigableMap<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // u2.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableSet
        @tv1
        public K ceiling(@kzb K k) {
            return b().ceilingKey(k);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(b().descendingMap());
        }

        @Override // java.util.NavigableSet
        @tv1
        public K floor(@kzb K k) {
            return b().floorKey(k);
        }

        @Override // java.util.NavigableSet
        @tv1
        public K higher(@kzb K k) {
            return b().higherKey(k);
        }

        @Override // java.util.NavigableSet
        @tv1
        public K lower(@kzb K k) {
            return b().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        @tv1
        public K pollFirst() {
            return (K) f48.h(iterator());
        }

        @Override // java.util.NavigableSet
        @tv1
        public K pollLast() {
            return (K) f48.h(descendingIterator());
        }

        @Override // u2.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> headSet(@kzb K toElement) {
            return headSet(toElement, false);
        }

        @Override // u2.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> subSet(@kzb K fromElement, @kzb K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // u2.j, java.util.SortedSet, java.util.NavigableSet
        public NavigableSet<K> tailSet(@kzb K fromElement) {
            return tailSet(fromElement, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(@kzb K toElement, boolean inclusive) {
            return new g(b().headMap(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(@kzb K fromElement, boolean fromInclusive, @kzb K toElement, boolean toInclusive) {
            return new g(b().subMap(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(@kzb K fromElement, boolean inclusive) {
            return new g(b().tailMap(fromElement, inclusive));
        }
    }

    public class h extends u2<K, V>.l implements RandomAccess {
        public h(K key, @tv1 List<V> delegate, u2<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }
    }

    public class i extends u2<K, V>.c implements SortedMap<K, Collection<V>> {

        @tv1
        public SortedSet<K> f;

        public i(SortedMap<K, Collection<V>> submap) {
            super(submap);
        }

        @Override // lg9.r0
        /* JADX INFO: renamed from: c */
        public SortedSet<K> createKeySet() {
            return new j(d());
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        public SortedMap<K, Collection<V>> d() {
            return (SortedMap) this.d;
        }

        @Override // java.util.SortedMap
        @kzb
        public K firstKey() {
            return d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(@kzb K toKey) {
            return new i(d().headMap(toKey));
        }

        @Override // java.util.SortedMap
        @kzb
        public K lastKey() {
            return d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(@kzb K fromKey, @kzb K toKey) {
            return new i(d().subMap(fromKey, toKey));
        }

        public SortedMap<K, Collection<V>> tailMap(@kzb K fromKey) {
            return new i(d().tailMap(fromKey));
        }

        @Override // u2.c, lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetCreateKeySet = createKeySet();
            this.f = sortedSetCreateKeySet;
            return sortedSetCreateKeySet;
        }
    }

    public class j extends u2<K, V>.e implements SortedSet<K> {
        public j(SortedMap<K, Collection<V>> subMap) {
            super(subMap);
        }

        public SortedMap<K, Collection<V>> b() {
            return (SortedMap) super.b();
        }

        @Override // java.util.SortedSet
        @tv1
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedSet
        @kzb
        public K first() {
            return b().firstKey();
        }

        public SortedSet<K> headSet(@kzb K toElement) {
            return new j(b().headMap(toElement));
        }

        @Override // java.util.SortedSet
        @kzb
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(@kzb K fromElement, @kzb K toElement) {
            return new j(b().subMap(fromElement, toElement));
        }

        public SortedSet<K> tailSet(@kzb K fromElement) {
            return new j(b().tailMap(fromElement));
        }
    }

    public class m extends u2<K, V>.o implements NavigableSet<V> {
        public m(K key, @tv1 NavigableSet<V> delegate, u2<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        private NavigableSet<V> wrap(NavigableSet<V> wrapped) {
            return new m(this.a, wrapped, b() == null ? this : b());
        }

        @Override // java.util.NavigableSet
        @tv1
        public V ceiling(@kzb V v) {
            return g().ceiling(v);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(g().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return wrap(g().descendingSet());
        }

        @Override // java.util.NavigableSet
        @tv1
        public V floor(@kzb V v) {
            return g().floor(v);
        }

        @Override // u2.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableSet<V> g() {
            return (NavigableSet) super.g();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(@kzb V toElement, boolean inclusive) {
            return wrap(g().headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        @tv1
        public V higher(@kzb V v) {
            return g().higher(v);
        }

        @Override // java.util.NavigableSet
        @tv1
        public V lower(@kzb V v) {
            return g().lower(v);
        }

        @Override // java.util.NavigableSet
        @tv1
        public V pollFirst() {
            return (V) f48.h(iterator());
        }

        @Override // java.util.NavigableSet
        @tv1
        public V pollLast() {
            return (V) f48.h(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(@kzb V fromElement, boolean fromInclusive, @kzb V toElement, boolean toInclusive) {
            return wrap(g().subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(@kzb V fromElement, boolean inclusive) {
            return wrap(g().tailSet(fromElement, inclusive));
        }
    }

    public class n extends u2<K, V>.k implements Set<V> {
        public n(K key, Set<V> delegate) {
            super(key, delegate, null);
        }

        @Override // u2.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            if (c.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zC = sne.c((Set) this.b, c);
            if (zC) {
                u2.l(u2.this, this.b.size() - size);
                f();
            }
            return zC;
        }
    }

    public class o extends u2<K, V>.k implements SortedSet<V> {
        public o(K key, @tv1 SortedSet<V> delegate, u2<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        @Override // java.util.SortedSet
        @tv1
        public Comparator<? super V> comparator() {
            return g().comparator();
        }

        @Override // java.util.SortedSet
        @kzb
        public V first() {
            e();
            return g().first();
        }

        public SortedSet<V> g() {
            return (SortedSet) c();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(@kzb V toElement) {
            e();
            return new o(d(), g().headSet(toElement), b() == null ? this : b());
        }

        @Override // java.util.SortedSet
        @kzb
        public V last() {
            e();
            return g().last();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(@kzb V fromElement, @kzb V toElement) {
            e();
            return new o(d(), g().subSet(fromElement, toElement), b() == null ? this : b());
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(@kzb V fromElement) {
            e();
            return new o(d(), g().tailSet(fromElement), b() == null ? this : b());
        }
    }

    public u2(Map<K, Collection<V>> map) {
        bqc.checkArgument(map.isEmpty());
        this.f = map;
    }

    private Collection<V> getOrCreateCollection(@kzb K key) {
        Collection<V> collection = this.f.get(key);
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionQ = q(key);
        this.f.put(key, collectionQ);
        return collectionQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> iteratorOrListIterator(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public static /* synthetic */ int j(u2 u2Var) {
        int i2 = u2Var.m;
        u2Var.m = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int k(u2 u2Var) {
        int i2 = u2Var.m;
        u2Var.m = i2 - 1;
        return i2;
    }

    public static /* synthetic */ int l(u2 u2Var, int i2) {
        int i3 = u2Var.m + i2;
        u2Var.m = i3;
        return i3;
    }

    public static /* synthetic */ int m(u2 u2Var, int i2) {
        int i3 = u2Var.m - i2;
        u2Var.m = i3;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValuesForKey(@tv1 Object key) {
        Collection collection = (Collection) lg9.z(this.f, key);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.m -= size;
        }
    }

    @Override // defpackage.f3
    public Map<K, Collection<V>> a() {
        return new c(this.f);
    }

    @Override // defpackage.f3
    public Collection<Map.Entry<K, V>> b() {
        return this instanceof one ? new f3.b() : new f3.a();
    }

    @Override // defpackage.f3
    public Set<K> c() {
        return new e(this.f);
    }

    @Override // defpackage.ena
    public void clear() {
        Iterator<Collection<V>> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f.clear();
        this.m = 0;
    }

    @Override // defpackage.ena
    public boolean containsKey(@tv1 Object key) {
        return this.f.containsKey(key);
    }

    @Override // defpackage.f3
    public nna<K> d() {
        return new hna.g(this);
    }

    @Override // defpackage.f3
    public Collection<V> e() {
        return new f3.c();
    }

    @Override // defpackage.f3, defpackage.ena
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // defpackage.f3
    public Iterator<Map.Entry<K, V>> f() {
        return new b();
    }

    @Override // defpackage.f3
    public Iterator<V> g() {
        return new a();
    }

    @Override // defpackage.ena
    public Collection<V> get(@kzb K key) {
        Collection<V> collectionQ = this.f.get(key);
        if (collectionQ == null) {
            collectionQ = q(key);
        }
        return w(key, collectionQ);
    }

    public Map<K, Collection<V>> o() {
        return this.f;
    }

    public abstract Collection<V> p();

    @Override // defpackage.f3, defpackage.ena
    public boolean put(@kzb K key, @kzb V value) {
        Collection<V> collection = this.f.get(key);
        if (collection != null) {
            if (!collection.add(value)) {
                return false;
            }
            this.m++;
            return true;
        }
        Collection<V> collectionQ = q(key);
        if (!collectionQ.add(value)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.m++;
        this.f.put(key, collectionQ);
        return true;
    }

    public Collection<V> q(@kzb K key) {
        return p();
    }

    public final Map<K, Collection<V>> r() {
        Map<K, Collection<V>> map = this.f;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f) : new c(this.f);
    }

    @Override // defpackage.ena
    public Collection<V> removeAll(@tv1 Object obj) {
        Collection<V> collectionRemove = this.f.remove(obj);
        if (collectionRemove == null) {
            return t();
        }
        Collection collectionP = p();
        collectionP.addAll(collectionRemove);
        this.m -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) v(collectionP);
    }

    @Override // defpackage.f3, defpackage.ena
    public Collection<V> replaceValues(@kzb K k2, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(k2);
        }
        Collection<V> orCreateCollection = getOrCreateCollection(k2);
        Collection<V> collectionP = p();
        collectionP.addAll(orCreateCollection);
        this.m -= orCreateCollection.size();
        orCreateCollection.clear();
        while (it.hasNext()) {
            if (orCreateCollection.add(it.next())) {
                this.m++;
            }
        }
        return (Collection<V>) v(collectionP);
    }

    public final Set<K> s() {
        Map<K, Collection<V>> map = this.f;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f) : new e(this.f);
    }

    @Override // defpackage.ena
    public int size() {
        return this.m;
    }

    public Collection<V> t() {
        return (Collection<V>) v(p());
    }

    public final void u(Map<K, Collection<V>> map) {
        this.f = map;
        this.m = 0;
        for (Collection<V> collection : map.values()) {
            bqc.checkArgument(!collection.isEmpty());
            this.m += collection.size();
        }
    }

    public <E> Collection<E> v(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // defpackage.f3, defpackage.ena
    public Collection<V> values() {
        return super.values();
    }

    public Collection<V> w(@kzb K key, Collection<V> collection) {
        return new k(key, collection, null);
    }

    public final List<V> x(@kzb K key, List<V> list, @tv1 u2<K, V>.k ancestor) {
        return list instanceof RandomAccess ? new h(key, list, ancestor) : new l(key, list, ancestor);
    }

    public class k extends AbstractCollection<V> {

        @kzb
        public final K a;
        public Collection<V> b;

        @tv1
        public final u2<K, V>.k c;

        @tv1
        public final Collection<V> d;

        public k(K key, @tv1 Collection<V> delegate, u2<K, V>.k ancestor) {
            this.a = key;
            this.b = delegate;
            this.c = ancestor;
            this.d = ancestor == null ? null : ancestor.c();
        }

        public void a() {
            u2<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.a();
            } else {
                u2.this.f.put(this.a, this.b);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(@kzb V value) {
            e();
            boolean zIsEmpty = this.b.isEmpty();
            boolean zAdd = this.b.add(value);
            if (zAdd) {
                u2.j(u2.this);
                if (zIsEmpty) {
                    a();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.b.addAll(collection);
            if (zAddAll) {
                u2.l(u2.this, this.b.size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        @tv1
        public u2<K, V>.k b() {
            return this.c;
        }

        public Collection<V> c() {
            return this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.b.clear();
            u2.m(u2.this, size);
            f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            e();
            return this.b.contains(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> c) {
            e();
            return this.b.containsAll(c);
        }

        @kzb
        public K d() {
            return this.a;
        }

        public void e() {
            Collection<V> collection;
            u2<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.e();
                if (this.c.c() != this.d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.b.isEmpty() || (collection = (Collection) u2.this.f.get(this.a)) == null) {
                    return;
                }
                this.b = collection;
            }
        }

        @Override // java.util.Collection
        public boolean equals(@tv1 Object object) {
            if (object == this) {
                return true;
            }
            e();
            return this.b.equals(object);
        }

        public void f() {
            u2<K, V>.k kVar = this.c;
            if (kVar != null) {
                kVar.f();
            } else if (this.b.isEmpty()) {
                u2.this.f.remove(this.a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            e();
            return this.b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            e();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tv1 Object o) {
            e();
            boolean zRemove = this.b.remove(o);
            if (zRemove) {
                u2.k(u2.this);
                f();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            if (c.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.b.removeAll(c);
            if (zRemoveAll) {
                u2.l(u2.this, this.b.size() - size);
                f();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            bqc.checkNotNull(c);
            int size = size();
            boolean zRetainAll = this.b.retainAll(c);
            if (zRetainAll) {
                u2.l(u2.this, this.b.size() - size);
                f();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            e();
            return this.b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            e();
            return this.b.toString();
        }

        public class a implements Iterator<V> {
            public final Iterator<V> a;
            public final Collection<V> b;

            public a() {
                Collection<V> collection = k.this.b;
                this.b = collection;
                this.a = u2.iteratorOrListIterator(collection);
            }

            public Iterator<V> a() {
                b();
                return this.a;
            }

            public void b() {
                k.this.e();
                if (k.this.b != this.b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            @kzb
            public V next() {
                b();
                return this.a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
                u2.k(u2.this);
                k.this.f();
            }

            public a(Iterator<V> delegateIterator) {
                this.b = k.this.b;
                this.a = delegateIterator;
            }
        }
    }

    public class l extends u2<K, V>.k implements List<V> {

        public class a extends u2<K, V>.k.a implements ListIterator<V> {
            public a() {
                super();
            }

            private ListIterator<V> getDelegateListIterator() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(@kzb V value) {
                boolean zIsEmpty = l.this.isEmpty();
                getDelegateListIterator().add(value);
                u2.j(u2.this);
                if (zIsEmpty) {
                    l.this.a();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return getDelegateListIterator().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return getDelegateListIterator().nextIndex();
            }

            @Override // java.util.ListIterator
            @kzb
            public V previous() {
                return getDelegateListIterator().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return getDelegateListIterator().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(@kzb V value) {
                getDelegateListIterator().set(value);
            }

            public a(int index) {
                super(l.this.g().listIterator(index));
            }
        }

        public l(K key, @tv1 List<V> delegate, u2<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        @Override // java.util.List
        public void add(int index, @kzb V element) {
            e();
            boolean zIsEmpty = c().isEmpty();
            g().add(index, element);
            u2.j(u2.this);
            if (zIsEmpty) {
                a();
            }
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends V> c) {
            if (c.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = g().addAll(index, c);
            if (zAddAll) {
                u2.l(u2.this, c().size() - size);
                if (size == 0) {
                    a();
                }
            }
            return zAddAll;
        }

        public List<V> g() {
            return (List) c();
        }

        @Override // java.util.List
        @kzb
        public V get(int index) {
            e();
            return g().get(index);
        }

        @Override // java.util.List
        public int indexOf(@tv1 Object o) {
            e();
            return g().indexOf(o);
        }

        @Override // java.util.List
        public int lastIndexOf(@tv1 Object o) {
            e();
            return g().lastIndexOf(o);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            e();
            return new a();
        }

        @Override // java.util.List
        @kzb
        public V remove(int index) {
            e();
            V vRemove = g().remove(index);
            u2.k(u2.this);
            f();
            return vRemove;
        }

        @Override // java.util.List
        @kzb
        public V set(int index, @kzb V element) {
            e();
            return g().set(index, element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int fromIndex, int toIndex) {
            e();
            return u2.this.x(d(), g().subList(fromIndex, toIndex), b() == null ? this : b());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int index) {
            e();
            return new a(index);
        }
    }
}
