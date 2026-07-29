package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class a57<K, V> extends AbstractMap<K, V> implements gz0<K, V>, Serializable {
    public static final int Z = -1;
    public static final int g1 = -2;
    public transient int[] C;
    public transient int F;
    public transient int H;
    public transient int[] L;
    public transient int[] M;

    @jm8
    public transient Set<K> N;

    @jm8
    public transient Set<V> Q;

    @jm8
    public transient Set<Map.Entry<K, V>> X;

    @tv1
    @zpd
    @jm8
    public transient gz0<V, K> Y;
    public transient K[] a;
    public transient V[] b;
    public transient int c;
    public transient int d;
    public transient int[] e;
    public transient int[] f;
    public transient int[] m;

    public final class a extends y2<K, V> {

        @kzb
        public final K a;
        public int b;

        public a(int i) {
            this.a = (K) w1b.a(a57.this.a[i]);
            this.b = i;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K getKey() {
            return this.a;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V getValue() {
            updateIndex();
            int i = this.b;
            return i == -1 ? (V) w1b.b() : (V) w1b.a(a57.this.b[i]);
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V setValue(@kzb V v) {
            updateIndex();
            int i = this.b;
            if (i == -1) {
                a57.this.put(this.a, v);
                return (V) w1b.b();
            }
            V v2 = (V) w1b.a(a57.this.b[i]);
            if (v3b.equal(v2, v)) {
                return v;
            }
            a57.this.replaceValueInEntry(this.b, v, false);
            return v2;
        }

        public void updateIndex() {
            int i = this.b;
            if (i != -1) {
                a57 a57Var = a57.this;
                if (i <= a57Var.c && v3b.equal(a57Var.a[i], this.a)) {
                    return;
                }
            }
            this.b = a57.this.g(this.a);
        }
    }

    public static final class b<K, V> extends y2<V, K> {
        public final a57<K, V> a;

        @kzb
        public final V b;
        public int c;

        public b(a57<K, V> a57Var, int i) {
            this.a = a57Var;
            this.b = (V) w1b.a(a57Var.b[i]);
            this.c = i;
        }

        private void updateIndex() {
            int i = this.c;
            if (i != -1) {
                a57<K, V> a57Var = this.a;
                if (i <= a57Var.c && v3b.equal(this.b, a57Var.b[i])) {
                    return;
                }
            }
            this.c = this.a.i(this.b);
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V getKey() {
            return this.b;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K getValue() {
            updateIndex();
            int i = this.c;
            return i == -1 ? (K) w1b.b() : (K) w1b.a(this.a.a[i]);
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K setValue(@kzb K k) {
            updateIndex();
            int i = this.c;
            if (i == -1) {
                this.a.n(this.b, k, false);
                return (K) w1b.b();
            }
            K k2 = (K) w1b.a(this.a.a[i]);
            if (v3b.equal(k2, k)) {
                return k;
            }
            this.a.replaceKeyInEntry(this.c, k, false);
            return k2;
        }
    }

    public final class c extends h<K, V, Map.Entry<K, V>> {
        public c() {
            super(a57.this);
        }

        @Override // a57.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(int entry) {
            return new a(entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iG = a57.this.g(key);
            return iG != -1 && v3b.equal(value, a57.this.b[iG]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @vn1
        public boolean remove(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = q57.d(key);
            int iH = a57.this.h(key, iD);
            if (iH == -1 || !v3b.equal(value, a57.this.b[iH])) {
                return false;
            }
            a57.this.p(iH, iD);
            return true;
        }
    }

    public static class d<K, V> extends AbstractMap<V, K> implements gz0<V, K>, Serializable {
        public final a57<K, V> a;
        public transient Set<Map.Entry<V, K>> b;

        public d(a57<K, V> forward) {
            this.a = forward;
        }

        @g17("serialization")
        private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.a.Y = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.a.containsValue(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(@tv1 Object value) {
            return this.a.containsKey(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.b;
            if (set != null) {
                return set;
            }
            e eVar = new e(this.a);
            this.b = eVar;
            return eVar;
        }

        @Override // defpackage.gz0
        @vn1
        @tv1
        public K forcePut(@kzb V value, @kzb K key) {
            return this.a.n(value, key, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public K get(@tv1 Object key) {
            return this.a.k(key);
        }

        @Override // defpackage.gz0
        public gz0<K, V> inverse() {
            return this.a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.a.values();
        }

        @Override // java.util.AbstractMap, java.util.Map, defpackage.gz0
        @vn1
        @tv1
        public K put(@kzb V value, @kzb K key) {
            return this.a.n(value, key, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @vn1
        @tv1
        public K remove(@tv1 Object value) {
            return this.a.r(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.c;
        }

        @Override // java.util.AbstractMap, java.util.Map, defpackage.gz0
        public Set<K> values() {
            return this.a.keySet();
        }
    }

    public static class e<K, V> extends h<K, V, Map.Entry<V, K>> {
        public e(a57<K, V> biMap) {
            super(biMap);
        }

        @Override // a57.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> a(int entry) {
            return new b(this.a, entry);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i = this.a.i(key);
            return i != -1 && v3b.equal(this.a.a[i], value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = q57.d(key);
            int iJ = this.a.j(key, iD);
            if (iJ == -1 || !v3b.equal(this.a.a[iJ], value)) {
                return false;
            }
            this.a.q(iJ, iD);
            return true;
        }
    }

    public final class f extends h<K, V, K> {
        public f() {
            super(a57.this);
        }

        @Override // a57.h
        @kzb
        public K a(int i) {
            return (K) w1b.a(a57.this.a[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            return a57.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            int iD = q57.d(o);
            int iH = a57.this.h(o, iD);
            if (iH == -1) {
                return false;
            }
            a57.this.p(iH, iD);
            return true;
        }
    }

    public final class g extends h<K, V, V> {
        public g() {
            super(a57.this);
        }

        @Override // a57.h
        @kzb
        public V a(int i) {
            return (V) w1b.a(a57.this.b[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            return a57.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            int iD = q57.d(o);
            int iJ = a57.this.j(o, iD);
            if (iJ == -1) {
                return false;
            }
            a57.this.q(iJ, iD);
            return true;
        }
    }

    public static abstract class h<K, V, T> extends AbstractSet<T> {
        public final a57<K, V> a;

        public class a implements Iterator<T> {
            public int a;
            public int b = -1;
            public int c;
            public int d;

            public a() {
                this.a = h.this.a.F;
                a57<K, V> a57Var = h.this.a;
                this.c = a57Var.d;
                this.d = a57Var.c;
            }

            private void checkForComodification() {
                if (h.this.a.d != this.c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                checkForComodification();
                return this.a != -2 && this.d > 0;
            }

            @Override // java.util.Iterator
            @kzb
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T t = (T) h.this.a(this.a);
                this.b = this.a;
                this.a = h.this.a.M[this.a];
                this.d--;
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                checkForComodification();
                a82.e(this.b != -1);
                h.this.a.o(this.b);
                int i = this.a;
                a57<K, V> a57Var = h.this.a;
                if (i == a57Var.c) {
                    this.a = this.b;
                }
                this.b = -1;
                this.c = a57Var.d;
            }
        }

        public h(a57<K, V> biMap) {
            this.a = biMap;
        }

        @kzb
        public abstract T a(int entry);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.c;
        }
    }

    private a57(int expectedSize) {
        l(expectedSize);
    }

    private int bucket(int hash) {
        return hash & (this.e.length - 1);
    }

    public static <K, V> a57<K, V> create() {
        return create(16);
    }

    private static int[] createFilledWithAbsent(int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void deleteFromTableKToV(int entry, int keyHash) {
        bqc.checkArgument(entry != -1);
        int iBucket = bucket(keyHash);
        int[] iArr = this.e;
        int i = iArr[iBucket];
        if (i == entry) {
            int[] iArr2 = this.m;
            iArr[iBucket] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int i2 = this.m[i];
        while (true) {
            int i3 = i;
            i = i2;
            if (i == -1) {
                throw new AssertionError("Expected to find entry with key " + this.a[entry]);
            }
            if (i == entry) {
                int[] iArr3 = this.m;
                iArr3[i3] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            i2 = this.m[i];
        }
    }

    private void deleteFromTableVToK(int entry, int valueHash) {
        bqc.checkArgument(entry != -1);
        int iBucket = bucket(valueHash);
        int[] iArr = this.f;
        int i = iArr[iBucket];
        if (i == entry) {
            int[] iArr2 = this.C;
            iArr[iBucket] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int i2 = this.C[i];
        while (true) {
            int i3 = i;
            i = i2;
            if (i == -1) {
                throw new AssertionError("Expected to find entry with value " + this.b[entry]);
            }
            if (i == entry) {
                int[] iArr3 = this.C;
                iArr3[i3] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            i2 = this.C[i];
        }
    }

    private void ensureCapacity(int i) {
        int[] iArr = this.m;
        if (iArr.length < i) {
            int iA = gk7.b.a(iArr.length, i);
            this.a = (K[]) Arrays.copyOf(this.a, iA);
            this.b = (V[]) Arrays.copyOf(this.b, iA);
            this.m = expandAndFillWithAbsent(this.m, iA);
            this.C = expandAndFillWithAbsent(this.C, iA);
            this.L = expandAndFillWithAbsent(this.L, iA);
            this.M = expandAndFillWithAbsent(this.M, iA);
        }
        if (this.e.length < i) {
            int iA2 = q57.a(i, 1.0d);
            this.e = createFilledWithAbsent(iA2);
            this.f = createFilledWithAbsent(iA2);
            for (int i2 = 0; i2 < this.c; i2++) {
                int iBucket = bucket(q57.d(this.a[i2]));
                int[] iArr2 = this.m;
                int[] iArr3 = this.e;
                iArr2[i2] = iArr3[iBucket];
                iArr3[iBucket] = i2;
                int iBucket2 = bucket(q57.d(this.b[i2]));
                int[] iArr4 = this.C;
                int[] iArr5 = this.f;
                iArr4[i2] = iArr5[iBucket2];
                iArr5[iBucket2] = i2;
            }
        }
    }

    private static int[] expandAndFillWithAbsent(int[] array, int newSize) {
        int length = array.length;
        int[] iArrCopyOf = Arrays.copyOf(array, newSize);
        Arrays.fill(iArrCopyOf, length, newSize, -1);
        return iArrCopyOf;
    }

    private void insertIntoTableKToV(int entry, int keyHash) {
        bqc.checkArgument(entry != -1);
        int iBucket = bucket(keyHash);
        int[] iArr = this.m;
        int[] iArr2 = this.e;
        iArr[entry] = iArr2[iBucket];
        iArr2[iBucket] = entry;
    }

    private void insertIntoTableVToK(int entry, int valueHash) {
        bqc.checkArgument(entry != -1);
        int iBucket = bucket(valueHash);
        int[] iArr = this.C;
        int[] iArr2 = this.f;
        iArr[entry] = iArr2[iBucket];
        iArr2[iBucket] = entry;
    }

    private void moveEntryToIndex(int src, int dest) {
        int i;
        int i2;
        if (src == dest) {
            return;
        }
        int i3 = this.L[src];
        int i4 = this.M[src];
        setSucceeds(i3, dest);
        setSucceeds(dest, i4);
        K[] kArr = this.a;
        K k = kArr[src];
        V[] vArr = this.b;
        V v = vArr[src];
        kArr[dest] = k;
        vArr[dest] = v;
        int iBucket = bucket(q57.d(k));
        int[] iArr = this.e;
        int i5 = iArr[iBucket];
        if (i5 == src) {
            iArr[iBucket] = dest;
        } else {
            int i6 = this.m[i5];
            while (true) {
                i = i5;
                i5 = i6;
                if (i5 == src) {
                    break;
                } else {
                    i6 = this.m[i5];
                }
            }
            this.m[i] = dest;
        }
        int[] iArr2 = this.m;
        iArr2[dest] = iArr2[src];
        iArr2[src] = -1;
        int iBucket2 = bucket(q57.d(v));
        int[] iArr3 = this.f;
        int i7 = iArr3[iBucket2];
        if (i7 == src) {
            iArr3[iBucket2] = dest;
        } else {
            int i8 = this.C[i7];
            while (true) {
                i2 = i7;
                i7 = i8;
                if (i7 == src) {
                    break;
                } else {
                    i8 = this.C[i7];
                }
            }
            this.C[i2] = dest;
        }
        int[] iArr4 = this.C;
        iArr4[dest] = iArr4[src];
        iArr4[src] = -1;
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int iH = die.h(stream);
        l(16);
        die.c(this, stream, iH);
    }

    private void removeEntry(int entry, int keyHash, int valueHash) {
        bqc.checkArgument(entry != -1);
        deleteFromTableKToV(entry, keyHash);
        deleteFromTableVToK(entry, valueHash);
        setSucceeds(this.L[entry], this.M[entry]);
        moveEntryToIndex(this.c - 1, entry);
        K[] kArr = this.a;
        int i = this.c;
        kArr[i - 1] = null;
        this.b[i - 1] = null;
        this.c = i - 1;
        this.d++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int entry, @kzb K newKey, boolean force) {
        int i;
        bqc.checkArgument(entry != -1);
        int iD = q57.d(newKey);
        int iH = h(newKey, iD);
        int i2 = this.H;
        if (iH == -1) {
            i = -2;
        } else {
            if (!force) {
                throw new IllegalArgumentException("Key already present in map: " + newKey);
            }
            i2 = this.L[iH];
            i = this.M[iH];
            p(iH, iD);
            if (entry == this.c) {
                entry = iH;
            }
        }
        if (i2 == entry) {
            i2 = this.L[entry];
        } else if (i2 == this.c) {
            i2 = iH;
        }
        if (i == entry) {
            iH = this.M[entry];
        } else if (i != this.c) {
            iH = i;
        }
        setSucceeds(this.L[entry], this.M[entry]);
        deleteFromTableKToV(entry, q57.d(this.a[entry]));
        this.a[entry] = newKey;
        insertIntoTableKToV(entry, q57.d(newKey));
        setSucceeds(i2, entry);
        setSucceeds(entry, iH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int entry, @kzb V newValue, boolean force) {
        bqc.checkArgument(entry != -1);
        int iD = q57.d(newValue);
        int iJ = j(newValue, iD);
        if (iJ != -1) {
            if (!force) {
                throw new IllegalArgumentException("Value already present in map: " + newValue);
            }
            q(iJ, iD);
            if (entry == this.c) {
                entry = iJ;
            }
        }
        deleteFromTableVToK(entry, q57.d(this.b[entry]));
        this.b[entry] = newValue;
        insertIntoTableVToK(entry, iD);
    }

    private void setSucceeds(int prev, int next) {
        if (prev == -2) {
            this.F = next;
        } else {
            this.M[prev] = next;
        }
        if (next == -2) {
            this.H = prev;
        } else {
            this.L[next] = prev;
        }
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        die.i(this, stream);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, (Object) null);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1);
        Arrays.fill(this.m, 0, this.c, -1);
        Arrays.fill(this.C, 0, this.c, -1);
        Arrays.fill(this.L, 0, this.c, -1);
        Arrays.fill(this.M, 0, this.c, -1);
        this.c = 0;
        this.F = -2;
        this.H = -2;
        this.d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tv1 Object key) {
        return g(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tv1 Object value) {
        return i(value) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.X;
        if (set != null) {
            return set;
        }
        c cVar = new c();
        this.X = cVar;
        return cVar;
    }

    public int f(@tv1 Object o, int oHash, int[] hashTable, int[] nextInBucket, Object[] array) {
        int i = hashTable[bucket(oHash)];
        while (i != -1) {
            if (v3b.equal(array[i], o)) {
                return i;
            }
            i = nextInBucket[i];
        }
        return -1;
    }

    @Override // defpackage.gz0
    @vn1
    @tv1
    public V forcePut(@kzb K key, @kzb V value) {
        return m(key, value, true);
    }

    public int g(@tv1 Object key) {
        return h(key, q57.d(key));
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tv1
    public V get(@tv1 Object key) {
        int iG = g(key);
        if (iG == -1) {
            return null;
        }
        return this.b[iG];
    }

    public int h(@tv1 Object key, int keyHash) {
        return f(key, keyHash, this.e, this.m, this.a);
    }

    public int i(@tv1 Object value) {
        return j(value, q57.d(value));
    }

    @Override // defpackage.gz0
    public gz0<V, K> inverse() {
        gz0<V, K> gz0Var = this.Y;
        if (gz0Var != null) {
            return gz0Var;
        }
        d dVar = new d(this);
        this.Y = dVar;
        return dVar;
    }

    public int j(@tv1 Object value, int valueHash) {
        return f(value, valueHash, this.f, this.C, this.b);
    }

    @tv1
    public K k(@tv1 Object value) {
        int i = i(value);
        if (i == -1) {
            return null;
        }
        return this.a[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.N;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.N = fVar;
        return fVar;
    }

    public void l(int i) {
        a82.b(i, "expectedSize");
        int iA = q57.a(i, 1.0d);
        this.c = 0;
        this.a = (K[]) new Object[i];
        this.b = (V[]) new Object[i];
        this.e = createFilledWithAbsent(iA);
        this.f = createFilledWithAbsent(iA);
        this.m = createFilledWithAbsent(i);
        this.C = createFilledWithAbsent(i);
        this.F = -2;
        this.H = -2;
        this.L = createFilledWithAbsent(i);
        this.M = createFilledWithAbsent(i);
    }

    @tv1
    public V m(@kzb K key, @kzb V value, boolean force) {
        int iD = q57.d(key);
        int iH = h(key, iD);
        if (iH != -1) {
            V v = this.b[iH];
            if (v3b.equal(v, value)) {
                return value;
            }
            replaceValueInEntry(iH, value, force);
            return v;
        }
        int iD2 = q57.d(value);
        int iJ = j(value, iD2);
        if (!force) {
            bqc.checkArgument(iJ == -1, "Value already present: %s", value);
        } else if (iJ != -1) {
            q(iJ, iD2);
        }
        ensureCapacity(this.c + 1);
        K[] kArr = this.a;
        int i = this.c;
        kArr[i] = key;
        this.b[i] = value;
        insertIntoTableKToV(i, iD);
        insertIntoTableVToK(this.c, iD2);
        setSucceeds(this.H, this.c);
        setSucceeds(this.c, -2);
        this.c++;
        this.d++;
        return null;
    }

    @vn1
    @tv1
    public K n(@kzb V value, @kzb K key, boolean force) {
        int iD = q57.d(value);
        int iJ = j(value, iD);
        if (iJ != -1) {
            K k = this.a[iJ];
            if (v3b.equal(k, key)) {
                return key;
            }
            replaceKeyInEntry(iJ, key, force);
            return k;
        }
        int i = this.H;
        int iD2 = q57.d(key);
        int iH = h(key, iD2);
        if (!force) {
            bqc.checkArgument(iH == -1, "Key already present: %s", key);
        } else if (iH != -1) {
            i = this.L[iH];
            p(iH, iD2);
        }
        ensureCapacity(this.c + 1);
        K[] kArr = this.a;
        int i2 = this.c;
        kArr[i2] = key;
        this.b[i2] = value;
        insertIntoTableKToV(i2, iD2);
        insertIntoTableVToK(this.c, iD);
        int i3 = i == -2 ? this.F : this.M[i];
        setSucceeds(i, this.c);
        setSucceeds(this.c, i3);
        this.c++;
        this.d++;
        return null;
    }

    public void o(int entry) {
        p(entry, q57.d(this.a[entry]));
    }

    public void p(int entry, int keyHash) {
        removeEntry(entry, keyHash, q57.d(this.b[entry]));
    }

    @Override // java.util.AbstractMap, java.util.Map, defpackage.gz0
    @vn1
    @tv1
    public V put(@kzb K key, @kzb V value) {
        return m(key, value, false);
    }

    public void q(int entry, int valueHash) {
        removeEntry(entry, q57.d(this.a[entry]), valueHash);
    }

    @tv1
    public K r(@tv1 Object value) {
        int iD = q57.d(value);
        int iJ = j(value, iD);
        if (iJ == -1) {
            return null;
        }
        K k = this.a[iJ];
        q(iJ, iD);
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V remove(@tv1 Object key) {
        int iD = q57.d(key);
        int iH = h(key, iD);
        if (iH == -1) {
            return null;
        }
        V v = this.b[iH];
        p(iH, iD);
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.c;
    }

    public static <K, V> a57<K, V> create(int expectedSize) {
        return new a57<>(expectedSize);
    }

    @Override // java.util.AbstractMap, java.util.Map, defpackage.gz0
    public Set<V> values() {
        Set<V> set = this.Q;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.Q = gVar;
        return gVar;
    }

    public static <K, V> a57<K, V> create(Map<? extends K, ? extends V> map) {
        a57<K, V> a57VarCreate = create(map.size());
        a57VarCreate.putAll(map);
        return a57VarCreate;
    }
}
