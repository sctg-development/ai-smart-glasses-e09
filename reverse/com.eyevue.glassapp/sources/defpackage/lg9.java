package defpackage;

import com.tencent.mmkv.MMKVContentProvider;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class lg9 {

    /* JADX INFO: Add missing generic type declarations: [V1, V2] */
    public class a<V1, V2> implements bn6<V1, V2> {
        public final /* synthetic */ t a;
        public final /* synthetic */ Object b;

        public a(final t val$transformer, final Object val$key) {
            this.a = val$transformer;
            this.b = val$key;
        }

        @Override // defpackage.bn6
        @kzb
        public V2 apply(@kzb V1 v1) {
            return (V2) this.a.transformEntry(this.b, v1);
        }
    }

    public static abstract class a0<K, V> extends AbstractMap<K, V> {

        public class a extends s<K, V> {
            public a() {
            }

            @Override // lg9.s
            public Map<K, V> a() {
                return a0.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return a0.this.a();
            }
        }

        public abstract Iterator<Map.Entry<K, V>> a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            f48.b(a());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public abstract int size();
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    public class b<K, V1, V2> implements bn6<Map.Entry<K, V1>, V2> {
        public final /* synthetic */ t a;

        public b(final t val$transformer) {
            this.a = val$transformer;
        }

        @Override // defpackage.bn6
        @kzb
        public V2 apply(Map.Entry<K, V1> entry) {
            return (V2) this.a.transformEntry(entry.getKey(), entry.getValue());
        }
    }

    public static class b0<K, V> extends sne.k<K> {

        @zoh
        public final Map<K, V> a;

        public b0(Map<K, V> map) {
            this.a = (Map) bqc.checkNotNull(map);
        }

        /* JADX INFO: renamed from: a */
        public Map<K, V> b() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            return b().containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return lg9.r(b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            if (!contains(o)) {
                return false;
            }
            b().remove(o);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b().size();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V2] */
    public class c<K, V2> extends y2<K, V2> {
        public final /* synthetic */ Map.Entry a;
        public final /* synthetic */ t b;

        public c(final Map.Entry val$entry, final t val$transformer) {
            this.a = val$entry;
            this.b = val$transformer;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K getKey() {
            return (K) this.a.getKey();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V2 getValue() {
            return (V2) this.b.transformEntry(this.a.getKey(), this.a.getValue());
        }
    }

    public static class c0<K, V> implements cf9<K, V> {
        public final Map<K, V> a;
        public final Map<K, V> b;
        public final Map<K, V> c;
        public final Map<K, cf9.a<V>> d;

        public c0(Map<K, V> onlyOnLeft, Map<K, V> onlyOnRight, Map<K, V> onBoth, Map<K, cf9.a<V>> differences) {
            this.a = lg9.unmodifiableMap(onlyOnLeft);
            this.b = lg9.unmodifiableMap(onlyOnRight);
            this.c = lg9.unmodifiableMap(onBoth);
            this.d = lg9.unmodifiableMap(differences);
        }

        @Override // defpackage.cf9
        public boolean areEqual() {
            return this.a.isEmpty() && this.b.isEmpty() && this.d.isEmpty();
        }

        @Override // defpackage.cf9
        public Map<K, cf9.a<V>> entriesDiffering() {
            return this.d;
        }

        @Override // defpackage.cf9
        public Map<K, V> entriesInCommon() {
            return this.c;
        }

        @Override // defpackage.cf9
        public Map<K, V> entriesOnlyOnLeft() {
            return this.a;
        }

        @Override // defpackage.cf9
        public Map<K, V> entriesOnlyOnRight() {
            return this.b;
        }

        @Override // defpackage.cf9
        public boolean equals(@tv1 Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof cf9)) {
                return false;
            }
            cf9 cf9Var = (cf9) object;
            return entriesOnlyOnLeft().equals(cf9Var.entriesOnlyOnLeft()) && entriesOnlyOnRight().equals(cf9Var.entriesOnlyOnRight()) && entriesInCommon().equals(cf9Var.entriesInCommon()) && entriesDiffering().equals(cf9Var.entriesDiffering());
        }

        @Override // defpackage.cf9
        public int hashCode() {
            return v3b.hashCode(entriesOnlyOnLeft(), entriesOnlyOnRight(), entriesInCommon(), entriesDiffering());
        }

        public String toString() {
            if (areEqual()) {
                return "equal";
            }
            StringBuilder sb = new StringBuilder("not equal");
            if (!this.a.isEmpty()) {
                sb.append(": only on left=");
                sb.append(this.a);
            }
            if (!this.b.isEmpty()) {
                sb.append(": only on right=");
                sb.append(this.b);
            }
            if (!this.d.isEmpty()) {
                sb.append(": value differences=");
                sb.append(this.d);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    public class d<K, V1, V2> implements bn6<Map.Entry<K, V1>, Map.Entry<K, V2>> {
        public final /* synthetic */ t a;

        public d(final t val$transformer) {
            this.a = val$transformer;
        }

        @Override // defpackage.bn6
        public Map.Entry<K, V2> apply(final Map.Entry<K, V1> entry) {
            return lg9.B(this.a, entry);
        }
    }

    @g17
    public static final class d0<K, V> extends l3<K, V> {
        public final NavigableSet<K> a;
        public final bn6<? super K, V> b;

        public d0(NavigableSet<K> ks, bn6<? super K, V> vFunction) {
            this.a = (NavigableSet) bqc.checkNotNull(ks);
            this.b = (bn6) bqc.checkNotNull(vFunction);
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<K, V>> a() {
            return lg9.i(this.a, this.b);
        }

        @Override // defpackage.l3
        public Iterator<Map.Entry<K, V>> b() {
            return descendingMap().entrySet().iterator();
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            return this.a.comparator();
        }

        @Override // defpackage.l3, java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return lg9.asMap((NavigableSet) this.a.descendingSet(), (bn6) this.b);
        }

        @Override // defpackage.l3, java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object key) {
            if (p82.d(this.a, key)) {
                return this.b.apply(key);
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@kzb K toKey, boolean inclusive) {
            return lg9.asMap((NavigableSet) this.a.headSet(toKey, inclusive), (bn6) this.b);
        }

        @Override // defpackage.l3, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return lg9.removeOnlyNavigableSet(this.a);
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
            return lg9.asMap((NavigableSet) this.a.subSet(fromKey, fromInclusive, toKey, toInclusive), (bn6) this.b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@kzb K fromKey, boolean inclusive) {
            return lg9.asMap((NavigableSet) this.a.tailSet(fromKey, inclusive), (bn6) this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    public class e<K, V> extends png<Map.Entry<K, V>, K> {
        public e(Iterator backingIterator) {
            super(backingIterator);
        }

        @Override // defpackage.png
        @kzb
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K a(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    @g17
    public static class e0<K, V> extends g0<K, V> implements NavigableSet<K> {
        public e0(NavigableMap<K, V> map) {
            super(map);
        }

        @Override // lg9.g0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap<K, V> b() {
            return (NavigableMap) this.a;
        }

        @Override // java.util.NavigableSet
        @tv1
        public K ceiling(@kzb K e) {
            return a().ceilingKey(e);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return a().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        @tv1
        public K floor(@kzb K e) {
            return a().floorKey(e);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(@kzb K toElement, boolean inclusive) {
            return a().headMap(toElement, inclusive).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        @tv1
        public K higher(@kzb K e) {
            return a().higherKey(e);
        }

        @Override // java.util.NavigableSet
        @tv1
        public K lower(@kzb K e) {
            return a().lowerKey(e);
        }

        @Override // java.util.NavigableSet
        @tv1
        public K pollFirst() {
            return (K) lg9.s(a().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        @tv1
        public K pollLast() {
            return (K) lg9.s(a().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(@kzb K fromElement, boolean fromInclusive, @kzb K toElement, boolean toInclusive) {
            return a().subMap(fromElement, fromInclusive, toElement, toInclusive).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(@kzb K fromElement, boolean inclusive) {
            return a().tailMap(fromElement, inclusive).navigableKeySet();
        }

        @Override // lg9.g0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> headSet(@kzb K toElement) {
            return headSet(toElement, false);
        }

        @Override // lg9.g0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> subSet(@kzb K fromElement, @kzb K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // lg9.g0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> tailSet(@kzb K fromElement) {
            return tailSet(fromElement, true);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    public class f<K, V> extends png<Map.Entry<K, V>, V> {
        public f(Iterator backingIterator) {
            super(backingIterator);
        }

        @Override // defpackage.png
        @kzb
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    public static class f0<K, V> extends o<K, V> implements SortedMap<K, V> {
        public f0(SortedSet<K> set, bn6<? super K, V> function) {
            super(set, function);
        }

        @Override // lg9.o
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> b() {
            return (SortedSet) super.b();
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedMap
        @kzb
        public K firstKey() {
            return b().first();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(@kzb K toKey) {
            return lg9.asMap((SortedSet) b().headSet(toKey), (bn6) this.e);
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return lg9.removeOnlySortedSet(b());
        }

        @Override // java.util.SortedMap
        @kzb
        public K lastKey() {
            return b().last();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(@kzb K fromKey, @kzb K toKey) {
            return lg9.asMap((SortedSet) b().subSet(fromKey, toKey), (bn6) this.e);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(@kzb K fromKey) {
            return lg9.asMap((SortedSet) b().tailSet(fromKey), (bn6) this.e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    public class g<K, V> extends png<K, Map.Entry<K, V>> {
        public final /* synthetic */ bn6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Iterator backingIterator, final bn6 val$function) {
            super(backingIterator);
            this.b = val$function;
        }

        @Override // defpackage.png
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(@kzb final K key) {
            return lg9.immutableEntry(key, this.b.apply(key));
        }
    }

    public static class g0<K, V> extends b0<K, V> implements SortedSet<K> {
        public g0(SortedMap<K, V> map) {
            super(map);
        }

        @Override // lg9.b0
        public SortedMap<K, V> b() {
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
            return new g0(b().headMap(toElement));
        }

        @Override // java.util.SortedSet
        @kzb
        public K last() {
            return b().lastKey();
        }

        public SortedSet<K> subSet(@kzb K fromElement, @kzb K toElement) {
            return new g0(b().subMap(fromElement, toElement));
        }

        public SortedSet<K> tailSet(@kzb K fromElement) {
            return new g0(b().tailMap(fromElement));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class h<E> extends lh6<E> {
        public final /* synthetic */ Set a;

        public h(final Set val$set) {
            this.a = val$set;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean add(@kzb E element) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> es) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<E> m() {
            return this.a;
        }
    }

    public static class h0<K, V> extends c0<K, V> implements z8f<K, V> {
        public h0(SortedMap<K, V> onlyOnLeft, SortedMap<K, V> onlyOnRight, SortedMap<K, V> onBoth, SortedMap<K, cf9.a<V>> differences) {
            super(onlyOnLeft, onlyOnRight, onBoth, differences);
        }

        @Override // lg9.c0, defpackage.cf9
        public SortedMap<K, cf9.a<V>> entriesDiffering() {
            return (SortedMap) super.entriesDiffering();
        }

        @Override // lg9.c0, defpackage.cf9
        public SortedMap<K, V> entriesInCommon() {
            return (SortedMap) super.entriesInCommon();
        }

        @Override // lg9.c0, defpackage.cf9
        public SortedMap<K, V> entriesOnlyOnLeft() {
            return (SortedMap) super.entriesOnlyOnLeft();
        }

        @Override // lg9.c0, defpackage.cf9
        public SortedMap<K, V> entriesOnlyOnRight() {
            return (SortedMap) super.entriesOnlyOnRight();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class i<E> extends vh6<E> {
        public final /* synthetic */ SortedSet a;

        public i(final SortedSet val$set) {
            this.a = val$set;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean add(@kzb E element) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> es) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> headSet(@kzb E toElement) {
            return lg9.removeOnlySortedSet(super.headSet(toElement));
        }

        @Override // defpackage.vh6, defpackage.lh6
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SortedSet<E> m() {
            return this.a;
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> subSet(@kzb E fromElement, @kzb E toElement) {
            return lg9.removeOnlySortedSet(super.subSet(fromElement, toElement));
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> tailSet(@kzb E fromElement) {
            return lg9.removeOnlySortedSet(super.tailSet(fromElement));
        }
    }

    public static class i0<K, V1, V2> extends a0<K, V2> {
        public final Map<K, V1> a;
        public final t<? super K, ? super V1, V2> b;

        public i0(Map<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
            this.a = (Map) bqc.checkNotNull(fromMap);
            this.b = (t) bqc.checkNotNull(transformer);
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<K, V2>> a() {
            return f48.transform(this.a.entrySet().iterator(), lg9.f(this.b));
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.a.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V2 get(@tv1 Object obj) {
            V1 v1 = this.a.get(obj);
            if (v1 != null || this.a.containsKey(obj)) {
                return this.b.transformEntry(obj, (Object) w1b.a(v1));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V2 remove(@tv1 Object obj) {
            if (this.a.containsKey(obj)) {
                return this.b.transformEntry(obj, (Object) w1b.a(this.a.remove(obj)));
            }
            return null;
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new q0(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class j<E> extends ah6<E> {
        public final /* synthetic */ NavigableSet a;

        public j(final NavigableSet val$set) {
            this.a = val$set;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean add(@kzb E element) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> es) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return lg9.removeOnlyNavigableSet(super.descendingSet());
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> headSet(@kzb E toElement) {
            return lg9.removeOnlySortedSet(super.headSet(toElement));
        }

        @Override // defpackage.ah6, defpackage.vh6
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<E> m() {
            return this.a;
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> subSet(@kzb E fromElement, @kzb E toElement) {
            return lg9.removeOnlySortedSet(super.subSet(fromElement, toElement));
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> tailSet(@kzb E fromElement) {
            return lg9.removeOnlySortedSet(super.tailSet(fromElement));
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> headSet(@kzb E toElement, boolean inclusive) {
            return lg9.removeOnlyNavigableSet(super.headSet(toElement, inclusive));
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> subSet(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
            return lg9.removeOnlyNavigableSet(super.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> tailSet(@kzb E fromElement, boolean inclusive) {
            return lg9.removeOnlyNavigableSet(super.tailSet(fromElement, inclusive));
        }
    }

    @g17
    public static class j0<K, V1, V2> extends k0<K, V1, V2> implements NavigableMap<K, V2> {
        public j0(NavigableMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
            super(fromMap, transformer);
        }

        @tv1
        private Map.Entry<K, V2> transformEntry(@tv1 Map.Entry<K, V1> entry) {
            if (entry == null) {
                return null;
            }
            return lg9.B(this.b, entry);
        }

        @Override // lg9.k0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, V1> b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> ceilingEntry(@kzb K key) {
            return transformEntry(b().ceilingEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K ceilingKey(@kzb K key) {
            return b().ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return b().descendingKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> descendingMap() {
            return lg9.transformEntries((NavigableMap) b().descendingMap(), (t) this.b);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> firstEntry() {
            return transformEntry(b().firstEntry());
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> floorEntry(@kzb K key) {
            return transformEntry(b().floorEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K floorKey(@kzb K key) {
            return b().floorKey(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> higherEntry(@kzb K key) {
            return transformEntry(b().higherEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K higherKey(@kzb K key) {
            return b().higherKey(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> lastEntry() {
            return transformEntry(b().lastEntry());
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> lowerEntry(@kzb K key) {
            return transformEntry(b().lowerEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K lowerKey(@kzb K key) {
            return b().lowerKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return b().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> pollFirstEntry() {
            return transformEntry(b().pollFirstEntry());
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V2> pollLastEntry() {
            return transformEntry(b().pollLastEntry());
        }

        @Override // lg9.k0, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, V2> headMap(@kzb K toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
            return lg9.transformEntries((NavigableMap) b().subMap(fromKey, fromInclusive, toKey, toInclusive), (t) this.b);
        }

        @Override // lg9.k0, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, V2> tailMap(@kzb K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> headMap(@kzb K toKey, boolean inclusive) {
            return lg9.transformEntries((NavigableMap) b().headMap(toKey, inclusive), (t) this.b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> tailMap(@kzb K fromKey, boolean inclusive) {
            return lg9.transformEntries((NavigableMap) b().tailMap(fromKey, inclusive), (t) this.b);
        }

        @Override // lg9.k0, java.util.SortedMap, java.util.NavigableMap
        public NavigableMap<K, V2> subMap(@kzb K fromKey, @kzb K toKey) {
            return subMap(fromKey, true, toKey, false);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    public class k<K, V> extends y2<K, V> {
        public final /* synthetic */ Map.Entry a;

        public k(final Map.Entry val$entry) {
            this.a = val$entry;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K getKey() {
            return (K) this.a.getKey();
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V getValue() {
            return (V) this.a.getValue();
        }
    }

    public static class k0<K, V1, V2> extends i0<K, V1, V2> implements SortedMap<K, V2> {
        public k0(SortedMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
            super(fromMap, transformer);
        }

        public SortedMap<K, V1> b() {
            return (SortedMap) this.a;
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedMap
        @kzb
        public K firstKey() {
            return b().firstKey();
        }

        public SortedMap<K, V2> headMap(@kzb K toKey) {
            return lg9.transformEntries((SortedMap) b().headMap(toKey), (t) this.b);
        }

        @Override // java.util.SortedMap
        @kzb
        public K lastKey() {
            return b().lastKey();
        }

        public SortedMap<K, V2> subMap(@kzb K fromKey, @kzb K toKey) {
            return lg9.transformEntries((SortedMap) b().subMap(fromKey, toKey), (t) this.b);
        }

        public SortedMap<K, V2> tailMap(@kzb K fromKey) {
            return lg9.transformEntries((SortedMap) b().tailMap(fromKey), (t) this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    public class l<K, V> extends i3h<Map.Entry<K, V>> {
        public final /* synthetic */ Iterator a;

        public l(final Iterator val$entryIterator) {
            this.a = val$entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            return lg9.C((Map.Entry) this.a.next());
        }
    }

    public static class l0<K, V> extends tg6<K, V> implements gz0<K, V>, Serializable {
        private static final long serialVersionUID = 0;
        public final Map<K, V> a;
        public final gz0<? extends K, ? extends V> b;

        @tv1
        @zpd
        @jm8
        public gz0<V, K> c;

        @tv1
        @jm8
        public transient Set<V> d;

        public l0(gz0<? extends K, ? extends V> delegate, @tv1 gz0<V, K> inverse) {
            this.a = Collections.unmodifiableMap(delegate);
            this.b = delegate;
            this.c = inverse;
        }

        @Override // defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<K, V> m() {
            return this.a;
        }

        @Override // defpackage.gz0
        @tv1
        public V forcePut(@kzb K key, @kzb V value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.gz0
        public gz0<V, K> inverse() {
            gz0<V, K> gz0Var = this.c;
            if (gz0Var != null) {
                return gz0Var;
            }
            l0 l0Var = new l0(this.b.inverse(), this);
            this.c = l0Var;
            return l0Var;
        }

        @Override // defpackage.tg6, java.util.Map, defpackage.gz0
        public Set<V> values() {
            Set<V> set = this.d;
            if (set != null) {
                return set;
            }
            Set<V> setUnmodifiableSet = Collections.unmodifiableSet(this.b.values());
            this.d = setUnmodifiableSet;
            return setUnmodifiableSet;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    public class m<K, V1, V2> implements t<K, V1, V2> {
        public final /* synthetic */ bn6 a;

        public m(final bn6 val$function) {
            this.a = val$function;
        }

        @Override // lg9.t
        @kzb
        public V2 transformEntry(@kzb K k, @kzb V1 v1) {
            return (V2) this.a.apply(v1);
        }
    }

    public static class m0<K, V> extends pf6<Map.Entry<K, V>> {
        public final Collection<Map.Entry<K, V>> a;

        public m0(Collection<Map.Entry<K, V>> entries) {
            this.a = entries;
        }

        @Override // defpackage.pf6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Collection<Map.Entry<K, V>> m() {
            return this.a;
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return lg9.D(this.a.iterator());
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return j();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) k(tArr);
        }
    }

    public static abstract class n<K, V> extends r0<K, V> {
        public final Map<K, V> d;
        public final rqc<? super Map.Entry<K, V>> e;

        public n(Map<K, V> unfiltered, rqc<? super Map.Entry<K, V>> predicate) {
            this.d = unfiltered;
            this.e = predicate;
        }

        @Override // lg9.r0
        public Collection<V> a() {
            return new z(this, this.d, this.e);
        }

        public boolean b(@tv1 Object key, @kzb V value) {
            return this.e.apply(lg9.immutableEntry(key, value));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.d.containsKey(key) && b(key, this.d.get(key));
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object key) {
            V v = this.d.get(key);
            if (v == null || !b(key, v)) {
                return null;
            }
            return v;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V put(@kzb K key, @kzb V value) {
            bqc.checkArgument(b(key, value));
            return this.d.put(key, value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                bqc.checkArgument(b(entry.getKey(), entry.getValue()));
            }
            this.d.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V remove(@tv1 Object key) {
            if (containsKey(key)) {
                return this.d.remove(key);
            }
            return null;
        }
    }

    public static class n0<K, V> extends m0<K, V> implements Set<Map.Entry<K, V>> {
        public n0(Set<Map.Entry<K, V>> entries) {
            super(entries);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object object) {
            return sne.a(this, object);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return sne.b(this);
        }
    }

    public static class o<K, V> extends r0<K, V> {
        public final Set<K> d;
        public final bn6<? super K, V> e;

        public class a extends s<K, V> {
            public a() {
            }

            @Override // lg9.s
            public Map<K, V> a() {
                return o.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return lg9.i(o.this.b(), o.this.e);
            }
        }

        public o(Set<K> set, bn6<? super K, V> function) {
            this.d = (Set) bqc.checkNotNull(set);
            this.e = (bn6) bqc.checkNotNull(function);
        }

        @Override // lg9.r0
        public Collection<V> a() {
            return p82.transform(this.d, this.e);
        }

        public Set<K> b() {
            return this.d;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return b().contains(key);
        }

        @Override // lg9.r0
        public Set<Map.Entry<K, V>> createEntrySet() {
            return new a();
        }

        @Override // lg9.r0
        public Set<K> createKeySet() {
            return lg9.removeOnlySet(b());
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object key) {
            if (p82.d(b(), key)) {
                return this.e.apply(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V remove(@tv1 Object key) {
            if (b().remove(key)) {
                return this.e.apply(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return b().size();
        }
    }

    @g17
    public static class o0<K, V> extends th6<K, V> implements NavigableMap<K, V>, Serializable {
        public final NavigableMap<K, ? extends V> a;

        @tv1
        @jm8
        public transient o0<K, V> b;

        public o0(NavigableMap<K, ? extends V> delegate) {
            this.a = delegate;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> ceilingEntry(@kzb K key) {
            return lg9.unmodifiableOrNull(this.a.ceilingEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K ceilingKey(@kzb K key) {
            return this.a.ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return sne.unmodifiableNavigableSet(this.a.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            o0<K, V> o0Var = this.b;
            if (o0Var != null) {
                return o0Var;
            }
            o0<K, V> o0Var2 = new o0<>(this.a.descendingMap(), this);
            this.b = o0Var2;
            return o0Var2;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> firstEntry() {
            return lg9.unmodifiableOrNull(this.a.firstEntry());
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> floorEntry(@kzb K key) {
            return lg9.unmodifiableOrNull(this.a.floorEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K floorKey(@kzb K key) {
            return this.a.floorKey(key);
        }

        @Override // defpackage.th6, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(@kzb K toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> higherEntry(@kzb K key) {
            return lg9.unmodifiableOrNull(this.a.higherEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K higherKey(@kzb K key) {
            return this.a.higherKey(key);
        }

        @Override // defpackage.th6, defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public SortedMap<K, V> m() {
            return Collections.unmodifiableSortedMap(this.a);
        }

        @Override // defpackage.tg6, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> lastEntry() {
            return lg9.unmodifiableOrNull(this.a.lastEntry());
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> lowerEntry(@kzb K key) {
            return lg9.unmodifiableOrNull(this.a.lowerEntry(key));
        }

        @Override // java.util.NavigableMap
        @tv1
        public K lowerKey(@kzb K key) {
            return this.a.lowerKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return sne.unmodifiableNavigableSet(this.a.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        @tv1
        public final Map.Entry<K, V> pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        @tv1
        public final Map.Entry<K, V> pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.th6, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(@kzb K fromKey, @kzb K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // defpackage.th6, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(@kzb K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@kzb K toKey, boolean inclusive) {
            return lg9.unmodifiableNavigableMap(this.a.headMap(toKey, inclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
            return lg9.unmodifiableNavigableMap(this.a.subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@kzb K fromKey, boolean inclusive) {
            return lg9.unmodifiableNavigableMap(this.a.tailMap(fromKey, inclusive));
        }

        public o0(NavigableMap<K, ? extends V> delegate, o0<K, V> descendingMap) {
            this.a = delegate;
            this.b = descendingMap;
        }
    }

    public static final class p<A, B> extends rz2<A, B> implements Serializable {
        private static final long serialVersionUID = 0;
        public final gz0<A, B> c;

        public p(gz0<A, B> bimap) {
            this.c = (gz0) bqc.checkNotNull(bimap);
        }

        private static <X, Y> Y convert(gz0<X, Y> bimap, X input) {
            Y y = bimap.get(input);
            bqc.checkArgument(y != null, "No non-null mapping present for input: %s", input);
            return y;
        }

        @Override // defpackage.rz2
        public A d(B b) {
            return (A) convert(this.c.inverse(), b);
        }

        @Override // defpackage.rz2
        public B e(A a) {
            return (B) convert(this.c, a);
        }

        @Override // defpackage.rz2, defpackage.bn6
        public boolean equals(@tv1 Object object) {
            if (object instanceof p) {
                return this.c.equals(((p) object).c);
            }
            return false;
        }

        public int hashCode() {
            return this.c.hashCode();
        }

        public String toString() {
            return "Maps.asConverter(" + this.c + wja.d;
        }
    }

    public static class p0<V> implements cf9.a<V> {

        @kzb
        public final V a;

        @kzb
        public final V b;

        private p0(@kzb V left, @kzb V right) {
            this.a = left;
            this.b = right;
        }

        public static <V> cf9.a<V> a(@kzb V left, @kzb V right) {
            return new p0(left, right);
        }

        @Override // cf9.a
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof cf9.a)) {
                return false;
            }
            cf9.a aVar = (cf9.a) object;
            return v3b.equal(this.a, aVar.leftValue()) && v3b.equal(this.b, aVar.rightValue());
        }

        @Override // cf9.a
        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        @Override // cf9.a
        @kzb
        public V leftValue() {
            return this.a;
        }

        @Override // cf9.a
        @kzb
        public V rightValue() {
            return this.b;
        }

        public String toString() {
            return wja.c + this.a + ", " + this.b + wja.d;
        }
    }

    @g17
    public static abstract class q<K, V> extends tg6<K, V> implements NavigableMap<K, V> {

        @tv1
        @jm8
        public transient Comparator<? super K> a;

        @tv1
        @jm8
        public transient Set<Map.Entry<K, V>> b;

        @tv1
        @jm8
        public transient NavigableSet<K> c;

        public class a extends s<K, V> {
            public a() {
            }

            @Override // lg9.s
            public Map<K, V> a() {
                return q.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return q.this.l();
            }
        }

        private static <T> wqb<T> reverse(Comparator<T> forward) {
            return wqb.from(forward).reverse();
        }

        @Override // defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public final Map<K, V> m() {
            return m();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> ceilingEntry(@kzb K key) {
            return m().floorEntry(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K ceilingKey(@kzb K key) {
            return m().floorKey(key);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator = this.a;
            if (comparator != null) {
                return comparator;
            }
            Comparator<? super K> comparator2 = m().comparator();
            if (comparator2 == null) {
                comparator2 = wqb.natural();
            }
            wqb wqbVarReverse = reverse(comparator2);
            this.a = wqbVarReverse;
            return wqbVarReverse;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return m().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return m();
        }

        @Override // defpackage.tg6, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.b;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setK = k();
            this.b = setK;
            return setK;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> firstEntry() {
            return m().lastEntry();
        }

        @Override // java.util.SortedMap
        @kzb
        public K firstKey() {
            return m().lastKey();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> floorEntry(@kzb K key) {
            return m().ceilingEntry(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K floorKey(@kzb K key) {
            return m().ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@kzb K toKey, boolean inclusive) {
            return m().tailMap(toKey, inclusive).descendingMap();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> higherEntry(@kzb K key) {
            return m().lowerEntry(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K higherKey(@kzb K key) {
            return m().lowerKey(key);
        }

        public Set<Map.Entry<K, V>> k() {
            return new a();
        }

        @Override // defpackage.tg6, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        public abstract Iterator<Map.Entry<K, V>> l();

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> lastEntry() {
            return m().firstEntry();
        }

        @Override // java.util.SortedMap
        @kzb
        public K lastKey() {
            return m().firstKey();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> lowerEntry(@kzb K key) {
            return m().higherEntry(key);
        }

        @Override // java.util.NavigableMap
        @tv1
        public K lowerKey(@kzb K key) {
            return m().higherKey(key);
        }

        public abstract NavigableMap<K, V> m();

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            NavigableSet<K> navigableSet = this.c;
            if (navigableSet != null) {
                return navigableSet;
            }
            e0 e0Var = new e0(this);
            this.c = e0Var;
            return e0Var;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> pollFirstEntry() {
            return m().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> pollLastEntry() {
            return m().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
            return m().subMap(toKey, toInclusive, fromKey, fromInclusive).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@kzb K fromKey, boolean inclusive) {
            return m().headMap(fromKey, inclusive).descendingMap();
        }

        @Override // defpackage.ch6, defpackage.nna
        public String toString() {
            return j();
        }

        @Override // defpackage.tg6, java.util.Map, defpackage.gz0
        public Collection<V> values() {
            return new q0(this);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> headMap(@kzb K toKey) {
            return headMap(toKey, false);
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

    public static class q0<K, V> extends AbstractCollection<V> {

        @zoh
        public final Map<K, V> a;

        public q0(Map<K, V> map) {
            this.a = (Map) bqc.checkNotNull(map);
        }

        public final Map<K, V> a() {
            return this.a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            return a().containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return lg9.G(a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tv1 Object o) {
            try {
                return super.remove(o);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (v3b.equal(o, entry.getValue())) {
                        a().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            try {
                return super.removeAll((Collection) bqc.checkNotNull(c));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetNewHashSet = sne.newHashSet();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (c.contains(entry.getValue())) {
                        hashSetNewHashSet.add(entry.getKey());
                    }
                }
                return a().keySet().removeAll(hashSetNewHashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            try {
                return super.retainAll((Collection) bqc.checkNotNull(c));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetNewHashSet = sne.newHashSet();
                for (Map.Entry<K, V> entry : a().entrySet()) {
                    if (c.contains(entry.getValue())) {
                        hashSetNewHashSet.add(entry.getKey());
                    }
                }
                return a().keySet().retainAll(hashSetNewHashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class r implements bn6<Map.Entry<?, ?>, Object> {
        public static final r a = new a(MMKVContentProvider.a, 0);
        public static final r b = new b("VALUE", 1);
        public static final /* synthetic */ r[] c = $values();

        public final enum a extends r {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // defpackage.bn6
            @tv1
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        public final enum b extends r {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // defpackage.bn6
            @tv1
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        private static /* synthetic */ r[] $values() {
            return new r[]{a, b};
        }

        private r(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static r valueOf(String name) {
            return (r) Enum.valueOf(r.class, name);
        }

        public static r[] values() {
            return (r[]) c.clone();
        }

        public /* synthetic */ r(String str, int i, e eVar) {
            this(str, i);
        }
    }

    @d17
    public static abstract class r0<K, V> extends AbstractMap<K, V> {

        @tv1
        @jm8
        public transient Set<Map.Entry<K, V>> a;

        @tv1
        @jm8
        public transient Set<K> b;

        @tv1
        @jm8
        public transient Collection<V> c;

        public Collection<V> a() {
            return new q0(this);
        }

        public abstract Set<Map.Entry<K, V>> createEntrySet();

        public Set<K> createKeySet() {
            return new b0(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
            this.a = setCreateEntrySet;
            return setCreateEntrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            Set<K> set = this.b;
            if (set != null) {
                return set;
            }
            Set<K> setCreateKeySet = createKeySet();
            this.b = setCreateKeySet;
            return setCreateKeySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.c;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionA = a();
            this.c = collectionA;
            return collectionA;
        }
    }

    public static abstract class s<K, V> extends sne.k<Map.Entry<K, V>> {
        public abstract Map<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Object objY = lg9.y(a(), key);
            if (v3b.equal(objY, entry.getValue())) {
                return objY != null || a().containsKey(key);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            if (contains(o) && (o instanceof Map.Entry)) {
                return a().keySet().remove(((Map.Entry) o).getKey());
            }
            return false;
        }

        @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c) {
            try {
                return super.removeAll((Collection) bqc.checkNotNull(c));
            } catch (UnsupportedOperationException unused) {
                return sne.d(this, c.iterator());
            }
        }

        @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c) {
            try {
                return super.retainAll((Collection) bqc.checkNotNull(c));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetNewHashSetWithExpectedSize = sne.newHashSetWithExpectedSize(c.size());
                for (Object obj : c) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetNewHashSetWithExpectedSize.add(((Map.Entry) obj).getKey());
                    }
                }
                return a().keySet().retainAll(hashSetNewHashSetWithExpectedSize);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().size();
        }
    }

    public interface t<K, V1, V2> {
        @kzb
        V2 transformEntry(@kzb K key, @kzb V1 value);
    }

    public static final class u<K, V> extends v<K, V> implements gz0<K, V> {

        @zpd
        public final gz0<V, K> m;

        public class a implements rqc<Map.Entry<V, K>> {
            public final /* synthetic */ rqc a;

            public a(final rqc val$forwardPredicate) {
                this.a = val$forwardPredicate;
            }

            @Override // defpackage.rqc
            public boolean apply(Map.Entry<V, K> input) {
                return this.a.apply(lg9.immutableEntry(input.getValue(), input.getKey()));
            }
        }

        public u(gz0<K, V> delegate, rqc<? super Map.Entry<K, V>> predicate) {
            super(delegate, predicate);
            this.m = new u(delegate.inverse(), inversePredicate(predicate), this);
        }

        private static <K, V> rqc<Map.Entry<V, K>> inversePredicate(final rqc<? super Map.Entry<K, V>> forwardPredicate) {
            return new a(forwardPredicate);
        }

        public gz0<K, V> e() {
            return (gz0) this.d;
        }

        @Override // defpackage.gz0
        @tv1
        public V forcePut(@kzb K key, @kzb V value) {
            bqc.checkArgument(b(key, value));
            return e().forcePut(key, value);
        }

        @Override // defpackage.gz0
        public gz0<V, K> inverse() {
            return this.m;
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map
        public Set<V> values() {
            return this.m.keySet();
        }

        private u(gz0<K, V> delegate, rqc<? super Map.Entry<K, V>> predicate, gz0<V, K> inverse) {
            super(delegate, predicate);
            this.m = inverse;
        }
    }

    public static class v<K, V> extends n<K, V> {
        public final Set<Map.Entry<K, V>> f;

        public class a extends lh6<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: lg9$v$a$a, reason: collision with other inner class name */
            public class C0503a extends png<Map.Entry<K, V>, Map.Entry<K, V>> {

                /* JADX INFO: renamed from: lg9$v$a$a$a, reason: collision with other inner class name */
                public class C0504a extends ug6<K, V> {
                    public final /* synthetic */ Map.Entry a;
                    public final /* synthetic */ C0503a b;

                    public C0504a(final C0503a this$2, final Map.Entry val$entry) {
                        this.a = val$entry;
                        this.b = this$2;
                    }

                    @Override // defpackage.ug6, defpackage.ch6
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map.Entry<K, V> m() {
                        return this.a;
                    }

                    @Override // defpackage.ug6, java.util.Map.Entry
                    @kzb
                    public V setValue(@kzb V v) {
                        bqc.checkArgument(v.this.b(getKey(), v));
                        return (V) super.setValue(v);
                    }
                }

                public C0503a(Iterator backingIterator) {
                    super(backingIterator);
                }

                @Override // defpackage.png
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> a(final Map.Entry<K, V> entry) {
                    return new C0504a(this, entry);
                }
            }

            private a() {
            }

            @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new C0503a(v.this.f.iterator());
            }

            @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
            public Set<Map.Entry<K, V>> m() {
                return v.this.f;
            }

            public /* synthetic */ a(v vVar, e eVar) {
                this();
            }
        }

        public class b extends b0<K, V> {
            public b() {
                super(v.this);
            }

            @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object o) {
                if (!v.this.containsKey(o)) {
                    return false;
                }
                v.this.d.remove(o);
                return true;
            }

            @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                v vVar = v.this;
                return v.c(vVar.d, vVar.e, collection);
            }

            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                v vVar = v.this;
                return v.d(vVar.d, vVar.e, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return dy8.newArrayList(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) dy8.newArrayList(iterator()).toArray(tArr);
            }
        }

        public v(Map<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
            super(unfiltered, entryPredicate);
            this.f = sne.filter(unfiltered.entrySet(), this.e);
        }

        public static <K, V> boolean c(Map<K, V> map, rqc<? super Map.Entry<K, V>> entryPredicate, Collection<?> keyCollection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (entryPredicate.apply(next) && keyCollection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        public static <K, V> boolean d(Map<K, V> map, rqc<? super Map.Entry<K, V>> entryPredicate, Collection<?> keyCollection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (entryPredicate.apply(next) && !keyCollection.contains(next.getKey())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // lg9.r0
        public Set<Map.Entry<K, V>> createEntrySet() {
            return new a(this, null);
        }

        @Override // lg9.r0
        public Set<K> createKeySet() {
            return new b();
        }
    }

    @g17
    public static class w<K, V> extends l3<K, V> {
        public final NavigableMap<K, V> a;
        public final rqc<? super Map.Entry<K, V>> b;
        public final Map<K, V> c;

        public class a extends e0<K, V> {
            public a(NavigableMap map) {
                super(map);
            }

            @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                return v.c(w.this.a, w.this.b, collection);
            }

            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return v.d(w.this.a, w.this.b, collection);
            }
        }

        public w(NavigableMap<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
            this.a = (NavigableMap) bqc.checkNotNull(unfiltered);
            this.b = entryPredicate;
            this.c = new v(unfiltered, entryPredicate);
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<K, V>> a() {
            return f48.filter(this.a.entrySet().iterator(), this.b);
        }

        @Override // defpackage.l3
        public Iterator<Map.Entry<K, V>> b() {
            return f48.filter(this.a.descendingMap().entrySet().iterator(), this.b);
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.c.clear();
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            return this.a.comparator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.c.containsKey(key);
        }

        @Override // defpackage.l3, java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return lg9.filterEntries((NavigableMap) this.a.descendingMap(), (rqc) this.b);
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return this.c.entrySet();
        }

        @Override // defpackage.l3, java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object key) {
            return this.c.get(key);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@kzb K toKey, boolean inclusive) {
            return lg9.filterEntries((NavigableMap) this.a.headMap(toKey, inclusive), (rqc) this.b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return !e48.any(this.a.entrySet(), this.b);
        }

        @Override // defpackage.l3, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return new a(this);
        }

        @Override // defpackage.l3, java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> pollFirstEntry() {
            return (Map.Entry) e48.a(this.a.entrySet(), this.b);
        }

        @Override // defpackage.l3, java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> pollLastEntry() {
            return (Map.Entry) e48.a(this.a.descendingMap().entrySet(), this.b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V put(@kzb K key, @kzb V value) {
            return this.c.put(key, value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> m) {
            this.c.putAll(m);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V remove(@tv1 Object key) {
            return this.c.remove(key);
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.c.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@kzb K fromKey, boolean fromInclusive, @kzb K toKey, boolean toInclusive) {
            return lg9.filterEntries((NavigableMap) this.a.subMap(fromKey, fromInclusive, toKey, toInclusive), (rqc) this.b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@kzb K fromKey, boolean inclusive) {
            return lg9.filterEntries((NavigableMap) this.a.tailMap(fromKey, inclusive), (rqc) this.b);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Collection<V> values() {
            return new z(this, this.a, this.b);
        }
    }

    public static class x<K, V> extends v<K, V> implements SortedMap<K, V> {

        public class a extends v<K, V>.b implements SortedSet<K> {
            public a() {
                super();
            }

            @Override // java.util.SortedSet
            @tv1
            public Comparator<? super K> comparator() {
                return x.this.f().comparator();
            }

            @Override // java.util.SortedSet
            @kzb
            public K first() {
                return (K) x.this.firstKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> headSet(@kzb K toElement) {
                return (SortedSet) x.this.headMap(toElement).keySet();
            }

            @Override // java.util.SortedSet
            @kzb
            public K last() {
                return (K) x.this.lastKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> subSet(@kzb K fromElement, @kzb K toElement) {
                return (SortedSet) x.this.subMap(fromElement, toElement).keySet();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> tailSet(@kzb K fromElement) {
                return (SortedSet) x.this.tailMap(fromElement).keySet();
            }
        }

        public x(SortedMap<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
            super(unfiltered, entryPredicate);
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            return f().comparator();
        }

        @Override // lg9.v, lg9.r0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> createKeySet() {
            return new a();
        }

        public SortedMap<K, V> f() {
            return (SortedMap) this.d;
        }

        @Override // java.util.SortedMap
        @kzb
        public K firstKey() {
            return keySet().iterator().next();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(@kzb K toKey) {
            return new x(f().headMap(toKey), this.e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.SortedMap
        @kzb
        public K lastKey() {
            SortedMap<K, V> sortedMapF = f();
            while (true) {
                K kLastKey = sortedMapF.lastKey();
                if (b(kLastKey, w1b.a(this.d.get(kLastKey)))) {
                    return kLastKey;
                }
                sortedMapF = f().headMap(kLastKey);
            }
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(@kzb K fromKey, @kzb K toKey) {
            return new x(f().subMap(fromKey, toKey), this.e);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(@kzb K fromKey) {
            return new x(f().tailMap(fromKey), this.e);
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public SortedSet<K> keySet() {
            return (SortedSet) super.keySet();
        }
    }

    public static class y<K, V> extends n<K, V> {
        public final rqc<? super K> f;

        public y(Map<K, V> unfiltered, rqc<? super K> keyPredicate, rqc<? super Map.Entry<K, V>> entryPredicate) {
            super(unfiltered, entryPredicate);
            this.f = keyPredicate;
        }

        @Override // lg9.n, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.d.containsKey(key) && this.f.apply(key);
        }

        @Override // lg9.r0
        public Set<Map.Entry<K, V>> createEntrySet() {
            return sne.filter(this.d.entrySet(), this.e);
        }

        @Override // lg9.r0
        public Set<K> createKeySet() {
            return sne.filter(this.d.keySet(), this.f);
        }
    }

    public static final class z<K, V> extends q0<K, V> {
        public final Map<K, V> b;
        public final rqc<? super Map.Entry<K, V>> c;

        public z(Map<K, V> filteredMap, Map<K, V> unfiltered, rqc<? super Map.Entry<K, V>> predicate) {
            super(filteredMap);
            this.b = unfiltered;
            this.c = predicate;
        }

        @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tv1 Object o) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && v3b.equal(next.getValue(), o)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && collection.contains(next.getValue())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.b.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.c.apply(next) && !collection.contains(next.getValue())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return dy8.newArrayList(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) dy8.newArrayList(iterator()).toArray(tArr);
        }
    }

    private lg9() {
    }

    public static String A(Map<?, ?> map) {
        StringBuilder sbC = p82.c(map.size());
        sbC.append('{');
        boolean z2 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z2) {
                sbC.append(", ");
            }
            sbC.append(entry.getKey());
            sbC.append('=');
            sbC.append(entry.getValue());
            z2 = false;
        }
        sbC.append('}');
        return sbC.toString();
    }

    public static <V2, K, V1> Map.Entry<K, V2> B(final t<? super K, ? super V1, V2> transformer, final Map.Entry<K, V1> entry) {
        bqc.checkNotNull(transformer);
        bqc.checkNotNull(entry);
        return new c(entry, transformer);
    }

    public static <K, V> Map.Entry<K, V> C(final Map.Entry<? extends K, ? extends V> entry) {
        bqc.checkNotNull(entry);
        return new k(entry);
    }

    public static <K, V> i3h<Map.Entry<K, V>> D(final Iterator<Map.Entry<K, V>> entryIterator) {
        return new l(entryIterator);
    }

    public static <K, V> Set<Map.Entry<K, V>> E(Set<Map.Entry<K, V>> entrySet) {
        return new n0(Collections.unmodifiableSet(entrySet));
    }

    public static <V> bn6<Map.Entry<?, V>, V> F() {
        return r.b;
    }

    public static <K, V> Iterator<V> G(Iterator<Map.Entry<K, V>> entryIterator) {
        return new f(entryIterator);
    }

    @tv1
    public static <V> V H(@tv1 Map.Entry<?, V> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    public static <V> rqc<Map.Entry<?, V>> I(rqc<? super V> valuePredicate) {
        return vqc.compose(valuePredicate, F());
    }

    public static <A, B> rz2<A, B> asConverter(final gz0<A, B> bimap) {
        return new p(bimap);
    }

    public static <K, V> Map<K, V> asMap(Set<K> set, bn6<? super K, V> function) {
        return new o(set, function);
    }

    public static <K, V> cf9<K, V> difference(Map<? extends K, ? extends V> left, Map<? extends K, ? extends V> right) {
        return left instanceof SortedMap ? difference((SortedMap) left, (Map) right) : difference(left, right, mw4.equals());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <K, V> void doDifference(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2, mw4<? super V> mw4Var, Map<K, V> map3, Map<K, V> map4, Map<K, V> map5, Map<K, cf9.a<V>> map6) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (map2.containsKey(key)) {
                a05 a05Var = (Object) w1b.a(map4.remove(key));
                if (mw4Var.equivalent(value, a05Var)) {
                    map5.put(key, value);
                } else {
                    map6.put(key, p0.a(value, a05Var));
                }
            } else {
                map3.put(key, value);
            }
        }
    }

    public static <K, V1, V2> bn6<Map.Entry<K, V1>, Map.Entry<K, V2>> f(final t<? super K, ? super V1, V2> transformer) {
        bqc.checkNotNull(transformer);
        return new d(transformer);
    }

    public static <K, V> Map<K, V> filterEntries(Map<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
        bqc.checkNotNull(entryPredicate);
        return unfiltered instanceof n ? filterFiltered((n) unfiltered, entryPredicate) : new v((Map) bqc.checkNotNull(unfiltered), entryPredicate);
    }

    private static <K, V> Map<K, V> filterFiltered(n<K, V> map, rqc<? super Map.Entry<K, V>> entryPredicate) {
        return new v(map.d, vqc.and(map.e, entryPredicate));
    }

    public static <K, V> Map<K, V> filterKeys(Map<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        bqc.checkNotNull(keyPredicate);
        rqc rqcVarT = t(keyPredicate);
        return unfiltered instanceof n ? filterFiltered((n) unfiltered, rqcVarT) : new y((Map) bqc.checkNotNull(unfiltered), keyPredicate, rqcVarT);
    }

    public static <K, V> Map<K, V> filterValues(Map<K, V> unfiltered, final rqc<? super V> valuePredicate) {
        return filterEntries(unfiltered, I(valuePredicate));
    }

    @g17
    @i48
    public static uk7<String, String> fromProperties(Properties properties) {
        uk7.d dVarBuilder = uk7.builder();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            Object objNextElement = enumerationPropertyNames.nextElement();
            Objects.requireNonNull(objNextElement);
            String str = (String) objNextElement;
            String property = properties.getProperty(str);
            Objects.requireNonNull(property);
            dVarBuilder.put(str, property);
        }
        return dVarBuilder.buildOrThrow();
    }

    public static <K, V1, V2> bn6<Map.Entry<K, V1>, V2> g(final t<? super K, ? super V1, V2> transformer) {
        bqc.checkNotNull(transformer);
        return new b(transformer);
    }

    public static <K, V1, V2> t<K, V1, V2> h(final bn6<? super V1, V2> function) {
        bqc.checkNotNull(function);
        return new m(function);
    }

    public static <K, V> Iterator<Map.Entry<K, V>> i(Set<K> set, final bn6<? super K, V> function) {
        return new g(set.iterator(), function);
    }

    @d17(serializable = true)
    public static <K, V> Map.Entry<K, V> immutableEntry(@kzb K key, @kzb V value) {
        return new kk7(key, value);
    }

    @d17(serializable = true)
    public static <K extends Enum<K>, V> uk7<K, V> immutableEnumMap(Map<K, ? extends V> map) {
        if (map instanceof lk7) {
            return (lk7) map;
        }
        Iterator<Map.Entry<K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return uk7.of();
        }
        Map.Entry<K, ? extends V> next = it.next();
        K key = next.getKey();
        V value = next.getValue();
        a82.a(key, value);
        EnumMap enumMap = new EnumMap(Collections.singletonMap(key, value));
        while (it.hasNext()) {
            Map.Entry<K, ? extends V> next2 = it.next();
            K key2 = next2.getKey();
            V value2 = next2.getValue();
            a82.a(key2, value2);
            enumMap.put((Enum) key2, (Object) value2);
        }
        return lk7.k(enumMap);
    }

    public static <K, V1, V2> bn6<V1, V2> j(final t<? super K, V1, V2> transformer, @kzb final K key) {
        bqc.checkNotNull(transformer);
        return new a(transformer, key);
    }

    public static int k(int expectedSize) {
        if (expectedSize < 3) {
            a82.b(expectedSize, "expectedSize");
            return expectedSize + 1;
        }
        if (expectedSize < 1073741824) {
            return (int) Math.ceil(((double) expectedSize) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static <K, V> boolean l(Collection<Map.Entry<K, V>> c2, @tv1 Object o2) {
        if (o2 instanceof Map.Entry) {
            return c2.contains(C((Map.Entry) o2));
        }
        return false;
    }

    public static boolean m(Map<?, ?> map, @tv1 Object key) {
        return f48.contains(r(map.entrySet().iterator()), key);
    }

    public static boolean n(Map<?, ?> map, @tv1 Object value) {
        return f48.contains(G(map.entrySet().iterator()), value);
    }

    public static <K, V> ConcurrentMap<K, V> newConcurrentMap() {
        return new ConcurrentHashMap();
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Class<K> type) {
        return new EnumMap<>((Class) bqc.checkNotNull(type));
    }

    public static <K, V> HashMap<K, V> newHashMap() {
        return new HashMap<>();
    }

    public static <K, V> HashMap<K, V> newHashMapWithExpectedSize(int expectedSize) {
        return new HashMap<>(k(expectedSize));
    }

    public static <K, V> IdentityHashMap<K, V> newIdentityHashMap() {
        return new IdentityHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMap() {
        return new LinkedHashMap<>();
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int expectedSize) {
        return new LinkedHashMap<>(k(expectedSize));
    }

    public static <K extends Comparable, V> TreeMap<K, V> newTreeMap() {
        return new TreeMap<>();
    }

    public static boolean o(Map<?, ?> map, @tv1 Object object) {
        if (map == object) {
            return true;
        }
        if (object instanceof Map) {
            return map.entrySet().equals(((Map) object).entrySet());
        }
        return false;
    }

    public static <E> uk7<E, Integer> p(Collection<E> list) {
        uk7.d dVar = new uk7.d(list.size());
        Iterator<E> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            dVar.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        return dVar.buildOrThrow();
    }

    public static <K> bn6<Map.Entry<K, ?>, K> q() {
        return r.a;
    }

    public static <K, V> Iterator<K> r(Iterator<Map.Entry<K, V>> entryIterator) {
        return new e(entryIterator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @g17
    public static <E> NavigableSet<E> removeOnlyNavigableSet(final NavigableSet<E> set) {
        return new j(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Set<E> removeOnlySet(final Set<E> set) {
        return new h(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> SortedSet<E> removeOnlySortedSet(final SortedSet<E> set) {
        return new i(set);
    }

    @tv1
    public static <K> K s(@tv1 Map.Entry<K, ?> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    public static <K extends Comparable<? super K>, V> NavigableMap<K, V> subMap(NavigableMap<K, V> map, p6d<K> range) {
        if (map.comparator() != null && map.comparator() != wqb.natural() && range.hasLowerBound() && range.hasUpperBound()) {
            bqc.checkArgument(map.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "map is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.hasLowerBound() && range.hasUpperBound()) {
            Comparable comparableLowerEndpoint = range.lowerEndpoint();
            oa1 oa1VarLowerBoundType = range.lowerBoundType();
            oa1 oa1Var = oa1.CLOSED;
            return map.subMap(comparableLowerEndpoint, oa1VarLowerBoundType == oa1Var, range.upperEndpoint(), range.upperBoundType() == oa1Var);
        }
        if (range.hasLowerBound()) {
            return map.tailMap(range.lowerEndpoint(), range.lowerBoundType() == oa1.CLOSED);
        }
        if (range.hasUpperBound()) {
            return map.headMap(range.upperEndpoint(), range.upperBoundType() == oa1.CLOSED);
        }
        return (NavigableMap) bqc.checkNotNull(map);
    }

    @i48
    public static <K, V> gz0<K, V> synchronizedBiMap(gz0<K, V> bimap) {
        return btf.g(bimap, null);
    }

    @g17
    @i48
    public static <K, V> NavigableMap<K, V> synchronizedNavigableMap(NavigableMap<K, V> navigableMap) {
        return btf.m(navigableMap);
    }

    public static <K> rqc<Map.Entry<K, ?>> t(rqc<? super K> keyPredicate) {
        return vqc.compose(keyPredicate, q());
    }

    @ye7
    public static <T, K extends Enum<K>, V> Collector<T, ?, uk7<K, V>> toImmutableEnumMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.H(keyFunction, valueFunction);
    }

    public static <K, V> uk7<K, V> toMap(Iterable<K> keys, bn6<? super K, V> valueFunction) {
        return toMap(keys.iterator(), valueFunction);
    }

    public static <K, V1, V2> Map<K, V2> transformEntries(Map<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
        return new i0(fromMap, transformer);
    }

    public static <K, V1, V2> Map<K, V2> transformValues(Map<K, V1> fromMap, bn6<? super V1, V2> function) {
        return transformEntries(fromMap, h(function));
    }

    public static <E> Comparator<? super E> u(@tv1 Comparator<? super E> comparator) {
        return comparator != null ? comparator : wqb.natural();
    }

    @vn1
    public static <K, V> uk7<K, V> uniqueIndex(Iterable<V> values, bn6<? super V, K> keyFunction) {
        return values instanceof Collection ? uniqueIndex(values.iterator(), keyFunction, uk7.builderWithExpectedSize(((Collection) values).size())) : uniqueIndex(values.iterator(), keyFunction);
    }

    public static <K, V> gz0<K, V> unmodifiableBiMap(gz0<? extends K, ? extends V> bimap) {
        return new l0(bimap, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> Map<K, V> unmodifiableMap(Map<K, ? extends V> map) {
        return map instanceof SortedMap ? Collections.unmodifiableSortedMap((SortedMap) map) : Collections.unmodifiableMap(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    public static <K, V> NavigableMap<K, V> unmodifiableNavigableMap(NavigableMap<K, ? extends V> map) {
        bqc.checkNotNull(map);
        return map instanceof o0 ? map : new o0(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public static <K, V> Map.Entry<K, V> unmodifiableOrNull(@tv1 Map.Entry<K, ? extends V> entry) {
        if (entry == null) {
            return null;
        }
        return C(entry);
    }

    public static <K, V> void v(Map<K, V> self, Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            self.put(entry.getKey(), entry.getValue());
        }
    }

    public static <K, V> boolean w(Collection<Map.Entry<K, V>> c2, @tv1 Object o2) {
        if (o2 instanceof Map.Entry) {
            return c2.remove(C((Map.Entry) o2));
        }
        return false;
    }

    public static boolean x(Map<?, ?> map, @tv1 Object key) {
        bqc.checkNotNull(map);
        try {
            return map.containsKey(key);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @tv1
    public static <V> V y(Map<?, V> map, @tv1 Object key) {
        bqc.checkNotNull(map);
        try {
            return map.get(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @tv1
    public static <V> V z(Map<?, V> map, @tv1 Object key) {
        bqc.checkNotNull(map);
        try {
            return map.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static <K, V> SortedMap<K, V> asMap(SortedSet<K> set, bn6<? super K, V> function) {
        return new f0(set, function);
    }

    public static <K, V> SortedMap<K, V> filterValues(SortedMap<K, V> unfiltered, final rqc<? super V> valuePredicate) {
        return filterEntries((SortedMap) unfiltered, I(valuePredicate));
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Map<K, ? extends V> map) {
        return new EnumMap<>(map);
    }

    public static <K, V> HashMap<K, V> newHashMap(Map<? extends K, ? extends V> map) {
        return new HashMap<>(map);
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMap(Map<? extends K, ? extends V> map) {
        return new LinkedHashMap<>(map);
    }

    public static <K, V> TreeMap<K, V> newTreeMap(SortedMap<K, ? extends V> map) {
        return new TreeMap<>((SortedMap) map);
    }

    @ye7
    public static <T, K extends Enum<K>, V> Collector<T, ?, uk7<K, V>> toImmutableEnumMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return y72.I(keyFunction, valueFunction, mergeFunction);
    }

    public static <K, V> uk7<K, V> toMap(Iterator<K> keys, bn6<? super K, V> valueFunction) {
        bqc.checkNotNull(valueFunction);
        uk7.d dVarBuilder = uk7.builder();
        while (keys.hasNext()) {
            K next = keys.next();
            dVarBuilder.put(next, valueFunction.apply(next));
        }
        return dVarBuilder.buildKeepingLast();
    }

    public static <K, V1, V2> SortedMap<K, V2> transformEntries(SortedMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
        return new k0(fromMap, transformer);
    }

    public static <K, V1, V2> SortedMap<K, V2> transformValues(SortedMap<K, V1> fromMap, bn6<? super V1, V2> function) {
        return transformEntries((SortedMap) fromMap, h(function));
    }

    @g17
    public static <K, V> NavigableMap<K, V> asMap(NavigableSet<K> set, bn6<? super K, V> function) {
        return new d0(set, function);
    }

    private static <K, V> SortedMap<K, V> filterFiltered(x<K, V> map, rqc<? super Map.Entry<K, V>> entryPredicate) {
        return new x(map.f(), vqc.and(map.e, entryPredicate));
    }

    @g17
    public static <K, V> NavigableMap<K, V> filterValues(NavigableMap<K, V> unfiltered, final rqc<? super V> valuePredicate) {
        return filterEntries((NavigableMap) unfiltered, I(valuePredicate));
    }

    public static <C, K extends C, V> TreeMap<K, V> newTreeMap(@tv1 Comparator<C> comparator) {
        return new TreeMap<>(comparator);
    }

    @g17
    public static <K, V1, V2> NavigableMap<K, V2> transformEntries(NavigableMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
        return new j0(fromMap, transformer);
    }

    @g17
    public static <K, V1, V2> NavigableMap<K, V2> transformValues(NavigableMap<K, V1> fromMap, bn6<? super V1, V2> function) {
        return transformEntries((NavigableMap) fromMap, h(function));
    }

    public static <K, V> gz0<K, V> filterValues(gz0<K, V> unfiltered, final rqc<? super V> valuePredicate) {
        return filterEntries((gz0) unfiltered, I(valuePredicate));
    }

    public static <K, V> cf9<K, V> difference(Map<? extends K, ? extends V> left, Map<? extends K, ? extends V> right, mw4<? super V> valueEquivalence) {
        bqc.checkNotNull(valueEquivalence);
        LinkedHashMap linkedHashMapNewLinkedHashMap = newLinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap(right);
        LinkedHashMap linkedHashMapNewLinkedHashMap2 = newLinkedHashMap();
        LinkedHashMap linkedHashMapNewLinkedHashMap3 = newLinkedHashMap();
        doDifference(left, right, valueEquivalence, linkedHashMapNewLinkedHashMap, linkedHashMap, linkedHashMapNewLinkedHashMap2, linkedHashMapNewLinkedHashMap3);
        return new c0(linkedHashMapNewLinkedHashMap, linkedHashMap, linkedHashMapNewLinkedHashMap2, linkedHashMapNewLinkedHashMap3);
    }

    public static <K, V> SortedMap<K, V> filterEntries(SortedMap<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
        bqc.checkNotNull(entryPredicate);
        if (unfiltered instanceof x) {
            return filterFiltered((x) unfiltered, (rqc) entryPredicate);
        }
        return new x((SortedMap) bqc.checkNotNull(unfiltered), entryPredicate);
    }

    @g17
    private static <K, V> NavigableMap<K, V> filterFiltered(w<K, V> map, rqc<? super Map.Entry<K, V>> entryPredicate) {
        return new w(map.a, vqc.and(map.b, entryPredicate));
    }

    public static <K, V> SortedMap<K, V> filterKeys(SortedMap<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        return filterEntries((SortedMap) unfiltered, t(keyPredicate));
    }

    @vn1
    public static <K, V> uk7<K, V> uniqueIndex(Iterator<V> values, bn6<? super V, K> keyFunction) {
        return uniqueIndex(values, keyFunction, uk7.builder());
    }

    private static <K, V> gz0<K, V> filterFiltered(u<K, V> map, rqc<? super Map.Entry<K, V>> entryPredicate) {
        return new u(map.e(), vqc.and(map.e, entryPredicate));
    }

    @g17
    public static <K, V> NavigableMap<K, V> filterKeys(NavigableMap<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        return filterEntries((NavigableMap) unfiltered, t(keyPredicate));
    }

    private static <K, V> uk7<K, V> uniqueIndex(Iterator<V> values, bn6<? super V, K> keyFunction, uk7.d<K, V> builder) {
        bqc.checkNotNull(keyFunction);
        while (values.hasNext()) {
            V next = values.next();
            builder.put(keyFunction.apply(next), next);
        }
        try {
            return builder.buildOrThrow();
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(e2.getMessage() + ". To index multiple values under a key, use Multimaps.index.");
        }
    }

    public static <K, V> gz0<K, V> filterKeys(gz0<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        bqc.checkNotNull(keyPredicate);
        return filterEntries((gz0) unfiltered, t(keyPredicate));
    }

    @g17
    public static <K, V> NavigableMap<K, V> filterEntries(NavigableMap<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
        bqc.checkNotNull(entryPredicate);
        if (unfiltered instanceof w) {
            return filterFiltered((w) unfiltered, entryPredicate);
        }
        return new w((NavigableMap) bqc.checkNotNull(unfiltered), entryPredicate);
    }

    public static <K, V> z8f<K, V> difference(SortedMap<K, ? extends V> left, Map<? extends K, ? extends V> right) {
        bqc.checkNotNull(left);
        bqc.checkNotNull(right);
        Comparator comparatorU = u(left.comparator());
        TreeMap treeMapNewTreeMap = newTreeMap(comparatorU);
        TreeMap treeMapNewTreeMap2 = newTreeMap(comparatorU);
        treeMapNewTreeMap2.putAll(right);
        TreeMap treeMapNewTreeMap3 = newTreeMap(comparatorU);
        TreeMap treeMapNewTreeMap4 = newTreeMap(comparatorU);
        doDifference(left, right, mw4.equals(), treeMapNewTreeMap, treeMapNewTreeMap2, treeMapNewTreeMap3, treeMapNewTreeMap4);
        return new h0(treeMapNewTreeMap, treeMapNewTreeMap2, treeMapNewTreeMap3, treeMapNewTreeMap4);
    }

    public static <K, V> gz0<K, V> filterEntries(gz0<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
        bqc.checkNotNull(unfiltered);
        bqc.checkNotNull(entryPredicate);
        if (unfiltered instanceof u) {
            return filterFiltered((u) unfiltered, (rqc) entryPredicate);
        }
        return new u(unfiltered, entryPredicate);
    }
}
