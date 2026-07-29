package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class pl7<K, V> extends al7<K, V> implements one<K, V> {

    @g17
    @i48
    private static final long serialVersionUID = 0;
    public final transient ml7<V> C;

    @tv1
    @zpd
    @jm8
    public transient pl7<V, K> F;

    @tv1
    @zpd
    @jm8
    public transient ml7<Map.Entry<K, V>> H;

    public static final class a<K, V> extends al7.c<K, V> {
        public a() {
        }

        @Override // al7.c
        public int c(int defaultExpectedValues, Iterable<?> values) {
            return values instanceof Set ? Math.max(defaultExpectedValues, ((Set) values).size()) : defaultExpectedValues;
        }

        @Override // al7.c
        public gk7.b<V> d(int expectedSize) {
            Comparator<? super V> comparator = this.c;
            return comparator == null ? ml7.builderWithExpectedSize(expectedSize) : new bm7.a(comparator, expectedSize);
        }

        @Override // al7.c
        @vn1
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a<K, V> a(al7.c<K, V> other) {
            super.a(other);
            return this;
        }

        public a(int expectedKeys) {
            super(expectedKeys);
        }

        @Override // al7.c
        public pl7<K, V> build() {
            Map<K, gk7.b<V>> map = this.a;
            if (map == null) {
                return pl7.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.b;
            if (comparator != null) {
                collectionEntrySet = wqb.from(comparator).a().immutableSortedCopy(collectionEntrySet);
            }
            return pl7.n(collectionEntrySet, this.c);
        }

        @Override // al7.c
        @vn1
        public a<K, V> expectedValuesPerKey(int expectedValuesPerKey) {
            super.expectedValuesPerKey(expectedValuesPerKey);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> orderKeysBy(Comparator<? super K> keyComparator) {
            super.orderKeysBy((Comparator) keyComparator);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> orderValuesBy(Comparator<? super V> valueComparator) {
            super.orderValuesBy((Comparator) valueComparator);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> put(K key, V value) {
            super.put((Object) key, (Object) value);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            super.put((Map.Entry) entry);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.putAll((Iterable) entries);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> putAll(K key, Iterable<? extends V> values) {
            super.putAll((Object) key, (Iterable) values);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> putAll(K key, V... values) {
            return putAll((Object) key, (Iterable) Arrays.asList(values));
        }

        @Override // al7.c
        @vn1
        public a<K, V> putAll(ena<? extends K, ? extends V> multimap) {
            for (Map.Entry<? extends K, Collection<? extends V>> entry : multimap.asMap().entrySet()) {
                putAll((Object) entry.getKey(), (Iterable) entry.getValue());
            }
            return this;
        }
    }

    public static final class b<K, V> extends ml7<Map.Entry<K, V>> {

        @zoh
        public final transient pl7<K, V> m;

        public b(pl7<K, V> multimap) {
            this.m = multimap;
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.m.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.m.size();
        }

        @Override // defpackage.ml7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i3h<Map.Entry<K, V>> iterator() {
            return this.m.f();
        }
    }

    @g17
    @i48
    public static final class c {
        public static final die.b<? super pl7<?, ?>> a = die.a(pl7.class, "emptySet");

        private c() {
        }
    }

    public pl7(uk7<K, ml7<V>> map, int size, @tv1 Comparator<? super V> valueComparator) {
        super(map, size);
        this.C = emptySet(valueComparator);
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> a<K, V> builderWithExpectedKeys(int expectedKeys) {
        a82.b(expectedKeys, "expectedKeys");
        return new a<>(expectedKeys);
    }

    public static <K, V> pl7<K, V> copyOf(ena<? extends K, ? extends V> multimap) {
        return copyOf(multimap, null);
    }

    private static <V> ml7<V> emptySet(@tv1 Comparator<? super V> valueComparator) {
        return valueComparator == null ? ml7.of() : bm7.l(valueComparator);
    }

    @ye7
    public static <T, K, V> Collector<T, ?, pl7<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        return y72.E(keyFunction, valuesFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private pl7<V, K> invert() {
        a aVarBuilder = builder();
        i3h it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.put(entry.getValue(), entry.getKey());
        }
        pl7<V, K> pl7VarBuild = aVarBuilder.build();
        pl7VarBuild.F = this;
        return pl7VarBuild;
    }

    public static <K, V> pl7<K, V> n(Collection<? extends Map.Entry<K, gk7.b<V>>> mapEntries, @tv1 Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return of();
        }
        uk7.d dVar = new uk7.d(mapEntries.size());
        int size = 0;
        for (Map.Entry<K, gk7.b<V>> entry : mapEntries) {
            K key = entry.getKey();
            ml7 ml7VarValueSet = valueSet(valueComparator, ((ml7.a) entry.getValue()).build());
            if (!ml7VarValueSet.isEmpty()) {
                dVar.put(key, ml7VarValueSet);
                size += ml7VarValueSet.size();
            }
        }
        return new pl7<>(dVar.buildOrThrow(), size, valueComparator);
    }

    public static <K, V> pl7<K, V> o(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> mapEntries, @tv1 Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return of();
        }
        uk7.d dVar = new uk7.d(mapEntries.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : mapEntries) {
            K key = entry.getKey();
            ml7 ml7VarValueSet = valueSet(valueComparator, entry.getValue());
            if (!ml7VarValueSet.isEmpty()) {
                dVar.put(key, ml7VarValueSet);
                size += ml7VarValueSet.size();
            }
        }
        return new pl7<>(dVar.buildOrThrow(), size, valueComparator);
    }

    public static <K, V> pl7<K, V> of() {
        return yr4.L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Comparator comparator = (Comparator) stream.readObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid key count " + i);
        }
        uk7.d dVarBuilder = uk7.builder();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            int i4 = stream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i4);
            }
            ml7.a aVarValuesBuilder = valuesBuilder(comparator);
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = stream.readObject();
                Objects.requireNonNull(object2);
                aVarValuesBuilder.add(object2);
            }
            ml7 ml7VarBuild = aVarValuesBuilder.build();
            if (ml7VarBuild.size() != i4) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            dVarBuilder.put(object, ml7VarBuild);
            i2 += i4;
        }
        try {
            al7.e.a.b(this, dVarBuilder.buildOrThrow());
            al7.e.b.a(this, i2);
            c.a.b(this, emptySet(comparator));
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    @ye7
    public static <T, K, V> Collector<T, ?, pl7<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.S(keyFunction, valueFunction);
    }

    private static <V> ml7<V> valueSet(@tv1 Comparator<? super V> valueComparator, Collection<? extends V> values) {
        return valueComparator == null ? ml7.copyOf((Collection) values) : bm7.copyOf((Comparator) valueComparator, (Collection) values);
    }

    private static <V> ml7.a<V> valuesBuilder(@tv1 Comparator<? super V> valueComparator) {
        return valueComparator == null ? new ml7.a<>() : new bm7.a(valueComparator);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(valueComparator());
        die.j(this, stream);
    }

    @tv1
    public Comparator<? super V> valueComparator() {
        ml7<V> ml7Var = this.C;
        if (ml7Var instanceof bm7) {
            return ((bm7) ml7Var).comparator();
        }
        return null;
    }

    private static <K, V> pl7<K, V> copyOf(ena<? extends K, ? extends V> multimap, @tv1 Comparator<? super V> valueComparator) {
        bqc.checkNotNull(multimap);
        if (multimap.isEmpty() && valueComparator == null) {
            return of();
        }
        if (multimap instanceof pl7) {
            pl7<K, V> pl7Var = (pl7) multimap;
            if (!pl7Var.l()) {
                return pl7Var;
            }
        }
        return o(multimap.asMap().entrySet(), valueComparator);
    }

    public static <K, V> pl7<K, V> of(K k1, V v1) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        return aVarBuilder.build();
    }

    @Override // defpackage.al7
    public pl7<V, K> inverse() {
        pl7<V, K> pl7Var = this.F;
        if (pl7Var != null) {
            return pl7Var;
        }
        pl7<V, K> pl7VarInvert = invert();
        this.F = pl7VarInvert;
        return pl7VarInvert;
    }

    @Override // defpackage.al7, defpackage.f3, defpackage.ena
    public ml7<Map.Entry<K, V>> entries() {
        ml7<Map.Entry<K, V>> ml7Var = this.H;
        if (ml7Var != null) {
            return ml7Var;
        }
        b bVar = new b(this);
        this.H = bVar;
        return bVar;
    }

    @Override // defpackage.al7, defpackage.ena
    public ml7<V> get(K key) {
        return (ml7) tia.firstNonNull((ml7) this.f.get(key), this.C);
    }

    @Override // defpackage.al7, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final ml7<V> removeAll(@tv1 Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.al7, defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final ml7<V> replaceValues(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> pl7<K, V> of(K k1, V v1, K k2, V v2) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        return aVarBuilder.build();
    }

    public static <K, V> pl7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return new a().putAll((Iterable) entries).build();
    }

    public static <K, V> pl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        aVarBuilder.put((Object) k3, (Object) v3);
        return aVarBuilder.build();
    }

    public static <K, V> pl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        aVarBuilder.put((Object) k3, (Object) v3);
        aVarBuilder.put((Object) k4, (Object) v4);
        return aVarBuilder.build();
    }

    public static <K, V> pl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        aVarBuilder.put((Object) k3, (Object) v3);
        aVarBuilder.put((Object) k4, (Object) v4);
        aVarBuilder.put((Object) k5, (Object) v5);
        return aVarBuilder.build();
    }
}
