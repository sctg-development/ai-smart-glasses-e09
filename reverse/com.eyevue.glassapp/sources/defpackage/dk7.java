package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public abstract class dk7<K, V> extends uk7<K, V> implements gz0<K, V> {
    private static final long serialVersionUID = 912559;

    public static final class a<K, V> extends uk7.d<K, V> {
        public a() {
        }

        @Override // uk7.d
        @vn1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K, V> a(uk7.d<K, V> builder) {
            super.a(builder);
            return this;
        }

        public a(int size) {
            super(size);
        }

        @Override // uk7.d
        public dk7<K, V> build() {
            return buildOrThrow();
        }

        @Override // uk7.d
        @ka4
        @Deprecated
        public dk7<K, V> buildKeepingLast() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // uk7.d
        public dk7<K, V> buildOrThrow() {
            int i = this.c;
            if (i == 0) {
                return dk7.of();
            }
            if (this.a != null) {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, i * 2);
                }
                uk7.d.b(this.b, this.c, this.a);
            }
            this.d = true;
            return new ifd(this.b, this.c);
        }

        @Override // uk7.d
        @vn1
        public a<K, V> orderEntriesByValue(Comparator<? super V> valueComparator) {
            super.orderEntriesByValue((Comparator) valueComparator);
            return this;
        }

        @Override // uk7.d
        @vn1
        public a<K, V> put(K key, V value) {
            super.put((Object) key, (Object) value);
            return this;
        }

        @Override // uk7.d
        @vn1
        public a<K, V> putAll(Map<? extends K, ? extends V> map) {
            super.putAll((Map) map);
            return this;
        }

        @Override // uk7.d
        @vn1
        public a<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            super.put((Map.Entry) entry);
            return this;
        }

        @Override // uk7.d
        @vn1
        public a<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.putAll((Iterable) entries);
            return this;
        }
    }

    @i48
    public static class b<K, V> extends uk7.e<K, V> {
        private static final long serialVersionUID = 0;

        public b(dk7<K, V> bimap) {
            super(bimap);
        }

        @Override // uk7.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K, V> b(int size) {
            return new a<>(size);
        }
    }

    public static <K, V> a<K, V> builder() {
        return new a<>();
    }

    public static <K, V> a<K, V> builderWithExpectedSize(int expectedSize) {
        a82.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    public static <K, V> dk7<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof dk7) {
            dk7<K, V> dk7Var = (dk7) map;
            if (!dk7Var.h()) {
                return dk7Var;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    public static <K, V> dk7<K, V> of() {
        return ifd.L;
    }

    @SafeVarargs
    public static <K, V> dk7<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entries) {
        return copyOf((Iterable) Arrays.asList(entries));
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @ye7
    public static <T, K, V> Collector<T, ?, dk7<K, V>> toImmutableBiMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.G(keyFunction, valueFunction);
    }

    @ka4("Use toImmutableBiMap")
    @Deprecated
    @ye7
    public static <T, K, V> Collector<T, ?, uk7<K, V>> toImmutableMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gz0
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final V forcePut(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gz0
    public abstract dk7<V, K> inverse();

    @Override // defpackage.uk7
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ml7<V> e() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.uk7
    @i48
    public Object writeReplace() {
        return new b(this);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1) {
        a82.a(k1, v1);
        return new ifd(new Object[]{k1, v1}, 1);
    }

    @ka4("Use toImmutableBiMap")
    @Deprecated
    @ye7
    public static <T, K, V> Collector<T, ?, uk7<K, V>> toImmutableMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        return new ifd(new Object[]{k1, v1, k2, v2}, 2);
    }

    @Override // defpackage.uk7, java.util.Map, defpackage.gz0
    public ml7<V> values() {
        return inverse().keySet();
    }

    public static <K, V> dk7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return new a(entries instanceof Collection ? ((Collection) entries).size() : 4).putAll((Iterable) entries).build();
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3}, 3);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4}, 4);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5}, 5);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6}, 6);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7}, 7);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        a82.a(k8, v8);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8}, 8);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        a82.a(k8, v8);
        a82.a(k9, v9);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9}, 9);
    }

    public static <K, V> dk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        a82.a(k8, v8);
        a82.a(k9, v9);
        a82.a(k10, v10);
        return new ifd(new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10}, 10);
    }
}
