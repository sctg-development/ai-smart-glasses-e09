package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public class ck5<K, V> extends f3<K, V> implements ik5<K, V> {
    public final ena<K, V> f;
    public final rqc<? super Map.Entry<K, V>> m;

    public class a extends lg9.r0<K, Collection<V>> {

        /* JADX INFO: renamed from: ck5$a$a, reason: collision with other inner class name */
        public class C0221a extends lg9.s<K, Collection<V>> {

            /* JADX INFO: renamed from: ck5$a$a$a, reason: collision with other inner class name */
            public class C0222a extends d2<Map.Entry<K, Collection<V>>> {
                public final Iterator<Map.Entry<K, Collection<V>>> c;

                public C0222a() {
                    this.c = ck5.this.f.asMap().entrySet().iterator();
                }

                @Override // defpackage.d2
                @tv1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, Collection<V>> computeNext() {
                    while (this.c.hasNext()) {
                        Map.Entry<K, Collection<V>> next = this.c.next();
                        K key = next.getKey();
                        Collection collectionI = ck5.i(next.getValue(), new c(key));
                        if (!collectionI.isEmpty()) {
                            return lg9.immutableEntry(key, collectionI);
                        }
                    }
                    return a();
                }
            }

            public C0221a() {
            }

            @Override // lg9.s
            public Map<K, Collection<V>> a() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C0222a();
            }

            @Override // lg9.s, sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c) {
                return ck5.this.j(vqc.in(c));
            }

            @Override // lg9.s, sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c) {
                return ck5.this.j(vqc.not(vqc.in(c)));
            }

            @Override // lg9.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return f48.size(iterator());
            }
        }

        public class b extends lg9.b0<K, Collection<V>> {
            public b() {
                super(a.this);
            }

            @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object o) {
                return a.this.remove(o) != null;
            }

            @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c) {
                return ck5.this.j(lg9.t(vqc.in(c)));
            }

            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c) {
                return ck5.this.j(lg9.t(vqc.not(vqc.in(c))));
            }
        }

        public class c extends lg9.q0<K, Collection<V>> {
            public c() {
                super(a.this);
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@tv1 Object o) {
                if (!(o instanceof Collection)) {
                    return false;
                }
                Collection collection = (Collection) o;
                Iterator<Map.Entry<K, Collection<V>>> it = ck5.this.f.asMap().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<K, Collection<V>> next = it.next();
                    Collection collectionI = ck5.i(next.getValue(), new c(next.getKey()));
                    if (!collectionI.isEmpty() && collection.equals(collectionI)) {
                        if (collectionI.size() == next.getValue().size()) {
                            it.remove();
                            return true;
                        }
                        collectionI.clear();
                        return true;
                    }
                }
                return false;
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> c) {
                return ck5.this.j(lg9.I(vqc.in(c)));
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> c) {
                return ck5.this.j(lg9.I(vqc.not(vqc.in(c))));
            }
        }

        public a() {
        }

        @Override // lg9.r0
        public Collection<Collection<V>> a() {
            return new c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            ck5.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return get(key) != null;
        }

        @Override // lg9.r0
        public Set<Map.Entry<K, Collection<V>>> createEntrySet() {
            return new C0221a();
        }

        @Override // lg9.r0
        public Set<K> createKeySet() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Collection<V> get(@tv1 Object key) {
            Collection<V> collection = ck5.this.f.asMap().get(key);
            if (collection == null) {
                return null;
            }
            Collection<V> collectionI = ck5.i(collection, new c(key));
            if (collectionI.isEmpty()) {
                return null;
            }
            return collectionI;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Collection<V> remove(@tv1 Object key) {
            Collection<V> collection = ck5.this.f.asMap().get(key);
            if (collection == null) {
                return null;
            }
            ArrayList arrayListNewArrayList = dy8.newArrayList();
            Iterator<V> it = collection.iterator();
            while (it.hasNext()) {
                V next = it.next();
                if (ck5.this.satisfies(key, next)) {
                    it.remove();
                    arrayListNewArrayList.add(next);
                }
            }
            if (arrayListNewArrayList.isEmpty()) {
                return null;
            }
            return ck5.this.f instanceof one ? Collections.unmodifiableSet(sne.newLinkedHashSet(arrayListNewArrayList)) : Collections.unmodifiableList(arrayListNewArrayList);
        }
    }

    public class b extends hna.g<K, V> {

        public class a extends ona.i<K> {
            public a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ boolean lambda$removeEntriesIf$0(rqc rqcVar, Map.Entry entry) {
                return rqcVar.apply(ona.immutableEntry(entry.getKey(), ((Collection) entry.getValue()).size()));
            }

            private boolean removeEntriesIf(final rqc<? super nna.a<K>> predicate) {
                return ck5.this.j(new rqc() { // from class: dk5
                    @Override // defpackage.rqc
                    public final boolean apply(Object obj) {
                        return ck5.b.a.lambda$removeEntriesIf$0(predicate, (Map.Entry) obj);
                    }
                });
            }

            @Override // ona.i
            public nna<K> a() {
                return b.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<nna.a<K>> iterator() {
                return b.this.d();
            }

            @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c) {
                return removeEntriesIf(vqc.in(c));
            }

            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c) {
                return removeEntriesIf(vqc.not(vqc.in(c)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return ck5.this.keySet().size();
            }
        }

        public b() {
            super(ck5.this);
        }

        @Override // defpackage.g3, defpackage.nna
        public Set<nna.a<K>> entrySet() {
            return new a();
        }

        @Override // hna.g, defpackage.g3, defpackage.nna
        public int remove(@tv1 Object key, int occurrences) {
            a82.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(key);
            }
            Collection<V> collection = ck5.this.f.asMap().get(key);
            int i = 0;
            if (collection == null) {
                return 0;
            }
            Iterator<V> it = collection.iterator();
            while (it.hasNext()) {
                if (ck5.this.satisfies(key, it.next()) && (i = i + 1) <= occurrences) {
                    it.remove();
                }
            }
            return i;
        }
    }

    public final class c implements rqc<V> {

        @kzb
        public final K a;

        public c(K key) {
            this.a = key;
        }

        @Override // defpackage.rqc
        public boolean apply(@kzb V value) {
            return ck5.this.satisfies(this.a, value);
        }
    }

    public ck5(ena<K, V> unfiltered, rqc<? super Map.Entry<K, V>> predicate) {
        this.f = (ena) bqc.checkNotNull(unfiltered);
        this.m = (rqc) bqc.checkNotNull(predicate);
    }

    public static <E> Collection<E> i(Collection<E> collection, rqc<? super E> predicate) {
        return collection instanceof Set ? sne.filter((Set) collection, predicate) : p82.filter(collection, predicate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean satisfies(@kzb K key, @kzb V value) {
        return this.m.apply(lg9.immutableEntry(key, value));
    }

    @Override // defpackage.f3
    public Map<K, Collection<V>> a() {
        return new a();
    }

    @Override // defpackage.f3
    public Collection<Map.Entry<K, V>> b() {
        return i(this.f.entries(), this.m);
    }

    @Override // defpackage.f3
    public Set<K> c() {
        return asMap().keySet();
    }

    @Override // defpackage.ena
    public void clear() {
        entries().clear();
    }

    @Override // defpackage.ena
    public boolean containsKey(@tv1 Object key) {
        return asMap().get(key) != null;
    }

    @Override // defpackage.f3
    public nna<K> d() {
        return new b();
    }

    @Override // defpackage.f3
    public Collection<V> e() {
        return new jk5(this);
    }

    @Override // defpackage.ik5
    public rqc<? super Map.Entry<K, V>> entryPredicate() {
        return this.m;
    }

    @Override // defpackage.f3
    public Iterator<Map.Entry<K, V>> f() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.ena
    public Collection<V> get(@kzb K key) {
        return i(this.f.get(key), new c(key));
    }

    public boolean j(rqc<? super Map.Entry<K, Collection<V>>> predicate) {
        Iterator<Map.Entry<K, Collection<V>>> it = this.f.asMap().entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Map.Entry<K, Collection<V>> next = it.next();
            K key = next.getKey();
            Collection collectionI = i(next.getValue(), new c(key));
            if (!collectionI.isEmpty() && predicate.apply(lg9.immutableEntry(key, collectionI))) {
                if (collectionI.size() == next.getValue().size()) {
                    it.remove();
                } else {
                    collectionI.clear();
                }
                z = true;
            }
        }
        return z;
    }

    public Collection<V> k() {
        return this.f instanceof one ? Collections.emptySet() : Collections.emptyList();
    }

    @Override // defpackage.ena
    public Collection<V> removeAll(@tv1 Object key) {
        return (Collection) tia.firstNonNull(asMap().remove(key), k());
    }

    @Override // defpackage.ena
    public int size() {
        return entries().size();
    }

    @Override // defpackage.ik5
    public ena<K, V> unfiltered() {
        return this.f;
    }
}
