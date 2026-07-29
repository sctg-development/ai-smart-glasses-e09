package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class al7<K, V> extends kp0<K, V> implements Serializable {

    @i48
    private static final long serialVersionUID = 0;
    public final transient uk7<K, ? extends gk7<V>> f;
    public final transient int m;

    public class a extends i3h<Map.Entry<K, V>> {
        public final Iterator<? extends Map.Entry<K, ? extends gk7<V>>> a;

        @tv1
        public K b = null;
        public Iterator<V> c = f48.d();

        public a() {
            this.a = al7.this.f.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c.hasNext() || this.a.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<K, ? extends gk7<V>> next = this.a.next();
                this.b = next.getKey();
                this.c = next.getValue().iterator();
            }
            K k = this.b;
            Objects.requireNonNull(k);
            return lg9.immutableEntry(k, this.c.next());
        }
    }

    public class b extends i3h<V> {
        public Iterator<? extends gk7<V>> a;
        public Iterator<V> b = f48.d();

        public b() {
            this.a = al7.this.f.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b.hasNext() || this.a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.b.hasNext()) {
                this.b = this.a.next().iterator();
            }
            return this.b.next();
        }
    }

    public static class d<K, V> extends gk7<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;

        @zoh
        public final al7<K, V> c;

        public d(al7<K, V> multimap) {
            this.c = multimap;
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.c.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return this.c.l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.c.size();
        }

        @Override // defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i3h<Map.Entry<K, V>> iterator() {
            return this.c.f();
        }
    }

    @g17
    @i48
    public static class e {
        public static final die.b<? super al7<?, ?>> a = die.a(al7.class, "map");
        public static final die.b<? super al7<?, ?>> b = die.a(al7.class, MediaInformation.KEY_SIZE);
    }

    public class f extends cl7<K> {
        public f() {
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // defpackage.cl7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            return al7.this.containsKey(object);
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            gk7<V> gk7Var = al7.this.f.get(element);
            if (gk7Var == null) {
                return 0;
            }
            return gk7Var.size();
        }

        @Override // defpackage.cl7
        public nna.a<K> g(int index) {
            Map.Entry<K, ? extends gk7<V>> entry = al7.this.f.entrySet().asList().get(index);
            return ona.immutableEntry(entry.getKey(), entry.getValue().size());
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public int size() {
            return al7.this.size();
        }

        @Override // defpackage.cl7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return new g(al7.this);
        }

        @Override // defpackage.cl7, defpackage.nna
        public ml7<K> elementSet() {
            return al7.this.keySet();
        }
    }

    @g17
    @i48
    public static final class g implements Serializable {
        public final al7<?, ?> a;

        public g(al7<?, ?> multimap) {
            this.a = multimap;
        }

        public Object readResolve() {
            return this.a.keys();
        }
    }

    public static final class h<K, V> extends gk7<V> {

        @i48
        private static final long serialVersionUID = 0;

        @zoh
        public final transient al7<K, V> c;

        public h(al7<K, V> multimap) {
            this.c = multimap;
        }

        @Override // defpackage.gk7
        @g17
        public int a(Object[] dst, int offset) {
            i3h<? extends gk7<V>> it = this.c.f.values().iterator();
            while (it.hasNext()) {
                offset = it.next().a(dst, offset);
            }
            return offset;
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            return this.c.containsValue(object);
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.c.size();
        }

        @Override // defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i3h<V> iterator() {
            return this.c.g();
        }
    }

    public al7(uk7<K, ? extends gk7<V>> map, int size) {
        this.f = map;
        this.m = size;
    }

    public static <K, V> c<K, V> builder() {
        return new c<>();
    }

    public static <K, V> c<K, V> builderWithExpectedKeys(int expectedKeys) {
        a82.b(expectedKeys, "expectedKeys");
        return new c<>(expectedKeys);
    }

    public static <K, V> al7<K, V> copyOf(ena<? extends K, ? extends V> multimap) {
        if (multimap instanceof al7) {
            al7<K, V> al7Var = (al7) multimap;
            if (!al7Var.l()) {
                return al7Var;
            }
        }
        return sk7.copyOf((ena) multimap);
    }

    public static <K, V> al7<K, V> of() {
        return sk7.of();
    }

    @Override // defpackage.f3
    public Map<K, Collection<V>> a() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.f3
    public Set<K> c() {
        throw new AssertionError("unreachable");
    }

    @Override // defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsEntry(@tv1 Object key, @tv1 Object value) {
        return super.containsEntry(key, value);
    }

    @Override // defpackage.ena
    public boolean containsKey(@tv1 Object key) {
        return this.f.containsKey(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public boolean containsValue(@tv1 Object value) {
        return value != null && super.containsValue(value);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    @Override // defpackage.ena
    public abstract gk7<V> get(K key);

    @Override // defpackage.f3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public gk7<Map.Entry<K, V>> b() {
        return new d(this);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.f3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public cl7<K> d() {
        return new f();
    }

    public abstract al7<V, K> inverse();

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // defpackage.f3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public gk7<V> e() {
        return new h(this);
    }

    @Override // defpackage.f3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public i3h<Map.Entry<K, V>> f() {
        return new a();
    }

    public boolean l() {
        return this.f.h();
    }

    @Override // defpackage.f3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public i3h<V> g() {
        return new b();
    }

    @Override // defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean put(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean putAll(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean remove(@tv1 Object key, @tv1 Object value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ena
    public int size() {
        return this.m;
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @ma4
    public static class c<K, V> {

        @tv1
        public Map<K, gk7.b<V>> a;

        @tv1
        public Comparator<? super K> b;

        @tv1
        public Comparator<? super V> c;
        public int d = 4;

        public c() {
        }

        @vn1
        public c<K, V> a(c<K, V> other) {
            Map<K, gk7.b<V>> map = other.a;
            if (map != null) {
                for (Map.Entry<K, gk7.b<V>> entry : map.entrySet()) {
                    putAll(entry.getKey(), entry.getValue().build());
                }
            }
            return this;
        }

        public Map<K, gk7.b<V>> b() {
            Map<K, gk7.b<V>> map = this.a;
            if (map != null) {
                return map;
            }
            Map<K, gk7.b<V>> mapI = qfc.i();
            this.a = mapI;
            return mapI;
        }

        public al7<K, V> build() {
            Map<K, gk7.b<V>> map = this.a;
            if (map == null) {
                return sk7.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.b;
            if (comparator != null) {
                collectionEntrySet = wqb.from(comparator).a().immutableSortedCopy(collectionEntrySet);
            }
            return sk7.n(collectionEntrySet, this.c);
        }

        public int c(int defaultExpectedValues, Iterable<?> values) {
            return values instanceof Collection ? Math.max(defaultExpectedValues, ((Collection) values).size()) : defaultExpectedValues;
        }

        public gk7.b<V> d(int expectedSize) {
            return qk7.builderWithExpectedSize(expectedSize);
        }

        @vn1
        public c<K, V> expectedValuesPerKey(int expectedValuesPerKey) {
            a82.b(expectedValuesPerKey, "expectedValuesPerKey");
            this.d = Math.max(expectedValuesPerKey, 1);
            return this;
        }

        @vn1
        public c<K, V> orderKeysBy(Comparator<? super K> keyComparator) {
            this.b = (Comparator) bqc.checkNotNull(keyComparator);
            return this;
        }

        @vn1
        public c<K, V> orderValuesBy(Comparator<? super V> valueComparator) {
            this.c = (Comparator) bqc.checkNotNull(valueComparator);
            return this;
        }

        @vn1
        public c<K, V> put(K key, V value) {
            a82.a(key, value);
            gk7.b<V> bVarD = b().get(key);
            if (bVarD == null) {
                bVarD = d(this.d);
                b().put(key, bVarD);
            }
            bVarD.add(value);
            return this;
        }

        @vn1
        public c<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = entries.iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        public c(int expectedKeys) {
            if (expectedKeys > 0) {
                this.a = qfc.j(expectedKeys);
            }
        }

        @vn1
        public c<K, V> putAll(K key, Iterable<? extends V> values) {
            if (key != null) {
                Iterator<? extends V> it = values.iterator();
                if (!it.hasNext()) {
                    return this;
                }
                gk7.b<V> bVarD = b().get(key);
                if (bVarD == null) {
                    bVarD = d(c(this.d, values));
                    b().put(key, bVarD);
                }
                while (it.hasNext()) {
                    V next = it.next();
                    a82.a(key, next);
                    bVarD.add(next);
                }
                return this;
            }
            throw new NullPointerException("null key in entry: null=" + e48.toString(values));
        }

        @vn1
        public c<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            return put(entry.getKey(), entry.getValue());
        }

        @vn1
        public c<K, V> putAll(K key, V... values) {
            return putAll(key, Arrays.asList(values));
        }

        @vn1
        public c<K, V> putAll(ena<? extends K, ? extends V> multimap) {
            for (Map.Entry<? extends K, Collection<? extends V>> entry : multimap.asMap().entrySet()) {
                putAll(entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    public static <K, V> al7<K, V> of(K k1, V v1) {
        return sk7.of((Object) k1, (Object) v1);
    }

    @Override // defpackage.f3, defpackage.ena
    public uk7<K, Collection<V>> asMap() {
        return this.f;
    }

    @Override // defpackage.f3, defpackage.ena
    public gk7<Map.Entry<K, V>> entries() {
        return (gk7) super.entries();
    }

    @Override // defpackage.f3, defpackage.ena
    public ml7<K> keySet() {
        return this.f.keySet();
    }

    @Override // defpackage.f3, defpackage.ena
    public cl7<K> keys() {
        return (cl7) super.keys();
    }

    @Override // defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean putAll(ena<? extends K, ? extends V> multimap) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public gk7<V> removeAll(@tv1 Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.f3, defpackage.ena
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public gk7<V> replaceValues(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.f3, defpackage.ena
    public gk7<V> values() {
        return (gk7) super.values();
    }

    public static <K, V> al7<K, V> of(K k1, V v1, K k2, V v2) {
        return sk7.of((Object) k1, (Object) v1, (Object) k2, (Object) v2);
    }

    public static <K, V> al7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        return sk7.of((Object) k1, (Object) v1, (Object) k2, (Object) v2, (Object) k3, (Object) v3);
    }

    public static <K, V> al7<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return sk7.copyOf((Iterable) entries);
    }

    public static <K, V> al7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        return sk7.of((Object) k1, (Object) v1, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4);
    }

    public static <K, V> al7<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return sk7.of((Object) k1, (Object) v1, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4, (Object) k5, (Object) v5);
    }
}
