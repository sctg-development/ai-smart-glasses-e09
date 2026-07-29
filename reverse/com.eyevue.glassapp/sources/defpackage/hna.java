package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class hna {

    public static final class a<K, V> extends lg9.r0<K, Collection<V>> {

        @zoh
        public final ena<K, V> d;

        /* JADX INFO: renamed from: hna$a$a, reason: collision with other inner class name */
        public class C0401a extends lg9.s<K, Collection<V>> {
            public C0401a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ Collection lambda$iterator$0(Object obj) {
                return a.this.d.get(obj);
            }

            @Override // lg9.s
            public Map<K, Collection<V>> a() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return lg9.i(a.this.d.keySet(), new bn6() { // from class: gna
                    @Override // defpackage.bn6
                    public final Object apply(Object obj) {
                        return this.a.lambda$iterator$0(obj);
                    }
                });
            }

            @Override // lg9.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object o) {
                if (!contains(o)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o;
                Objects.requireNonNull(entry);
                a.this.c(entry.getKey());
                return true;
            }
        }

        public a(ena<K, V> multimap) {
            this.d = (ena) bqc.checkNotNull(multimap);
        }

        public void c(@tv1 Object key) {
            this.d.keySet().remove(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.d.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.d.containsKey(key);
        }

        @Override // lg9.r0
        public Set<Map.Entry<K, Collection<V>>> createEntrySet() {
            return new C0401a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return this.d.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.d.keySet().size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Collection<V> get(@tv1 Object key) {
            if (containsKey(key)) {
                return this.d.get(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Collection<V> remove(@tv1 Object key) {
            if (containsKey(key)) {
                return this.d.removeAll(key);
            }
            return null;
        }
    }

    public static class b<K, V> extends n2<K, V> {

        @g17
        @i48
        private static final long serialVersionUID = 0;
        public transient qqf<? extends List<V>> C;

        public b(Map<K, Collection<V>> map, qqf<? extends List<V>> factory) {
            super(map);
            this.C = (qqf) bqc.checkNotNull(factory);
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            this.C = (qqf) object;
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            u((Map) object2);
        }

        @g17
        @i48
        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.C);
            stream.writeObject(o());
        }

        @Override // defpackage.u2, defpackage.f3
        public Map<K, Collection<V>> a() {
            return r();
        }

        @Override // defpackage.u2, defpackage.f3
        public Set<K> c() {
            return s();
        }

        @Override // defpackage.n2, defpackage.u2
        /* JADX INFO: renamed from: y */
        public List<V> p() {
            return this.C.get();
        }
    }

    public static class c<K, V> extends u2<K, V> {

        @g17
        @i48
        private static final long serialVersionUID = 0;
        public transient qqf<? extends Collection<V>> C;

        public c(Map<K, Collection<V>> map, qqf<? extends Collection<V>> factory) {
            super(map);
            this.C = (qqf) bqc.checkNotNull(factory);
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            this.C = (qqf) object;
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            u((Map) object2);
        }

        @g17
        @i48
        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.C);
            stream.writeObject(o());
        }

        @Override // defpackage.u2, defpackage.f3
        public Map<K, Collection<V>> a() {
            return r();
        }

        @Override // defpackage.u2, defpackage.f3
        public Set<K> c() {
            return s();
        }

        @Override // defpackage.u2
        public Collection<V> p() {
            return this.C.get();
        }

        @Override // defpackage.u2
        public <E> Collection<E> v(Collection<E> collection) {
            if (collection instanceof NavigableSet) {
                return sne.unmodifiableNavigableSet((NavigableSet) collection);
            }
            if (collection instanceof SortedSet) {
                return Collections.unmodifiableSortedSet((SortedSet) collection);
            }
            if (collection instanceof Set) {
                return Collections.unmodifiableSet((Set) collection);
            }
            return collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
        }

        @Override // defpackage.u2
        public Collection<V> w(@kzb K key, Collection<V> collection) {
            if (collection instanceof List) {
                return x(key, (List) collection, null);
            }
            if (collection instanceof NavigableSet) {
                return new u2.m(key, (NavigableSet) collection, null);
            }
            if (collection instanceof SortedSet) {
                return new u2.o(key, (SortedSet) collection, null);
            }
            return collection instanceof Set ? new u2.n(key, (Set) collection) : new u2.k(key, collection, null);
        }
    }

    public static class d<K, V> extends s4<K, V> {

        @g17
        @i48
        private static final long serialVersionUID = 0;
        public transient qqf<? extends Set<V>> C;

        public d(Map<K, Collection<V>> map, qqf<? extends Set<V>> factory) {
            super(map);
            this.C = (qqf) bqc.checkNotNull(factory);
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            this.C = (qqf) object;
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            u((Map) object2);
        }

        @g17
        @i48
        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.C);
            stream.writeObject(o());
        }

        @Override // defpackage.u2, defpackage.f3
        public Map<K, Collection<V>> a() {
            return r();
        }

        @Override // defpackage.u2, defpackage.f3
        public Set<K> c() {
            return s();
        }

        @Override // defpackage.s4, defpackage.u2
        public <E> Collection<E> v(Collection<E> collection) {
            if (collection instanceof NavigableSet) {
                return sne.unmodifiableNavigableSet((NavigableSet) collection);
            }
            return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // defpackage.s4, defpackage.u2
        public Collection<V> w(@kzb K key, Collection<V> collection) {
            if (collection instanceof NavigableSet) {
                return new u2.m(key, (NavigableSet) collection, null);
            }
            return collection instanceof SortedSet ? new u2.o(key, (SortedSet) collection, null) : new u2.n(key, (Set) collection);
        }

        @Override // defpackage.s4, defpackage.u2
        /* JADX INFO: renamed from: y */
        public Set<V> p() {
            return this.C.get();
        }
    }

    public static class e<K, V> extends y4<K, V> {

        @g17
        @i48
        private static final long serialVersionUID = 0;
        public transient qqf<? extends SortedSet<V>> C;

        @tv1
        public transient Comparator<? super V> F;

        public e(Map<K, Collection<V>> map, qqf<? extends SortedSet<V>> factory) {
            super(map);
            this.C = (qqf) bqc.checkNotNull(factory);
            this.F = factory.get().comparator();
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            qqf<? extends SortedSet<V>> qqfVar = (qqf) object;
            this.C = qqfVar;
            this.F = qqfVar.get().comparator();
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            u((Map) object2);
        }

        @g17
        @i48
        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.C);
            stream.writeObject(o());
        }

        @Override // defpackage.y4, defpackage.s4
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public SortedSet<V> p() {
            return this.C.get();
        }

        @Override // defpackage.u2, defpackage.f3
        public Map<K, Collection<V>> a() {
            return r();
        }

        @Override // defpackage.u2, defpackage.f3
        public Set<K> c() {
            return s();
        }

        @Override // defpackage.d9f
        @tv1
        public Comparator<? super V> valueComparator() {
            return this.F;
        }
    }

    public static abstract class f<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        public abstract ena<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            return a().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            return a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    public static class g<K, V> extends g3<K> {

        @zoh
        public final ena<K, V> c;

        public class a extends png<Map.Entry<K, Collection<V>>, nna.a<K>> {

            /* JADX INFO: renamed from: hna$g$a$a, reason: collision with other inner class name */
            public class C0402a extends ona.f<K> {
                public final /* synthetic */ Map.Entry a;
                public final /* synthetic */ a b;

                public C0402a(final a this$1, final Map.Entry val$backingEntry) {
                    this.a = val$backingEntry;
                    this.b = this$1;
                }

                @Override // nna.a
                public int getCount() {
                    return ((Collection) this.a.getValue()).size();
                }

                @Override // nna.a
                @kzb
                public K getElement() {
                    return (K) this.a.getKey();
                }
            }

            public a(Iterator backingIterator) {
                super(backingIterator);
            }

            @Override // defpackage.png
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public nna.a<K> a(final Map.Entry<K, Collection<V>> backingEntry) {
                return new C0402a(this, backingEntry);
            }
        }

        public g(ena<K, V> multimap) {
            this.c = multimap;
        }

        @Override // defpackage.g3
        public int b() {
            return this.c.asMap().size();
        }

        @Override // defpackage.g3
        public Iterator<K> c() {
            throw new AssertionError("should never be called");
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public boolean contains(@tv1 Object element) {
            return this.c.containsKey(element);
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            Collection collection = (Collection) lg9.y(this.c.asMap(), element);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // defpackage.g3
        public Iterator<nna.a<K>> d() {
            return new a(this.c.asMap().entrySet().iterator());
        }

        @Override // defpackage.g3, defpackage.nna
        public Set<K> elementSet() {
            return this.c.keySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
        public Iterator<K> iterator() {
            return lg9.r(this.c.entries().iterator());
        }

        @Override // defpackage.g3, defpackage.nna
        public int remove(@tv1 Object element, int occurrences) {
            a82.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(element);
            }
            Collection collection = (Collection) lg9.y(this.c.asMap(), element);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (occurrences >= size) {
                collection.clear();
            } else {
                Iterator it = collection.iterator();
                for (int i = 0; i < occurrences; i++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public int size() {
            return this.c.size();
        }
    }

    public static class h<K, V> extends f3<K, V> implements one<K, V>, Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        public final Map<K, V> f;

        public class a extends sne.k<V> {
            public final /* synthetic */ Object a;
            public final /* synthetic */ h b;

            /* JADX INFO: renamed from: hna$h$a$a, reason: collision with other inner class name */
            public class C0403a implements Iterator<V> {
                public int a;

                public C0403a() {
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.a == 0) {
                        a aVar = a.this;
                        if (aVar.b.f.containsKey(aVar.a)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Iterator
                @kzb
                public V next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.a++;
                    a aVar = a.this;
                    return (V) w1b.a(aVar.b.f.get(aVar.a));
                }

                @Override // java.util.Iterator
                public void remove() {
                    a82.e(this.a == 1);
                    this.a = -1;
                    a aVar = a.this;
                    aVar.b.f.remove(aVar.a);
                }
            }

            public a(final h this$0, final Object val$key) {
                this.a = val$key;
                this.b = this$0;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<V> iterator() {
                return new C0403a();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.b.f.containsKey(this.a) ? 1 : 0;
            }
        }

        public h(Map<K, V> map) {
            this.f = (Map) bqc.checkNotNull(map);
        }

        @Override // defpackage.f3
        public Map<K, Collection<V>> a() {
            return new a(this);
        }

        @Override // defpackage.f3
        public Collection<Map.Entry<K, V>> b() {
            throw new AssertionError("unreachable");
        }

        @Override // defpackage.f3
        public Set<K> c() {
            return this.f.keySet();
        }

        @Override // defpackage.ena
        public void clear() {
            this.f.clear();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean containsEntry(@tv1 Object key, @tv1 Object value) {
            return this.f.entrySet().contains(lg9.immutableEntry(key, value));
        }

        @Override // defpackage.ena
        public boolean containsKey(@tv1 Object key) {
            return this.f.containsKey(key);
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean containsValue(@tv1 Object value) {
            return this.f.containsValue(value);
        }

        @Override // defpackage.f3
        public nna<K> d() {
            return new g(this);
        }

        @Override // defpackage.f3
        public Collection<V> e() {
            return this.f.values();
        }

        @Override // defpackage.f3
        public Iterator<Map.Entry<K, V>> f() {
            return this.f.entrySet().iterator();
        }

        @Override // defpackage.f3, defpackage.ena
        public int hashCode() {
            return this.f.hashCode();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean put(@kzb K key, @kzb V value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean putAll(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean remove(@tv1 Object key, @tv1 Object value) {
            return this.f.entrySet().remove(lg9.immutableEntry(key, value));
        }

        @Override // defpackage.ena
        public int size() {
            return this.f.size();
        }

        @Override // defpackage.f3, defpackage.ena
        public Set<Map.Entry<K, V>> entries() {
            return this.f.entrySet();
        }

        @Override // defpackage.ena
        public Set<V> get(@kzb final K key) {
            return new a(this, key);
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean putAll(ena<? extends K, ? extends V> multimap) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ena
        public Set<V> removeAll(@tv1 Object key) {
            HashSet hashSet = new HashSet(2);
            if (!this.f.containsKey(key)) {
                return hashSet;
            }
            hashSet.add(this.f.remove(key));
            return hashSet;
        }

        @Override // defpackage.f3, defpackage.ena
        public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class i<K, V1, V2> extends j<K, V1, V2> implements lw8<K, V2> {
        public i(lw8<K, V1> fromMultimap, lg9.t<? super K, ? super V1, V2> transformer) {
            super(fromMultimap, transformer);
        }

        @Override // hna.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public List<V2> lambda$createAsMap$0(@kzb K key, Collection<V1> values) {
            return dy8.transform((List) values, lg9.j(this.m, key));
        }

        @Override // hna.j, defpackage.ena
        public List<V2> get(@kzb K key) {
            return i(key, this.f.get(key));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // hna.j, defpackage.ena
        public List<V2> removeAll(@tv1 Object key) {
            return i(key, this.f.removeAll(key));
        }

        @Override // hna.j, defpackage.f3, defpackage.ena
        public List<V2> replaceValues(@kzb K key, Iterable<? extends V2> values) {
            throw new UnsupportedOperationException();
        }
    }

    public static class j<K, V1, V2> extends f3<K, V2> {
        public final ena<K, V1> f;
        public final lg9.t<? super K, ? super V1, V2> m;

        public j(ena<K, V1> fromMultimap, final lg9.t<? super K, ? super V1, V2> transformer) {
            this.f = (ena) bqc.checkNotNull(fromMultimap);
            this.m = (lg9.t) bqc.checkNotNull(transformer);
        }

        @Override // defpackage.f3
        public Map<K, Collection<V2>> a() {
            return lg9.transformEntries(this.f.asMap(), new lg9.t() { // from class: ina
                @Override // lg9.t
                public final Object transformEntry(Object obj, Object obj2) {
                    return this.a.lambda$createAsMap$0(obj, (Collection) obj2);
                }
            });
        }

        @Override // defpackage.f3
        public Collection<Map.Entry<K, V2>> b() {
            return new f3.a();
        }

        @Override // defpackage.f3
        public Set<K> c() {
            return this.f.keySet();
        }

        @Override // defpackage.ena
        public void clear() {
            this.f.clear();
        }

        @Override // defpackage.ena
        public boolean containsKey(@tv1 Object key) {
            return this.f.containsKey(key);
        }

        @Override // defpackage.f3
        public nna<K> d() {
            return this.f.keys();
        }

        @Override // defpackage.f3
        public Collection<V2> e() {
            return p82.transform(this.f.entries(), lg9.g(this.m));
        }

        @Override // defpackage.f3
        public Iterator<Map.Entry<K, V2>> f() {
            return f48.transform(this.f.entries().iterator(), lg9.f(this.m));
        }

        @Override // defpackage.ena
        public Collection<V2> get(@kzb final K key) {
            return lambda$createAsMap$0(key, this.f.get(key));
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Collection<V2> lambda$createAsMap$0(@kzb K key, Collection<V1> values) {
            bn6 bn6VarJ = lg9.j(this.m, key);
            return values instanceof List ? dy8.transform((List) values, bn6VarJ) : p82.transform(values, bn6VarJ);
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean isEmpty() {
            return this.f.isEmpty();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean put(@kzb K key, @kzb V2 value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean putAll(@kzb K key, Iterable<? extends V2> values) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.f3, defpackage.ena
        public boolean remove(@tv1 Object key, @tv1 Object value) {
            return get(key).remove(value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ena
        public Collection<V2> removeAll(@tv1 Object key) {
            return lambda$createAsMap$0(key, this.f.removeAll(key));
        }

        @Override // defpackage.f3, defpackage.ena
        public Collection<V2> replaceValues(@kzb K key, Iterable<? extends V2> values) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.ena
        public int size() {
            return this.f.size();
        }

        @Override // defpackage.f3, defpackage.ena
        public boolean putAll(ena<? extends K, ? extends V2> multimap) {
            throw new UnsupportedOperationException();
        }
    }

    public static class k<K, V> extends l<K, V> implements lw8<K, V> {
        private static final long serialVersionUID = 0;

        public k(lw8<K, V> delegate) {
            super(delegate);
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public List<V> get(@kzb K key) {
            return Collections.unmodifiableList(m().get((Object) key));
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public List<V> removeAll(@tv1 Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public List<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // hna.l, defpackage.wg6, defpackage.ch6
        /* JADX INFO: renamed from: delegate */
        public lw8<K, V> m() {
            return (lw8) super.m();
        }
    }

    public static class l<K, V> extends wg6<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final ena<K, V> a;

        @tv1
        @jm8
        public transient Collection<Map.Entry<K, V>> b;

        @tv1
        @jm8
        public transient nna<K> c;

        @tv1
        @jm8
        public transient Set<K> d;

        @tv1
        @jm8
        public transient Collection<V> e;

        @tv1
        @jm8
        public transient Map<K, Collection<V>> f;

        public l(final ena<K, V> delegate) {
            this.a = (ena) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.wg6, defpackage.ena
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map = this.f;
            if (map != null) {
                return map;
            }
            Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(lg9.transformValues(this.a.asMap(), new bn6() { // from class: jna
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return hna.b((Collection) obj);
                }
            }));
            this.f = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }

        @Override // defpackage.wg6, defpackage.ena
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.wg6, defpackage.ena
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection = this.b;
            if (collection != null) {
                return collection;
            }
            Collection<Map.Entry<K, V>> collectionUnmodifiableEntries = hna.unmodifiableEntries(this.a.entries());
            this.b = collectionUnmodifiableEntries;
            return collectionUnmodifiableEntries;
        }

        @Override // defpackage.wg6, defpackage.ena
        public Collection<V> get(@kzb K key) {
            return hna.unmodifiableValueCollection(this.a.get(key));
        }

        @Override // defpackage.wg6, defpackage.ena
        public Set<K> keySet() {
            Set<K> set = this.d;
            if (set != null) {
                return set;
            }
            Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.a.keySet());
            this.d = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // defpackage.wg6, defpackage.ena
        public nna<K> keys() {
            nna<K> nnaVar = this.c;
            if (nnaVar != null) {
                return nnaVar;
            }
            nna<K> nnaVarUnmodifiableMultiset = ona.unmodifiableMultiset(this.a.keys());
            this.c = nnaVarUnmodifiableMultiset;
            return nnaVarUnmodifiableMultiset;
        }

        @Override // defpackage.wg6, defpackage.ena
        public boolean put(@kzb K key, @kzb V value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.wg6, defpackage.ena
        public boolean putAll(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.wg6, defpackage.ena
        public boolean remove(@tv1 Object key, @tv1 Object value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.wg6, defpackage.ena
        public Collection<V> removeAll(@tv1 Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.wg6, defpackage.ena
        public Collection<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.wg6, defpackage.ena
        public Collection<V> values() {
            Collection<V> collection = this.e;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.a.values());
            this.e = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }

        @Override // defpackage.wg6, defpackage.ch6
        /* JADX INFO: renamed from: delegate */
        public ena<K, V> m() {
            return this.a;
        }

        @Override // defpackage.wg6, defpackage.ena
        public boolean putAll(ena<? extends K, ? extends V> multimap) {
            throw new UnsupportedOperationException();
        }
    }

    public static class m<K, V> extends l<K, V> implements one<K, V> {
        private static final long serialVersionUID = 0;

        public m(one<K, V> delegate) {
            super(delegate);
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public Set<Map.Entry<K, V>> entries() {
            return lg9.E(m().entries());
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public Set<V> get(@kzb K key) {
            return Collections.unmodifiableSet(m().get((Object) key));
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public Set<V> removeAll(@tv1 Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // hna.l, defpackage.wg6, defpackage.ena
        public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // hna.l, defpackage.wg6, defpackage.ch6
        /* JADX INFO: renamed from: delegate */
        public one<K, V> m() {
            return (one) super.m();
        }
    }

    private hna() {
    }

    public static <K, V> Map<K, List<V>> asMap(lw8<K, V> lw8Var) {
        return lw8Var.asMap();
    }

    public static /* synthetic */ Collection b(Collection collection) {
        return unmodifiableValueCollection(collection);
    }

    public static boolean c(ena<?, ?> multimap, @tv1 Object object) {
        if (object == multimap) {
            return true;
        }
        if (object instanceof ena) {
            return multimap.asMap().equals(((ena) object).asMap());
        }
        return false;
    }

    public static <K, V> ena<K, V> filterEntries(ena<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
        bqc.checkNotNull(entryPredicate);
        if (unfiltered instanceof one) {
            return filterEntries((one) unfiltered, (rqc) entryPredicate);
        }
        return unfiltered instanceof ik5 ? filterFiltered((ik5) unfiltered, entryPredicate) : new ck5((ena) bqc.checkNotNull(unfiltered), entryPredicate);
    }

    private static <K, V> ena<K, V> filterFiltered(ik5<K, V> multimap, rqc<? super Map.Entry<K, V>> entryPredicate) {
        return new ck5(multimap.unfiltered(), vqc.and(multimap.entryPredicate(), entryPredicate));
    }

    public static <K, V> ena<K, V> filterKeys(ena<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        if (unfiltered instanceof one) {
            return filterKeys((one) unfiltered, (rqc) keyPredicate);
        }
        if (unfiltered instanceof lw8) {
            return filterKeys((lw8) unfiltered, (rqc) keyPredicate);
        }
        if (!(unfiltered instanceof gk5)) {
            return unfiltered instanceof ik5 ? filterFiltered((ik5) unfiltered, lg9.t(keyPredicate)) : new gk5(unfiltered, keyPredicate);
        }
        gk5 gk5Var = (gk5) unfiltered;
        return new gk5(gk5Var.f, vqc.and(gk5Var.m, keyPredicate));
    }

    public static <K, V> ena<K, V> filterValues(ena<K, V> unfiltered, final rqc<? super V> valuePredicate) {
        return filterEntries(unfiltered, lg9.I(valuePredicate));
    }

    @ye7
    public static <T, K, V, M extends ena<K, V>> Collector<T, ?, M> flatteningToMultimap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends Stream<? extends V>> valueFunction, Supplier<M> multimapSupplier) {
        return y72.F(keyFunction, valueFunction, multimapSupplier);
    }

    public static <K, V> one<K, V> forMap(Map<K, V> map) {
        return new h(map);
    }

    public static <K, V> sk7<K, V> index(Iterable<V> values, bn6<? super V, K> keyFunction) {
        return index(values.iterator(), keyFunction);
    }

    @vn1
    public static <K, V, M extends ena<K, V>> M invertFrom(ena<? extends V, ? extends K> source, M dest) {
        bqc.checkNotNull(dest);
        for (Map.Entry<? extends V, ? extends K> entry : source.entries()) {
            dest.put(entry.getValue(), entry.getKey());
        }
        return dest;
    }

    public static <K, V> lw8<K, V> newListMultimap(Map<K, Collection<V>> map, final qqf<? extends List<V>> factory) {
        return new b(map, factory);
    }

    public static <K, V> ena<K, V> newMultimap(Map<K, Collection<V>> map, final qqf<? extends Collection<V>> factory) {
        return new c(map, factory);
    }

    public static <K, V> one<K, V> newSetMultimap(Map<K, Collection<V>> map, final qqf<? extends Set<V>> factory) {
        return new d(map, factory);
    }

    public static <K, V> d9f<K, V> newSortedSetMultimap(Map<K, Collection<V>> map, final qqf<? extends SortedSet<V>> factory) {
        return new e(map, factory);
    }

    @i48
    public static <K, V> lw8<K, V> synchronizedListMultimap(lw8<K, V> multimap) {
        return btf.i(multimap, null);
    }

    @i48
    public static <K, V> ena<K, V> synchronizedMultimap(ena<K, V> multimap) {
        return btf.k(multimap, null);
    }

    @i48
    public static <K, V> one<K, V> synchronizedSetMultimap(one<K, V> multimap) {
        return btf.s(multimap, null);
    }

    @i48
    public static <K, V> d9f<K, V> synchronizedSortedSetMultimap(d9f<K, V> multimap) {
        return btf.u(multimap, null);
    }

    @ye7
    public static <T, K, V, M extends ena<K, V>> Collector<T, ?, M> toMultimap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, Supplier<M> multimapSupplier) {
        return y72.W(keyFunction, valueFunction, multimapSupplier);
    }

    public static <K, V1, V2> ena<K, V2> transformEntries(ena<K, V1> fromMap, lg9.t<? super K, ? super V1, V2> transformer) {
        return new j(fromMap, transformer);
    }

    public static <K, V1, V2> ena<K, V2> transformValues(ena<K, V1> fromMultimap, final bn6<? super V1, V2> function) {
        bqc.checkNotNull(function);
        return transformEntries(fromMultimap, lg9.h(function));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> Collection<Map.Entry<K, V>> unmodifiableEntries(Collection<Map.Entry<K, V>> entries) {
        return entries instanceof Set ? lg9.E((Set) entries) : new lg9.m0(Collections.unmodifiableCollection(entries));
    }

    public static <K, V> lw8<K, V> unmodifiableListMultimap(lw8<K, V> delegate) {
        return ((delegate instanceof k) || (delegate instanceof sk7)) ? delegate : new k(delegate);
    }

    public static <K, V> ena<K, V> unmodifiableMultimap(ena<K, V> delegate) {
        return ((delegate instanceof l) || (delegate instanceof al7)) ? delegate : new l(delegate);
    }

    public static <K, V> one<K, V> unmodifiableSetMultimap(one<K, V> delegate) {
        return ((delegate instanceof m) || (delegate instanceof pl7)) ? delegate : new m(delegate);
    }

    public static <K, V> d9f<K, V> unmodifiableSortedSetMultimap(d9f<K, V> delegate) {
        return delegate instanceof n ? delegate : new n(delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> Collection<V> unmodifiableValueCollection(Collection<V> collection) {
        if (collection instanceof SortedSet) {
            return Collections.unmodifiableSortedSet((SortedSet) collection);
        }
        if (collection instanceof Set) {
            return Collections.unmodifiableSet((Set) collection);
        }
        return collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static class n<K, V> extends m<K, V> implements d9f<K, V> {
        private static final long serialVersionUID = 0;

        public n(d9f<K, V> delegate) {
            super(delegate);
        }

        @Override // defpackage.d9f
        @tv1
        public Comparator<? super V> valueComparator() {
            return m().valueComparator();
        }

        @Override // hna.m, hna.l, defpackage.wg6, defpackage.ena
        public SortedSet<V> get(@kzb K key) {
            return Collections.unmodifiableSortedSet(m().get((Object) key));
        }

        @Override // hna.m, hna.l, defpackage.wg6, defpackage.ena
        public SortedSet<V> removeAll(@tv1 Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // hna.m, hna.l, defpackage.wg6, defpackage.ena
        public SortedSet<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // hna.m, hna.l, defpackage.wg6, defpackage.ch6
        /* JADX INFO: renamed from: delegate */
        public d9f<K, V> m() {
            return (d9f) super.m();
        }
    }

    public static <K, V> Map<K, Set<V>> asMap(one<K, V> oneVar) {
        return oneVar.asMap();
    }

    public static <K, V> one<K, V> filterValues(one<K, V> unfiltered, final rqc<? super V> valuePredicate) {
        return filterEntries((one) unfiltered, lg9.I(valuePredicate));
    }

    public static <K, V> sk7<K, V> index(Iterator<V> values, bn6<? super V, K> keyFunction) {
        bqc.checkNotNull(keyFunction);
        sk7.a aVarBuilder = sk7.builder();
        while (values.hasNext()) {
            V next = values.next();
            bqc.checkNotNull(next, values);
            aVarBuilder.put((Object) keyFunction.apply(next), (Object) next);
        }
        return aVarBuilder.build();
    }

    public static <K, V1, V2> lw8<K, V2> transformEntries(lw8<K, V1> fromMap, lg9.t<? super K, ? super V1, V2> transformer) {
        return new i(fromMap, transformer);
    }

    public static <K, V> Map<K, SortedSet<V>> asMap(d9f<K, V> d9fVar) {
        return d9fVar.asMap();
    }

    private static <K, V> one<K, V> filterFiltered(kk5<K, V> multimap, rqc<? super Map.Entry<K, V>> entryPredicate) {
        return new ek5(multimap.unfiltered(), vqc.and(multimap.entryPredicate(), entryPredicate));
    }

    @Deprecated
    public static <K, V> lw8<K, V> unmodifiableListMultimap(sk7<K, V> delegate) {
        return (lw8) bqc.checkNotNull(delegate);
    }

    @Deprecated
    public static <K, V> ena<K, V> unmodifiableMultimap(al7<K, V> delegate) {
        return (ena) bqc.checkNotNull(delegate);
    }

    @Deprecated
    public static <K, V> one<K, V> unmodifiableSetMultimap(pl7<K, V> delegate) {
        return (one) bqc.checkNotNull(delegate);
    }

    public static <K, V> Map<K, Collection<V>> asMap(ena<K, V> multimap) {
        return multimap.asMap();
    }

    public static <K, V1, V2> lw8<K, V2> transformValues(lw8<K, V1> fromMultimap, final bn6<? super V1, V2> function) {
        bqc.checkNotNull(function);
        return transformEntries((lw8) fromMultimap, lg9.h(function));
    }

    public static <K, V> one<K, V> filterEntries(one<K, V> unfiltered, rqc<? super Map.Entry<K, V>> entryPredicate) {
        bqc.checkNotNull(entryPredicate);
        if (unfiltered instanceof kk5) {
            return filterFiltered((kk5) unfiltered, (rqc) entryPredicate);
        }
        return new ek5((one) bqc.checkNotNull(unfiltered), entryPredicate);
    }

    public static <K, V> one<K, V> filterKeys(one<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        if (unfiltered instanceof hk5) {
            hk5 hk5Var = (hk5) unfiltered;
            return new hk5(hk5Var.unfiltered(), vqc.and(hk5Var.m, keyPredicate));
        }
        if (unfiltered instanceof kk5) {
            return filterFiltered((kk5) unfiltered, lg9.t(keyPredicate));
        }
        return new hk5(unfiltered, keyPredicate);
    }

    public static <K, V> lw8<K, V> filterKeys(lw8<K, V> unfiltered, final rqc<? super K> keyPredicate) {
        if (unfiltered instanceof fk5) {
            fk5 fk5Var = (fk5) unfiltered;
            return new fk5(fk5Var.unfiltered(), vqc.and(fk5Var.m, keyPredicate));
        }
        return new fk5(unfiltered, keyPredicate);
    }
}
