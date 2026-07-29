package defpackage;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public final class prg<K extends Comparable, V> implements t6d<K, V> {
    public static final t6d<Comparable<?>, Object> b = new a();
    public final NavigableMap<sd3<K>, c<K, V>> a = lg9.newTreeMap();

    public class a implements t6d<Comparable<?>, Object> {
        @Override // defpackage.t6d
        public Map<p6d<Comparable<?>>, Object> asDescendingMapOfRanges() {
            return Collections.emptyMap();
        }

        @Override // defpackage.t6d
        public Map<p6d<Comparable<?>>, Object> asMapOfRanges() {
            return Collections.emptyMap();
        }

        @Override // defpackage.t6d
        public void clear() {
        }

        @Override // defpackage.t6d
        @tv1
        public Object get(Comparable<?> key) {
            return null;
        }

        @Override // defpackage.t6d
        @tv1
        public Map.Entry<p6d<Comparable<?>>, Object> getEntry(Comparable<?> key) {
            return null;
        }

        @Override // defpackage.t6d
        public void put(p6d<Comparable<?>> range, Object value) {
            bqc.checkNotNull(range);
            throw new IllegalArgumentException("Cannot insert range " + range + " into an empty subRangeMap");
        }

        @Override // defpackage.t6d
        public void putAll(t6d<Comparable<?>, ? extends Object> rangeMap) {
            if (!rangeMap.asMapOfRanges().isEmpty()) {
                throw new IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
            }
        }

        @Override // defpackage.t6d
        public void putCoalescing(p6d<Comparable<?>> range, Object value) {
            bqc.checkNotNull(range);
            throw new IllegalArgumentException("Cannot insert range " + range + " into an empty subRangeMap");
        }

        @Override // defpackage.t6d
        public void remove(p6d<Comparable<?>> range) {
            bqc.checkNotNull(range);
        }

        @Override // defpackage.t6d
        public p6d<Comparable<?>> span() {
            throw new NoSuchElementException();
        }

        @Override // defpackage.t6d
        public t6d<Comparable<?>, Object> subRangeMap(p6d<Comparable<?>> range) {
            bqc.checkNotNull(range);
            return this;
        }
    }

    public final class b extends lg9.a0<p6d<K>, V> {
        public final Iterable<Map.Entry<p6d<K>, V>> a;

        public b(Iterable<c<K, V>> entryIterable) {
            this.a = entryIterable;
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<p6d<K>, V>> a() {
            return this.a.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return get(key) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object obj) {
            if (!(obj instanceof p6d)) {
                return null;
            }
            p6d p6dVar = (p6d) obj;
            c cVar = (c) prg.this.a.get(p6dVar.a);
            if (cVar == null || !cVar.getKey().equals(p6dVar)) {
                return null;
            }
            return (V) cVar.getValue();
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return prg.this.a.size();
        }
    }

    public static final class c<K extends Comparable, V> extends y2<p6d<K>, V> {
        public final p6d<K> a;
        public final V b;

        public c(sd3<K> lowerBound, sd3<K> upperBound, V value) {
            this(p6d.b(lowerBound, upperBound), value);
        }

        public sd3<K> a() {
            return (sd3<K>) this.a.a;
        }

        public sd3<K> b() {
            return (sd3<K>) this.a.b;
        }

        public boolean contains(K value) {
            return this.a.contains(value);
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        public c(p6d<K> range, V value) {
            this.a = range;
            this.b = value;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        public p6d<K> getKey() {
            return this.a;
        }
    }

    public class d implements t6d<K, V> {
        public final p6d<K> a;

        public class a extends prg<K, V>.d.b {

            /* JADX INFO: renamed from: prg$d$a$a, reason: collision with other inner class name */
            public class C0602a extends d2<Map.Entry<p6d<K>, V>> {
                public final /* synthetic */ Iterator c;
                public final /* synthetic */ a d;

                public C0602a(final a this$2, final Iterator val$backingItr) {
                    this.c = val$backingItr;
                    this.d = this$2;
                }

                @Override // defpackage.d2
                @tv1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<p6d<K>, V> computeNext() {
                    if (!this.c.hasNext()) {
                        return (Map.Entry) a();
                    }
                    c cVar = (c) this.c.next();
                    return cVar.b().compareTo((sd3) d.this.a.a) <= 0 ? (Map.Entry) a() : lg9.immutableEntry(cVar.getKey().intersection(d.this.a), cVar.getValue());
                }
            }

            public a() {
                super();
            }

            @Override // prg.d.b
            public Iterator<Map.Entry<p6d<K>, V>> b() {
                return d.this.a.isEmpty() ? f48.d() : new C0602a(this, prg.this.a.headMap(d.this.a.b, false).descendingMap().values().iterator());
            }
        }

        public class b extends AbstractMap<p6d<K>, V> {

            public class a extends lg9.b0<p6d<K>, V> {
                public a(Map map) {
                    super(map);
                }

                @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(@tv1 Object o) {
                    return b.this.remove(o) != null;
                }

                @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> c) {
                    return b.this.removeEntryIf(vqc.compose(vqc.not(vqc.in(c)), lg9.q()));
                }
            }

            /* JADX INFO: renamed from: prg$d$b$b, reason: collision with other inner class name */
            public class C0603b extends lg9.s<p6d<K>, V> {
                public C0603b() {
                }

                @Override // lg9.s
                public Map<p6d<K>, V> a() {
                    return b.this;
                }

                @Override // lg9.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean isEmpty() {
                    return !iterator().hasNext();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<p6d<K>, V>> iterator() {
                    return b.this.b();
                }

                @Override // lg9.s, sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> c) {
                    return b.this.removeEntryIf(vqc.not(vqc.in(c)));
                }

                @Override // lg9.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return f48.size(iterator());
                }
            }

            public class c extends d2<Map.Entry<p6d<K>, V>> {
                public final /* synthetic */ Iterator c;
                public final /* synthetic */ b d;

                public c(final b this$2, final Iterator val$backingItr) {
                    this.c = val$backingItr;
                    this.d = this$2;
                }

                @Override // defpackage.d2
                @tv1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<p6d<K>, V> computeNext() {
                    while (this.c.hasNext()) {
                        c cVar = (c) this.c.next();
                        if (cVar.a().compareTo((sd3) d.this.a.b) >= 0) {
                            return (Map.Entry) a();
                        }
                        if (cVar.b().compareTo((sd3) d.this.a.a) > 0) {
                            return lg9.immutableEntry(cVar.getKey().intersection(d.this.a), cVar.getValue());
                        }
                    }
                    return (Map.Entry) a();
                }
            }

            /* JADX INFO: renamed from: prg$d$b$d, reason: collision with other inner class name */
            public class C0604d extends lg9.q0<p6d<K>, V> {
                public C0604d(Map map) {
                    super(map);
                }

                @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(Collection<?> c) {
                    return b.this.removeEntryIf(vqc.compose(vqc.in(c), lg9.F()));
                }

                @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(Collection<?> c) {
                    return b.this.removeEntryIf(vqc.compose(vqc.not(vqc.in(c)), lg9.F()));
                }
            }

            public b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean removeEntryIf(rqc<? super Map.Entry<p6d<K>, V>> predicate) {
                ArrayList arrayListNewArrayList = dy8.newArrayList();
                for (Map.Entry<p6d<K>, V> entry : entrySet()) {
                    if (predicate.apply(entry)) {
                        arrayListNewArrayList.add(entry.getKey());
                    }
                }
                Iterator it = arrayListNewArrayList.iterator();
                while (it.hasNext()) {
                    prg.this.remove((p6d) it.next());
                }
                return !arrayListNewArrayList.isEmpty();
            }

            public Iterator<Map.Entry<p6d<K>, V>> b() {
                if (d.this.a.isEmpty()) {
                    return f48.d();
                }
                return new c(this, prg.this.a.tailMap((sd3) tia.firstNonNull((sd3) prg.this.a.floorKey(d.this.a.a), d.this.a.a), true).values().iterator());
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                d.this.clear();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(@tv1 Object key) {
                return get(key) != null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<Map.Entry<p6d<K>, V>> entrySet() {
                return new C0603b();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.AbstractMap, java.util.Map
            @tv1
            public V get(@tv1 Object obj) {
                c cVar;
                try {
                    if (obj instanceof p6d) {
                        p6d p6dVar = (p6d) obj;
                        if (d.this.a.encloses(p6dVar) && !p6dVar.isEmpty()) {
                            if (p6dVar.a.compareTo((sd3) d.this.a.a) == 0) {
                                Map.Entry entryFloorEntry = prg.this.a.floorEntry(p6dVar.a);
                                cVar = entryFloorEntry != null ? (c) entryFloorEntry.getValue() : null;
                            } else {
                                cVar = (c) prg.this.a.get(p6dVar.a);
                            }
                            if (cVar != null && cVar.getKey().isConnected(d.this.a) && cVar.getKey().intersection(d.this.a).equals(p6dVar)) {
                                return (V) cVar.getValue();
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<p6d<K>> keySet() {
                return new a(this);
            }

            @Override // java.util.AbstractMap, java.util.Map
            @tv1
            public V remove(@tv1 Object obj) {
                V v = (V) get(obj);
                if (v == null) {
                    return null;
                }
                Objects.requireNonNull(obj);
                prg.this.remove((p6d) obj);
                return v;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Collection<V> values() {
                return new C0604d(this);
            }
        }

        public d(p6d<K> subRange) {
            this.a = subRange;
        }

        @Override // defpackage.t6d
        public Map<p6d<K>, V> asDescendingMapOfRanges() {
            return new a();
        }

        @Override // defpackage.t6d
        public Map<p6d<K>, V> asMapOfRanges() {
            return new b();
        }

        @Override // defpackage.t6d
        public void clear() {
            prg.this.remove(this.a);
        }

        @Override // defpackage.t6d
        public boolean equals(@tv1 Object o) {
            if (o instanceof t6d) {
                return asMapOfRanges().equals(((t6d) o).asMapOfRanges());
            }
            return false;
        }

        @Override // defpackage.t6d
        @tv1
        public V get(K k) {
            if (this.a.contains(k)) {
                return (V) prg.this.get(k);
            }
            return null;
        }

        @Override // defpackage.t6d
        @tv1
        public Map.Entry<p6d<K>, V> getEntry(K k) {
            Map.Entry<p6d<K>, V> entry;
            if (!this.a.contains(k) || (entry = prg.this.getEntry(k)) == null) {
                return null;
            }
            return lg9.immutableEntry(entry.getKey().intersection(this.a), entry.getValue());
        }

        @Override // defpackage.t6d
        public int hashCode() {
            return asMapOfRanges().hashCode();
        }

        @Override // defpackage.t6d
        public void put(p6d<K> range, V value) {
            bqc.checkArgument(this.a.encloses(range), "Cannot put range %s into a subRangeMap(%s)", range, this.a);
            prg.this.put(range, value);
        }

        @Override // defpackage.t6d
        public void putAll(t6d<K, ? extends V> rangeMap) {
            if (rangeMap.asMapOfRanges().isEmpty()) {
                return;
            }
            p6d<K> p6dVarSpan = rangeMap.span();
            bqc.checkArgument(this.a.encloses(p6dVarSpan), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", p6dVarSpan, this.a);
            prg.this.putAll(rangeMap);
        }

        @Override // defpackage.t6d
        public void putCoalescing(p6d<K> range, V value) {
            if (prg.this.a.isEmpty() || !this.a.encloses(range)) {
                put(range, value);
            } else {
                put(prg.this.coalescedRange(range, bqc.checkNotNull(value)).intersection(this.a), value);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.t6d
        public void remove(p6d<K> p6dVar) {
            if (p6dVar.isConnected(this.a)) {
                prg.this.remove(p6dVar.intersection(this.a));
            }
        }

        @Override // defpackage.t6d
        public p6d<K> span() {
            sd3 sd3Var;
            Map.Entry entryFloorEntry = prg.this.a.floorEntry(this.a.a);
            if (entryFloorEntry == null || ((c) entryFloorEntry.getValue()).b().compareTo((sd3) this.a.a) <= 0) {
                sd3Var = (sd3) prg.this.a.ceilingKey(this.a.a);
                if (sd3Var == null || sd3Var.compareTo((sd3) this.a.b) >= 0) {
                    throw new NoSuchElementException();
                }
            } else {
                sd3Var = this.a.a;
            }
            Map.Entry entryLowerEntry = prg.this.a.lowerEntry(this.a.b);
            if (entryLowerEntry != null) {
                return p6d.b(sd3Var, ((c) entryLowerEntry.getValue()).b().compareTo((sd3) this.a.b) >= 0 ? this.a.b : ((c) entryLowerEntry.getValue()).b());
            }
            throw new NoSuchElementException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.t6d
        public t6d<K, V> subRangeMap(p6d<K> p6dVar) {
            return !p6dVar.isConnected(this.a) ? prg.this.emptySubRangeMap() : prg.this.subRangeMap(p6dVar.intersection(this.a));
        }

        @Override // defpackage.t6d
        public String toString() {
            return asMapOfRanges().toString();
        }
    }

    private prg() {
    }

    private static <K extends Comparable, V> p6d<K> coalesce(p6d<K> p6dVar, V v, @tv1 Map.Entry<sd3<K>, c<K, V>> entry) {
        return (entry != null && entry.getValue().getKey().isConnected(p6dVar) && entry.getValue().getValue().equals(v)) ? (p6d<K>) p6dVar.span(entry.getValue().getKey()) : p6dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public p6d<K> coalescedRange(p6d<K> p6dVar, V v) {
        return coalesce(coalesce(p6dVar, v, this.a.lowerEntry((sd3<K>) p6dVar.a)), v, this.a.floorEntry((sd3<K>) p6dVar.b));
    }

    public static <K extends Comparable, V> prg<K, V> create() {
        return new prg<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t6d<K, V> emptySubRangeMap() {
        return b;
    }

    private void putRangeMapEntry(sd3<K> lowerBound, sd3<K> upperBound, V value) {
        this.a.put(lowerBound, new c<>(lowerBound, upperBound, value));
    }

    @Override // defpackage.t6d
    public Map<p6d<K>, V> asDescendingMapOfRanges() {
        return new b(this.a.descendingMap().values());
    }

    @Override // defpackage.t6d
    public Map<p6d<K>, V> asMapOfRanges() {
        return new b(this.a.values());
    }

    @Override // defpackage.t6d
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.t6d
    public boolean equals(@tv1 Object o) {
        if (o instanceof t6d) {
            return asMapOfRanges().equals(((t6d) o).asMapOfRanges());
        }
        return false;
    }

    @Override // defpackage.t6d
    @tv1
    public V get(K key) {
        Map.Entry<p6d<K>, V> entry = getEntry(key);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    @Override // defpackage.t6d
    @tv1
    public Map.Entry<p6d<K>, V> getEntry(K key) {
        Map.Entry<sd3<K>, c<K, V>> entryFloorEntry = this.a.floorEntry(sd3.d(key));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(key)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // defpackage.t6d
    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.t6d
    public void put(p6d<K> p6dVar, V v) {
        if (p6dVar.isEmpty()) {
            return;
        }
        bqc.checkNotNull(v);
        remove(p6dVar);
        this.a.put((sd3<K>) p6dVar.a, new c<>(p6dVar, v));
    }

    @Override // defpackage.t6d
    public void putAll(t6d<K, ? extends V> rangeMap) {
        for (Map.Entry<p6d<K>, ? extends V> entry : rangeMap.asMapOfRanges().entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t6d
    public void putCoalescing(p6d<K> range, V value) {
        if (this.a.isEmpty()) {
            put(range, value);
        } else {
            put(coalescedRange(range, bqc.checkNotNull(value)), value);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.t6d
    public void remove(p6d<K> p6dVar) {
        if (p6dVar.isEmpty()) {
            return;
        }
        Map.Entry<sd3<K>, c<K, V>> entryLowerEntry = this.a.lowerEntry((sd3<K>) p6dVar.a);
        if (entryLowerEntry != null) {
            c<K, V> value = entryLowerEntry.getValue();
            if (value.b().compareTo((sd3) p6dVar.a) > 0) {
                if (value.b().compareTo((sd3) p6dVar.b) > 0) {
                    putRangeMapEntry(p6dVar.b, value.b(), entryLowerEntry.getValue().getValue());
                }
                putRangeMapEntry(value.a(), p6dVar.a, entryLowerEntry.getValue().getValue());
            }
        }
        Map.Entry<sd3<K>, c<K, V>> entryLowerEntry2 = this.a.lowerEntry((sd3<K>) p6dVar.b);
        if (entryLowerEntry2 != null) {
            c<K, V> value2 = entryLowerEntry2.getValue();
            if (value2.b().compareTo((sd3) p6dVar.b) > 0) {
                putRangeMapEntry(p6dVar.b, value2.b(), entryLowerEntry2.getValue().getValue());
            }
        }
        this.a.subMap((sd3<K>) p6dVar.a, (sd3<K>) p6dVar.b).clear();
    }

    @Override // defpackage.t6d
    public p6d<K> span() {
        Map.Entry<sd3<K>, c<K, V>> entryFirstEntry = this.a.firstEntry();
        Map.Entry<sd3<K>, c<K, V>> entryLastEntry = this.a.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return p6d.b(entryFirstEntry.getValue().getKey().a, entryLastEntry.getValue().getKey().b);
    }

    @Override // defpackage.t6d
    public t6d<K, V> subRangeMap(p6d<K> subRange) {
        return subRange.equals(p6d.all()) ? this : new d(subRange);
    }

    @Override // defpackage.t6d
    public String toString() {
        return this.a.values().toString();
    }
}
