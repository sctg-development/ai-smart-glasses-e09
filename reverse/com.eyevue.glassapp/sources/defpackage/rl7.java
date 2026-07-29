package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class rl7<K, V> extends uk7<K, V> implements NavigableMap<K, V> {
    public static final Comparator<?> F = wqb.natural();
    public static final rl7<Comparable<?>, Object> H = new rl7<>(bm7.l(wqb.natural()), qk7.of());
    private static final long serialVersionUID = 0;

    @tv1
    public transient rl7<K, V> C;
    public final transient ofd<K> f;
    public final transient qk7<V> m;

    public class a extends xk7<K, V> {

        /* JADX INFO: renamed from: rl7$a$a, reason: collision with other inner class name */
        public class C0629a extends qk7<Map.Entry<K, V>> {
            public C0629a() {
            }

            @Override // defpackage.gk7
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return rl7.this.size();
            }

            @Override // defpackage.qk7, defpackage.gk7
            @g17
            @i48
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // java.util.List
            public Map.Entry<K, V> get(int index) {
                return new AbstractMap.SimpleImmutableEntry(rl7.this.f.asList().get(index), rl7.this.m.get(index));
            }
        }

        public a() {
        }

        @Override // defpackage.ml7
        public qk7<Map.Entry<K, V>> h() {
            return new C0629a();
        }

        @Override // defpackage.xk7
        public uk7<K, V> j() {
            return rl7.this;
        }

        @Override // defpackage.xk7, defpackage.ml7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i3h<Map.Entry<K, V>> iterator() {
            return asList().iterator();
        }
    }

    public static class b<K, V> extends uk7.d<K, V> {
        public transient Object[] f;
        public transient Object[] g;
        public final Comparator<? super K> h;

        public b(Comparator<? super K> comparator) {
            this(comparator, 4);
        }

        private void ensureCapacity(int minCapacity) {
            Object[] objArr = this.f;
            if (minCapacity > objArr.length) {
                int iA = gk7.b.a(objArr.length, minCapacity);
                this.f = Arrays.copyOf(this.f, iA);
                this.g = Arrays.copyOf(this.g, iA);
            }
        }

        @vn1
        public b<K, V> c(b<K, V> other) {
            ensureCapacity(this.c + other.c);
            System.arraycopy(other.f, 0, this.f, this.c, other.c);
            System.arraycopy(other.g, 0, this.g, this.c, other.c);
            this.c += other.c;
            return this;
        }

        private b(Comparator<? super K> comparator, int initialCapacity) {
            this.h = (Comparator) bqc.checkNotNull(comparator);
            this.f = new Object[initialCapacity];
            this.g = new Object[initialCapacity];
        }

        @Override // uk7.d
        public rl7<K, V> build() {
            return buildOrThrow();
        }

        @Override // uk7.d
        @ka4
        @Deprecated
        public final rl7<K, V> buildKeepingLast() {
            throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
        }

        @Override // uk7.d
        public rl7<K, V> buildOrThrow() {
            int i = this.c;
            if (i == 0) {
                return rl7.n(this.h);
            }
            if (i == 1) {
                Comparator<? super K> comparator = this.h;
                Object obj = this.f[0];
                Objects.requireNonNull(obj);
                Object obj2 = this.g[0];
                Objects.requireNonNull(obj2);
                return rl7.of(comparator, obj, obj2);
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f, i);
            Arrays.sort(objArrCopyOf, this.h);
            Object[] objArr = new Object[this.c];
            for (int i2 = 0; i2 < this.c; i2++) {
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    if (this.h.compare(objArrCopyOf[i3], objArrCopyOf[i2]) == 0) {
                        throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + objArrCopyOf[i3] + " and " + objArrCopyOf[i2]);
                    }
                }
                Object obj3 = this.f[i2];
                Objects.requireNonNull(obj3);
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, this.h);
                Object obj4 = this.g[i2];
                Objects.requireNonNull(obj4);
                objArr[iBinarySearch] = obj4;
            }
            return new rl7<>(new ofd(qk7.e(objArrCopyOf), this.h), qk7.e(objArr));
        }

        @Override // uk7.d
        @ka4("Always throws UnsupportedOperationException")
        @vn1
        @Deprecated
        public final b<K, V> orderEntriesByValue(Comparator<? super V> valueComparator) {
            throw new UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
        }

        @Override // uk7.d
        @vn1
        public b<K, V> put(K key, V value) {
            ensureCapacity(this.c + 1);
            a82.a(key, value);
            Object[] objArr = this.f;
            int i = this.c;
            objArr[i] = key;
            this.g[i] = value;
            this.c = i + 1;
            return this;
        }

        @Override // uk7.d
        @vn1
        public b<K, V> putAll(Map<? extends K, ? extends V> map) {
            super.putAll((Map) map);
            return this;
        }

        @Override // uk7.d
        @vn1
        public b<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.putAll((Iterable) entries);
            return this;
        }

        @Override // uk7.d
        @vn1
        public b<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            super.put((Map.Entry) entry);
            return this;
        }
    }

    @i48
    public static class c<K, V> extends uk7.e<K, V> {
        private static final long serialVersionUID = 0;
        public final Comparator<? super K> d;

        public c(rl7<K, V> sortedMap) {
            super(sortedMap);
            this.d = sortedMap.comparator();
        }

        @Override // uk7.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b<K, V> b(int size) {
            return new b<>(this.d);
        }
    }

    public rl7(ofd<K> keySet, qk7<V> valueList) {
        this(keySet, valueList, null);
    }

    @ka4("Use naturalOrder")
    @Deprecated
    public static <K, V> b<K, V> builder() {
        throw new UnsupportedOperationException();
    }

    @ka4("Use naturalOrder (which does not accept an expected size)")
    @Deprecated
    public static <K, V> b<K, V> builderWithExpectedSize(int expectedSize) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> rl7<K, V> copyOf(Map<? extends K, ? extends V> map) {
        return copyOfInternal(map, (wqb) F);
    }

    private static <K, V> rl7<K, V> copyOfInternal(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
            } else if (comparator == F) {
                zEquals = true;
            }
        }
        if (zEquals && (map instanceof rl7)) {
            rl7<K, V> rl7Var = (rl7) map;
            if (!rl7Var.h()) {
                return rl7Var;
            }
        }
        return fromEntries(comparator, zEquals, map.entrySet());
    }

    public static <K, V> rl7<K, V> copyOfSorted(SortedMap<K, ? extends V> map) {
        Comparator comparator = map.comparator();
        if (comparator == null) {
            comparator = F;
        }
        if (map instanceof rl7) {
            rl7<K, V> rl7Var = (rl7) map;
            if (!rl7Var.h()) {
                return rl7Var;
            }
        }
        return fromEntries(comparator, true, map.entrySet());
    }

    private static <K extends Comparable<? super K>, V> rl7<K, V> fromEntries(Map.Entry<K, V>... entries) {
        return fromEntries(wqb.natural(), false, entries, entries.length);
    }

    private rl7<K, V> getSubMap(int fromIndex, int toIndex) {
        if (fromIndex == 0 && toIndex == size()) {
            return this;
        }
        return fromIndex == toIndex ? n(comparator()) : new rl7<>(this.f.r(fromIndex, toIndex), this.m.subList(fromIndex, toIndex));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$fromEntries$0(Comparator comparator, Map.Entry entry, Map.Entry entry2) {
        Objects.requireNonNull(entry);
        Objects.requireNonNull(entry2);
        return comparator.compare(entry.getKey(), entry2.getKey());
    }

    public static <K, V> rl7<K, V> n(Comparator<? super K> comparator) {
        return wqb.natural().equals(comparator) ? of() : new rl7<>(bm7.l(comparator), qk7.of());
    }

    public static <K extends Comparable<?>, V> b<K, V> naturalOrder() {
        return new b<>(wqb.natural());
    }

    public static <K, V> rl7<K, V> of() {
        return (rl7<K, V>) H;
    }

    @ka4("ImmutableSortedMap.ofEntries not currently available; use ImmutableSortedMap.copyOf")
    @Deprecated
    @SafeVarargs
    public static <K, V> rl7<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entries) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> b<K, V> orderedBy(Comparator<K> comparator) {
        return new b<>(comparator);
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K extends Comparable<?>, V> b<K, V> reverseOrder() {
        return new b<>(wqb.natural().reverse());
    }

    @ka4("Use toImmutableSortedMap")
    @Deprecated
    @ye7
    public static <T, K, V> Collector<T, ?, uk7<K, V>> toImmutableMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        throw new UnsupportedOperationException();
    }

    @ye7
    public static <T, K, V> Collector<T, ?, rl7<K, V>> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.T(comparator, keyFunction, valueFunction);
    }

    @Override // defpackage.uk7
    public ml7<Map.Entry<K, V>> c() {
        return isEmpty() ? ml7.of() : new a();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> ceilingEntry(K key) {
        return tailMap((Object) key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K ceilingKey(K k) {
        return (K) lg9.s(ceilingEntry(k));
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    @Override // defpackage.uk7
    public ml7<K> d() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.uk7
    public gk7<V> e() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().asList().get(0);
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> floorEntry(K key) {
        return headMap((Object) key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K floorKey(K k) {
        return (K) lg9.s(floorEntry(k));
    }

    @Override // defpackage.uk7, java.util.Map
    @tv1
    public V get(@tv1 Object key) {
        int iIndexOf = this.f.indexOf(key);
        if (iIndexOf == -1) {
            return null;
        }
        return this.m.get(iIndexOf);
    }

    @Override // defpackage.uk7
    public boolean h() {
        return this.f.isPartialView() || this.m.isPartialView();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> higherEntry(K key) {
        return tailMap((Object) key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K higherKey(K k) {
        return (K) lg9.s(higherEntry(k));
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().asList().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    @tv1
    public Map.Entry<K, V> lowerEntry(K key) {
        return headMap((Object) key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tv1
    public K lowerKey(K k) {
        return (K) lg9.s(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.m.size();
    }

    @Override // defpackage.uk7
    @i48
    public Object writeReplace() {
        return new c(this);
    }

    public rl7(ofd<K> keySet, qk7<V> valueList, @tv1 rl7<K, V> descendingMap) {
        this.f = keySet;
        this.m = valueList;
        this.C = descendingMap;
    }

    private static <K, V> rl7<K, V> fromEntries(Comparator<? super K> comparator, boolean sameComparator, Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        Map.Entry[] entryArr = (Map.Entry[]) e48.c(entries, uk7.e);
        return fromEntries(comparator, sameComparator, entryArr, entryArr.length);
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1) {
        return of(wqb.natural(), k1, v1);
    }

    @ka4("Use toImmutableSortedMap")
    @Deprecated
    @ye7
    public static <T, K, V> Collector<T, ?, uk7<K, V>> toImmutableMap(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        throw new UnsupportedOperationException();
    }

    @ye7
    public static <T, K, V> Collector<T, ?, rl7<K, V>> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return y72.U(comparator, keyFunction, valueFunction, mergeFunction);
    }

    @Override // java.util.NavigableMap
    public bm7<K> descendingKeySet() {
        return this.f.descendingSet();
    }

    @Override // java.util.NavigableMap
    public rl7<K, V> descendingMap() {
        rl7<K, V> rl7Var = this.C;
        if (rl7Var == null) {
            return isEmpty() ? n(wqb.from(comparator()).reverse()) : new rl7<>((ofd) this.f.descendingSet(), this.m.reverse(), this);
        }
        return rl7Var;
    }

    @Override // defpackage.uk7, java.util.Map, java.util.SortedMap
    public ml7<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public bm7<K> navigableKeySet() {
        return this.f;
    }

    @Override // defpackage.uk7, java.util.Map, defpackage.gz0
    public gk7<V> values() {
        return this.m;
    }

    public static <K, V> rl7<K, V> copyOf(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        return copyOfInternal(map, (Comparator) bqc.checkNotNull(comparator));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> rl7<K, V> of(Comparator<? super K> comparator, K k1, V v1) {
        return new rl7<>(new ofd(qk7.of(k1), (Comparator) bqc.checkNotNull(comparator)), qk7.of(v1));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public rl7<K, V> headMap(K toKey) {
        return headMap((Object) toKey, false);
    }

    @Override // defpackage.uk7, java.util.Map, java.util.SortedMap
    public bm7<K> keySet() {
        return this.f;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public rl7<K, V> subMap(K fromKey, K toKey) {
        return subMap((Object) fromKey, true, (Object) toKey, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public rl7<K, V> tailMap(K fromKey) {
        return tailMap((Object) fromKey, true);
    }

    public static <K, V> rl7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return copyOf(entries, (wqb) F);
    }

    private static <K, V> rl7<K, V> fromEntries(final Comparator<? super K> comparator, boolean sameComparator, Map.Entry<K, V>[] entryArray, int size) {
        if (size == 0) {
            return n(comparator);
        }
        if (size != 1) {
            Object[] objArr = new Object[size];
            Object[] objArr2 = new Object[size];
            if (sameComparator) {
                for (int i = 0; i < size; i++) {
                    Map.Entry<K, V> entry = entryArray[i];
                    Objects.requireNonNull(entry);
                    Map.Entry<K, V> entry2 = entry;
                    K key = entry2.getKey();
                    V value = entry2.getValue();
                    a82.a(key, value);
                    objArr[i] = key;
                    objArr2[i] = value;
                }
            } else {
                Arrays.sort(entryArray, 0, size, new Comparator() { // from class: ql7
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return rl7.lambda$fromEntries$0(comparator, (Map.Entry) obj, (Map.Entry) obj2);
                    }
                });
                Map.Entry<K, V> entry3 = entryArray[0];
                Objects.requireNonNull(entry3);
                Map.Entry<K, V> entry4 = entry3;
                Object key2 = entry4.getKey();
                objArr[0] = key2;
                V value2 = entry4.getValue();
                objArr2[0] = value2;
                a82.a(objArr[0], value2);
                int i2 = 1;
                while (i2 < size) {
                    Map.Entry<K, V> entry5 = entryArray[i2 - 1];
                    Objects.requireNonNull(entry5);
                    Map.Entry<K, V> entry6 = entry5;
                    Map.Entry<K, V> entry7 = entryArray[i2];
                    Objects.requireNonNull(entry7);
                    Map.Entry<K, V> entry8 = entry7;
                    Object key3 = entry8.getKey();
                    V value3 = entry8.getValue();
                    a82.a(key3, value3);
                    objArr[i2] = key3;
                    objArr2[i2] = value3;
                    uk7.a(comparator.compare(key2, key3) != 0, "key", entry6, entry8);
                    i2++;
                    key2 = key3;
                }
            }
            return new rl7<>(new ofd(qk7.e(objArr), comparator), qk7.e(objArr2));
        }
        Map.Entry<K, V> entry9 = entryArray[0];
        Objects.requireNonNull(entry9);
        Map.Entry<K, V> entry10 = entry9;
        return of(comparator, entry10.getKey(), entry10.getValue());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    public rl7<K, V> headMap(K k, boolean z) {
        return getSubMap(0, this.f.s((K) bqc.checkNotNull(k), z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public rl7<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
        bqc.checkNotNull(fromKey);
        bqc.checkNotNull(toKey);
        bqc.checkArgument(comparator().compare(fromKey, toKey) <= 0, "expected fromKey <= toKey but %s > %s", fromKey, toKey);
        return headMap((Object) toKey, toInclusive).tailMap((Object) fromKey, fromInclusive);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.NavigableMap
    public rl7<K, V> tailMap(K k, boolean z) {
        return getSubMap(this.f.t((K) bqc.checkNotNull(k), z), size());
    }

    public static <K, V> rl7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries, Comparator<? super K> comparator) {
        return fromEntries((Comparator) bqc.checkNotNull(comparator), false, entries);
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, Comparable k5, Object v5) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4), uk7.f(k5, v5));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, Comparable k5, Object v5, Comparable k6, Object v6) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4), uk7.f(k5, v5), uk7.f(k6, v6));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, Comparable k5, Object v5, Comparable k6, Object v6, Comparable k7, Object v7) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4), uk7.f(k5, v5), uk7.f(k6, v6), uk7.f(k7, v7));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, Comparable k5, Object v5, Comparable k6, Object v6, Comparable k7, Object v7, Comparable k8, Object v8) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4), uk7.f(k5, v5), uk7.f(k6, v6), uk7.f(k7, v7), uk7.f(k8, v8));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, Comparable k5, Object v5, Comparable k6, Object v6, Comparable k7, Object v7, Comparable k8, Object v8, Comparable k9, Object v9) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4), uk7.f(k5, v5), uk7.f(k6, v6), uk7.f(k7, v7), uk7.f(k8, v8), uk7.f(k9, v9));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lrl7<TK;TV;>; */
    public static rl7 of(Comparable k1, Object v1, Comparable k2, Object v2, Comparable k3, Object v3, Comparable k4, Object v4, Comparable k5, Object v5, Comparable k6, Object v6, Comparable k7, Object v7, Comparable k8, Object v8, Comparable k9, Object v9, Comparable k10, Object v10) {
        return fromEntries(uk7.f(k1, v1), uk7.f(k2, v2), uk7.f(k3, v3), uk7.f(k4, v4), uk7.f(k5, v5), uk7.f(k6, v6), uk7.f(k7, v7), uk7.f(k8, v8), uk7.f(k9, v9), uk7.f(k10, v10));
    }

    @ka4("Pass a key of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass keys of type Comparable")
    @Deprecated
    public static <K, V> rl7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        throw new UnsupportedOperationException();
    }
}
