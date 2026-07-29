package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@ma4("Use ImmutableMap.of or another implementation")
@np4
public abstract class uk7<K, V> implements Map<K, V>, Serializable {
    public static final Map.Entry<?, ?>[] e = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    @tv1
    @zpd
    @jm8
    public transient ml7<Map.Entry<K, V>> a;

    @tv1
    @zpd
    @jm8
    public transient ml7<K> b;

    @tv1
    @zpd
    @jm8
    public transient gk7<V> c;

    @tv1
    @jm8
    public transient pl7<K, V> d;

    public class a extends i3h<K> {
        public final /* synthetic */ i3h a;
        public final /* synthetic */ uk7 b;

        public a(final uk7 this$0, final i3h val$entryIterator) {
            this.a = val$entryIterator;
            this.b = this$0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.a.next()).getKey();
        }
    }

    public static abstract class b<K, V> extends uk7<K, V> {

        public class a extends xk7<K, V> {
            public a() {
            }

            @Override // defpackage.xk7
            public uk7<K, V> j() {
                return b.this;
            }

            @Override // defpackage.xk7, defpackage.ml7, defpackage.gk7
            @g17
            @i48
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public i3h<Map.Entry<K, V>> iterator() {
                return b.this.j();
            }
        }

        @Override // defpackage.uk7
        public ml7<Map.Entry<K, V>> c() {
            return new a();
        }

        @Override // defpackage.uk7
        public ml7<K> d() {
            return new yk7(this);
        }

        @Override // defpackage.uk7
        public gk7<V> e() {
            return new zk7(this);
        }

        @Override // defpackage.uk7, java.util.Map, java.util.SortedMap
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        public abstract i3h<Map.Entry<K, V>> j();

        @Override // defpackage.uk7, java.util.Map, java.util.SortedMap
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // defpackage.uk7, java.util.Map, defpackage.gz0
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }

        @Override // defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class c extends b<K, ml7<V>> {

        public class a extends i3h<Map.Entry<K, ml7<V>>> {
            public final /* synthetic */ Iterator a;
            public final /* synthetic */ c b;

            /* JADX INFO: renamed from: uk7$c$a$a, reason: collision with other inner class name */
            public class C0715a extends y2<K, ml7<V>> {
                public final /* synthetic */ Map.Entry a;
                public final /* synthetic */ a b;

                public C0715a(final a this$2, final Map.Entry val$backingEntry) {
                    this.a = val$backingEntry;
                    this.b = this$2;
                }

                @Override // defpackage.y2, java.util.Map.Entry
                public K getKey() {
                    return (K) this.a.getKey();
                }

                @Override // defpackage.y2, java.util.Map.Entry
                public ml7<V> getValue() {
                    return ml7.of(this.a.getValue());
                }
            }

            public a(final c this$1, final Iterator val$backingIterator) {
                this.a = val$backingIterator;
                this.b = this$1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, ml7<V>> next() {
                return new C0715a(this, (Map.Entry) this.a.next());
            }
        }

        private c() {
        }

        @Override // defpackage.uk7, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return uk7.this.containsKey(key);
        }

        @Override // uk7.b, defpackage.uk7
        public ml7<K> d() {
            return uk7.this.keySet();
        }

        @Override // defpackage.uk7
        public boolean g() {
            return uk7.this.g();
        }

        @Override // defpackage.uk7
        public boolean h() {
            return uk7.this.h();
        }

        @Override // defpackage.uk7, java.util.Map
        public int hashCode() {
            return uk7.this.hashCode();
        }

        @Override // uk7.b
        public i3h<Map.Entry<K, ml7<V>>> j() {
            return new a(this, uk7.this.entrySet().iterator());
        }

        @Override // java.util.Map
        public int size() {
            return uk7.this.size();
        }

        @Override // uk7.b, defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        public /* synthetic */ c(uk7 uk7Var, a aVar) {
            this();
        }

        @Override // defpackage.uk7, java.util.Map
        @tv1
        public ml7<V> get(@tv1 Object key) {
            Object obj = uk7.this.get(key);
            if (obj == null) {
                return null;
            }
            return ml7.of(obj);
        }
    }

    @ma4
    public static class d<K, V> {

        @tv1
        public Comparator<? super V> a;
        public Object[] b;
        public int c;
        public boolean d;
        public a e;

        public static final class a {
            public final Object a;
            public final Object b;
            public final Object c;

            public a(Object key, Object value1, Object value2) {
                this.a = key;
                this.b = value1;
                this.c = value2;
            }

            public IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.a + "=" + this.b + " and " + this.a + "=" + this.c);
            }
        }

        public d() {
            this(4);
        }

        public static <V> void b(Object[] alternatingKeysAndValues, int size, Comparator<? super V> valueComparator) {
            Map.Entry[] entryArr = new Map.Entry[size];
            for (int i = 0; i < size; i++) {
                int i2 = i * 2;
                Object obj = alternatingKeysAndValues[i2];
                Objects.requireNonNull(obj);
                Object obj2 = alternatingKeysAndValues[i2 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, size, wqb.from(valueComparator).onResultOf(lg9.F()));
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = i3 * 2;
                alternatingKeysAndValues[i4] = entryArr[i3].getKey();
                alternatingKeysAndValues[i4 + 1] = entryArr[i3].getValue();
            }
        }

        private uk7<K, V> build(boolean throwIfDuplicateKeys) {
            Object[] objArrLastEntryForEachKey;
            a aVar;
            a aVar2;
            if (throwIfDuplicateKeys && (aVar2 = this.e) != null) {
                throw aVar2.a();
            }
            int length = this.c;
            if (this.a == null) {
                objArrLastEntryForEachKey = this.b;
            } else {
                if (this.d) {
                    this.b = Arrays.copyOf(this.b, length * 2);
                }
                objArrLastEntryForEachKey = this.b;
                if (!throwIfDuplicateKeys) {
                    objArrLastEntryForEachKey = lastEntryForEachKey(objArrLastEntryForEachKey, this.c);
                    if (objArrLastEntryForEachKey.length < this.b.length) {
                        length = objArrLastEntryForEachKey.length >>> 1;
                    }
                }
                b(objArrLastEntryForEachKey, length, this.a);
            }
            this.d = true;
            kfd kfdVarK = kfd.k(length, objArrLastEntryForEachKey, this);
            if (!throwIfDuplicateKeys || (aVar = this.e) == null) {
                return kfdVarK;
            }
            throw aVar.a();
        }

        private void ensureCapacity(int minCapacity) {
            int i = minCapacity * 2;
            Object[] objArr = this.b;
            if (i > objArr.length) {
                this.b = Arrays.copyOf(objArr, gk7.b.a(objArr.length, i));
                this.d = false;
            }
        }

        private Object[] lastEntryForEachKey(Object[] localAlternatingKeysAndValues, int size) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i = size - 1; i >= 0; i--) {
                Object obj = localAlternatingKeysAndValues[i * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i);
                }
            }
            if (bitSet.isEmpty()) {
                return localAlternatingKeysAndValues;
            }
            Object[] objArr = new Object[(size - bitSet.cardinality()) * 2];
            int i2 = 0;
            int i3 = 0;
            while (i2 < size * 2) {
                if (bitSet.get(i2 >>> 1)) {
                    i2 += 2;
                } else {
                    int i4 = i3 + 1;
                    int i5 = i2 + 1;
                    Object obj2 = localAlternatingKeysAndValues[i2];
                    Objects.requireNonNull(obj2);
                    objArr[i3] = obj2;
                    i3 += 2;
                    i2 += 2;
                    Object obj3 = localAlternatingKeysAndValues[i5];
                    Objects.requireNonNull(obj3);
                    objArr[i4] = obj3;
                }
            }
            return objArr;
        }

        @vn1
        public d<K, V> a(d<K, V> other) {
            bqc.checkNotNull(other);
            ensureCapacity(this.c + other.c);
            System.arraycopy(other.b, 0, this.b, this.c * 2, other.c * 2);
            this.c += other.c;
            return this;
        }

        public uk7<K, V> buildKeepingLast() {
            return build(false);
        }

        public uk7<K, V> buildOrThrow() {
            return build(true);
        }

        @vn1
        public d<K, V> orderEntriesByValue(Comparator<? super V> valueComparator) {
            bqc.checkState(this.a == null, "valueComparator was already set");
            this.a = (Comparator) bqc.checkNotNull(valueComparator, "valueComparator");
            return this;
        }

        @vn1
        public d<K, V> put(K key, V value) {
            ensureCapacity(this.c + 1);
            a82.a(key, value);
            Object[] objArr = this.b;
            int i = this.c;
            objArr[i * 2] = key;
            objArr[(i * 2) + 1] = value;
            this.c = i + 1;
            return this;
        }

        @vn1
        public d<K, V> putAll(Map<? extends K, ? extends V> map) {
            return putAll(map.entrySet());
        }

        public d(int initialCapacity) {
            this.b = new Object[initialCapacity * 2];
            this.c = 0;
            this.d = false;
        }

        @vn1
        public d<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            if (entries instanceof Collection) {
                ensureCapacity(this.c + ((Collection) entries).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = entries.iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        @vn1
        public d<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            return put(entry.getKey(), entry.getValue());
        }

        public uk7<K, V> build() {
            return buildOrThrow();
        }
    }

    @i48
    public static class e<K, V> implements Serializable {
        public static final boolean c = true;
        private static final long serialVersionUID = 0;
        public final Object a;
        public final Object b;

        public e(uk7<K, V> map) {
            Object[] objArr = new Object[map.size()];
            Object[] objArr2 = new Object[map.size()];
            i3h<Map.Entry<K, V>> it = map.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i] = next.getKey();
                objArr2[i] = next.getValue();
                i++;
            }
            this.a = objArr;
            this.b = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object a() {
            Object[] objArr = (Object[]) this.a;
            Object[] objArr2 = (Object[]) this.b;
            d<K, V> dVarB = b(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                dVarB.put(objArr[i], objArr2[i]);
            }
            return dVarB.buildOrThrow();
        }

        public d<K, V> b(int size) {
            return new d<>(size);
        }

        public final Object readResolve() {
            Object obj = this.a;
            if (!(obj instanceof ml7)) {
                return a();
            }
            ml7 ml7Var = (ml7) obj;
            gk7 gk7Var = (gk7) this.b;
            d<K, V> dVarB = b(ml7Var.size());
            i3h it = ml7Var.iterator();
            i3h it2 = gk7Var.iterator();
            while (it.hasNext()) {
                dVarB.put(it.next(), it2.next());
            }
            return dVarB.buildOrThrow();
        }
    }

    public static void a(boolean safe, String conflictDescription, Object entry1, Object entry2) {
        if (!safe) {
            throw b(conflictDescription, entry1, entry2);
        }
    }

    public static IllegalArgumentException b(String conflictDescription, Object entry1, Object entry2) {
        return new IllegalArgumentException("Multiple entries with same " + conflictDescription + ": " + entry1 + " and " + entry2);
    }

    public static <K, V> d<K, V> builder() {
        return new d<>();
    }

    public static <K, V> d<K, V> builderWithExpectedSize(int expectedSize) {
        a82.b(expectedSize, "expectedSize");
        return new d<>(expectedSize);
    }

    public static <K, V> uk7<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof uk7) && !(map instanceof SortedMap)) {
            uk7<K, V> uk7Var = (uk7) map;
            if (!uk7Var.h()) {
                return uk7Var;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map.Entry<K, V> f(K key, V value) {
        a82.a(key, value);
        return new AbstractMap.SimpleImmutableEntry(key, value);
    }

    public static <K, V> uk7<K, V> of() {
        return (uk7<K, V>) kfd.Q;
    }

    @SafeVarargs
    public static <K, V> uk7<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entries) {
        return copyOf(Arrays.asList(entries));
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @ye7
    public static <T, K, V> Collector<T, ?, uk7<K, V>> toImmutableMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.M(keyFunction, valueFunction);
    }

    public pl7<K, V> asMultimap() {
        if (isEmpty()) {
            return pl7.of();
        }
        pl7<K, V> pl7Var = this.d;
        if (pl7Var != null) {
            return pl7Var;
        }
        pl7<K, V> pl7Var2 = new pl7<>(new c(this, null), size(), null);
        this.d = pl7Var2;
        return pl7Var2;
    }

    public abstract ml7<Map.Entry<K, V>> c();

    @Override // java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@tv1 Object key) {
        return get(key) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@tv1 Object value) {
        return values().contains(value);
    }

    public abstract ml7<K> d();

    public abstract gk7<V> e();

    @Override // java.util.Map
    public boolean equals(@tv1 Object object) {
        return lg9.o(this, object);
    }

    public boolean g() {
        return false;
    }

    @Override // java.util.Map
    @tv1
    public abstract V get(@tv1 Object key);

    @Override // java.util.Map
    @tv1
    public final V getOrDefault(@tv1 Object key, @tv1 V defaultValue) {
        V v = get(key);
        return v != null ? v : defaultValue;
    }

    public abstract boolean h();

    @Override // java.util.Map
    public int hashCode() {
        return sne.b(entrySet());
    }

    public i3h<K> i() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @vn1
    @Deprecated
    @tv1
    public final V remove(@tv1 Object o) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return lg9.A(this);
    }

    @i48
    public Object writeReplace() {
        return new e(this);
    }

    public static <K, V> uk7<K, V> of(K k1, V v1) {
        a82.a(k1, v1);
        return kfd.j(1, new Object[]{k1, v1});
    }

    @ye7
    public static <T, K, V> Collector<T, ?, uk7<K, V>> toImmutableMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return y72.N(keyFunction, valueFunction, mergeFunction);
    }

    @Override // java.util.Map, java.util.SortedMap
    public ml7<Map.Entry<K, V>> entrySet() {
        ml7<Map.Entry<K, V>> ml7Var = this.a;
        if (ml7Var != null) {
            return ml7Var;
        }
        ml7<Map.Entry<K, V>> ml7VarC = c();
        this.a = ml7VarC;
        return ml7VarC;
    }

    @Override // java.util.Map, java.util.SortedMap
    public ml7<K> keySet() {
        ml7<K> ml7Var = this.b;
        if (ml7Var != null) {
            return ml7Var;
        }
        ml7<K> ml7VarD = d();
        this.b = ml7VarD;
        return ml7VarD;
    }

    @Override // java.util.Map, defpackage.gz0
    public gk7<V> values() {
        gk7<V> gk7Var = this.c;
        if (gk7Var != null) {
            return gk7Var;
        }
        gk7<V> gk7VarE = e();
        this.c = gk7VarE;
        return gk7VarE;
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        return kfd.j(2, new Object[]{k1, v1, k2, v2});
    }

    public static <K, V> uk7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        d dVar = new d(entries instanceof Collection ? ((Collection) entries).size() : 4);
        dVar.putAll(entries);
        return dVar.build();
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        return kfd.j(3, new Object[]{k1, v1, k2, v2, k3, v3});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        return kfd.j(4, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        return kfd.j(5, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        return kfd.j(6, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        return kfd.j(7, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        a82.a(k8, v8);
        return kfd.j(8, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        a82.a(k1, v1);
        a82.a(k2, v2);
        a82.a(k3, v3);
        a82.a(k4, v4);
        a82.a(k5, v5);
        a82.a(k6, v6);
        a82.a(k7, v7);
        a82.a(k8, v8);
        a82.a(k9, v9);
        return kfd.j(9, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9});
    }

    public static <K, V> uk7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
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
        return kfd.j(10, new Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10});
    }
}
