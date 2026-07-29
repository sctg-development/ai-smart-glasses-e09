package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class sk7<K, V> extends al7<K, V> implements lw8<K, V> {

    @g17
    @i48
    private static final long serialVersionUID = 0;

    @tv1
    @zpd
    @jm8
    public transient sk7<V, K> C;

    public static final class a<K, V> extends al7.c<K, V> {
        public a() {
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
        public sk7<K, V> build() {
            return (sk7) super.build();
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
            super.putAll((Object) key, (Object[]) values);
            return this;
        }

        @Override // al7.c
        @vn1
        public a<K, V> putAll(ena<? extends K, ? extends V> multimap) {
            super.putAll((ena) multimap);
            return this;
        }
    }

    public sk7(uk7<K, qk7<V>> map, int size) {
        super(map, size);
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> a<K, V> builderWithExpectedKeys(int expectedKeys) {
        a82.b(expectedKeys, "expectedKeys");
        return new a<>(expectedKeys);
    }

    public static <K, V> sk7<K, V> copyOf(ena<? extends K, ? extends V> multimap) {
        if (multimap.isEmpty()) {
            return of();
        }
        if (multimap instanceof sk7) {
            sk7<K, V> sk7Var = (sk7) multimap;
            if (!sk7Var.l()) {
                return sk7Var;
            }
        }
        return o(multimap.asMap().entrySet(), null);
    }

    @ye7
    public static <T, K, V> Collector<T, ?, sk7<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        return y72.D(keyFunction, valuesFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private sk7<V, K> invert() {
        a aVarBuilder = builder();
        i3h it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.put(entry.getValue(), entry.getKey());
        }
        sk7<V, K> sk7VarBuild = aVarBuilder.build();
        sk7VarBuild.C = this;
        return sk7VarBuild;
    }

    public static <K, V> sk7<K, V> n(Collection<? extends Map.Entry<K, gk7.b<V>>> mapEntries, @tv1 Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return of();
        }
        uk7.d dVar = new uk7.d(mapEntries.size());
        int size = 0;
        for (Map.Entry<K, gk7.b<V>> entry : mapEntries) {
            K key = entry.getKey();
            qk7.a aVar = (qk7.a) entry.getValue();
            qk7 qk7VarBuild = valueComparator == null ? aVar.build() : aVar.c(valueComparator);
            dVar.put(key, qk7VarBuild);
            size += qk7VarBuild.size();
        }
        return new sk7<>(dVar.buildOrThrow(), size);
    }

    public static <K, V> sk7<K, V> o(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> mapEntries, @tv1 Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return of();
        }
        uk7.d dVar = new uk7.d(mapEntries.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : mapEntries) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            qk7 qk7VarCopyOf = valueComparator == null ? qk7.copyOf((Collection) value) : qk7.sortedCopyOf(valueComparator, value);
            if (!qk7VarCopyOf.isEmpty()) {
                dVar.put(key, qk7VarCopyOf);
                size += qk7VarCopyOf.size();
            }
        }
        return new sk7<>(dVar.buildOrThrow(), size);
    }

    public static <K, V> sk7<K, V> of() {
        return xr4.F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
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
            qk7.a aVarBuilder = qk7.builder();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = stream.readObject();
                Objects.requireNonNull(object2);
                aVarBuilder.add(object2);
            }
            dVarBuilder.put(object, aVarBuilder.build());
            i2 += i4;
        }
        try {
            al7.e.a.b(this, dVarBuilder.buildOrThrow());
            al7.e.b.a(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    @ye7
    public static <T, K, V> Collector<T, ?, sk7<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.L(keyFunction, valueFunction);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        die.j(this, stream);
    }

    public static <K, V> sk7<K, V> of(K k1, V v1) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        return aVarBuilder.build();
    }

    @Override // defpackage.al7
    public sk7<V, K> inverse() {
        sk7<V, K> sk7Var = this.C;
        if (sk7Var != null) {
            return sk7Var;
        }
        sk7<V, K> sk7VarInvert = invert();
        this.C = sk7VarInvert;
        return sk7VarInvert;
    }

    @Override // defpackage.al7, defpackage.ena
    public qk7<V> get(K key) {
        qk7<V> qk7Var = (qk7) this.f.get(key);
        return qk7Var == null ? qk7.of() : qk7Var;
    }

    @Override // defpackage.al7, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final qk7<V> removeAll(@tv1 Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.al7, defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final qk7<V> replaceValues(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> sk7<K, V> of(K k1, V v1, K k2, V v2) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        return aVarBuilder.build();
    }

    public static <K, V> sk7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return new a().putAll((Iterable) entries).build();
    }

    public static <K, V> sk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        aVarBuilder.put((Object) k3, (Object) v3);
        return aVarBuilder.build();
    }

    public static <K, V> sk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        aVarBuilder.put((Object) k3, (Object) v3);
        aVarBuilder.put((Object) k4, (Object) v4);
        return aVarBuilder.build();
    }

    public static <K, V> sk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        a aVarBuilder = builder();
        aVarBuilder.put((Object) k1, (Object) v1);
        aVarBuilder.put((Object) k2, (Object) v2);
        aVarBuilder.put((Object) k3, (Object) v3);
        aVarBuilder.put((Object) k4, (Object) v4);
        aVarBuilder.put((Object) k5, (Object) v5);
        return aVarBuilder.build();
    }
}
