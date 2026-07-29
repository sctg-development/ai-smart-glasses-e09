package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public class vc2<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object H = new Object();

    @nkh
    public static final double L = 0.001d;
    public static final int M = 9;

    @tv1
    @jm8
    public transient Set<Map.Entry<K, V>> C;

    @tv1
    @jm8
    public transient Collection<V> F;

    @tv1
    public transient Object a;

    @tv1
    @nkh
    public transient int[] b;

    @tv1
    @nkh
    public transient Object[] c;

    @tv1
    @nkh
    public transient Object[] d;
    public transient int e;
    public transient int f;

    @tv1
    @jm8
    public transient Set<K> m;

    public class a extends vc2<K, V>.e<K> {
        public a() {
            super(vc2.this, null);
        }

        @Override // vc2.e
        @kzb
        public K a(int i) {
            return (K) vc2.this.key(i);
        }
    }

    public class b extends vc2<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super(vc2.this, null);
        }

        @Override // vc2.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(int entry) {
            return new g(entry);
        }
    }

    public class c extends vc2<K, V>.e<V> {
        public c() {
            super(vc2.this, null);
        }

        @Override // vc2.e
        @kzb
        public V a(int i) {
            return (V) vc2.this.value(i);
        }
    }

    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            vc2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            Map<K, V> mapV = vc2.this.v();
            if (mapV != null) {
                return mapV.entrySet().contains(o);
            }
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            int iIndexOf = vc2.this.indexOf(entry.getKey());
            return iIndexOf != -1 && v3b.equal(vc2.this.value(iIndexOf), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return vc2.this.w();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            Map<K, V> mapV = vc2.this.v();
            if (mapV != null) {
                return mapV.entrySet().remove(o);
            }
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            if (vc2.this.E()) {
                return false;
            }
            int iHashTableMask = vc2.this.hashTableMask();
            int iF = xc2.f(entry.getKey(), entry.getValue(), iHashTableMask, vc2.this.requireTable(), vc2.this.requireEntries(), vc2.this.requireKeys(), vc2.this.requireValues());
            if (iF == -1) {
                return false;
            }
            vc2.this.D(iF, iHashTableMask);
            vc2.e(vc2.this);
            vc2.this.z();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return vc2.this.size();
        }
    }

    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            vc2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            return vc2.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return vc2.this.C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            Map<K, V> mapV = vc2.this.v();
            if (mapV != null) {
                return mapV.keySet().remove(o);
            }
            return vc2.this.removeHelper(o) != vc2.H;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return vc2.this.size();
        }
    }

    public final class g extends y2<K, V> {

        @kzb
        public final K a;
        public int b;

        public g(int i) {
            this.a = (K) vc2.this.key(i);
            this.b = i;
        }

        private void updateLastKnownIndex() {
            int i = this.b;
            if (i == -1 || i >= vc2.this.size() || !v3b.equal(this.a, vc2.this.key(this.b))) {
                this.b = vc2.this.indexOf(this.a);
            }
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K getKey() {
            return this.a;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V getValue() {
            Map<K, V> mapV = vc2.this.v();
            if (mapV != null) {
                return (V) w1b.a(mapV.get(this.a));
            }
            updateLastKnownIndex();
            int i = this.b;
            return i == -1 ? (V) w1b.b() : (V) vc2.this.value(i);
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V setValue(@kzb V v) {
            Map<K, V> mapV = vc2.this.v();
            if (mapV != null) {
                return (V) w1b.a(mapV.put(this.a, v));
            }
            updateLastKnownIndex();
            int i = this.b;
            if (i == -1) {
                vc2.this.put(this.a, v);
                return (V) w1b.b();
            }
            V v2 = (V) vc2.this.value(i);
            vc2.this.setValue(this.b, v);
            return v2;
        }
    }

    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            vc2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return vc2.this.G();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return vc2.this.size();
        }
    }

    public vc2() {
        A(3);
    }

    public static <K, V> vc2<K, V> create() {
        return new vc2<>();
    }

    public static <K, V> vc2<K, V> createWithExpectedSize(int expectedSize) {
        return new vc2<>(expectedSize);
    }

    public static /* synthetic */ int e(vc2 vc2Var) {
        int i = vc2Var.f;
        vc2Var.f = i - 1;
        return i;
    }

    private int entry(int i) {
        return requireEntries()[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int hashTableMask() {
        return (1 << (this.e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int indexOf(@tv1 Object key) {
        if (E()) {
            return -1;
        }
        int iD = q57.d(key);
        int iHashTableMask = hashTableMask();
        int iH = xc2.h(requireTable(), iD & iHashTableMask);
        if (iH == 0) {
            return -1;
        }
        int iB = xc2.b(iD, iHashTableMask);
        do {
            int i = iH - 1;
            int iEntry = entry(i);
            if (xc2.b(iEntry, iHashTableMask) == iB && v3b.equal(key, key(i))) {
                return i;
            }
            iH = xc2.c(iEntry, iHashTableMask);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K key(int i) {
        return (K) requireKeys()[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        A(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object removeHelper(@tv1 Object key) {
        if (E()) {
            return H;
        }
        int iHashTableMask = hashTableMask();
        int iF = xc2.f(key, null, iHashTableMask, requireTable(), requireEntries(), requireKeys(), null);
        if (iF == -1) {
            return H;
        }
        V vValue = value(iF);
        D(iF, iHashTableMask);
        this.f--;
        z();
        return vValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] requireEntries() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireKeys() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object requireTable() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] requireValues() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void resizeMeMaybe(int newSize) {
        int iMin;
        int length = requireEntries().length;
        if (newSize <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        F(iMin);
    }

    @vn1
    private int resizeTable(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object objA = xc2.a(newCapacity);
        int i = newCapacity - 1;
        if (targetEntryIndex != 0) {
            xc2.i(objA, targetHash & i, targetEntryIndex + 1);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i2 = 0; i2 <= oldMask; i2++) {
            int iH = xc2.h(objRequireTable, i2);
            while (iH != 0) {
                int i3 = iH - 1;
                int i4 = iArrRequireEntries[i3];
                int iB = xc2.b(i4, oldMask) | i2;
                int i5 = iB & i;
                int iH2 = xc2.h(objA, i5);
                xc2.i(objA, i5, iH);
                iArrRequireEntries[i3] = xc2.d(iB, iH2, i);
                iH = xc2.c(i4, oldMask);
            }
        }
        this.a = objA;
        setHashTableMask(i);
        return i;
    }

    private void setEntry(int i, int value) {
        requireEntries()[i] = value;
    }

    private void setHashTableMask(int mask) {
        this.e = xc2.d(this.e, 32 - Integer.numberOfLeadingZeros(mask), 31);
    }

    private void setKey(int i, K key) {
        requireKeys()[i] = key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i, V value) {
        requireValues()[i] = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V value(int i) {
        return (V) requireValues()[i];
    }

    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<Map.Entry<K, V>> itW = w();
        while (itW.hasNext()) {
            Map.Entry<K, V> next = itW.next();
            stream.writeObject(next.getKey());
            stream.writeObject(next.getValue());
        }
    }

    public void A(int expectedSize) {
        bqc.checkArgument(expectedSize >= 0, "Expected size must be >= 0");
        this.e = y08.constrainToRange(expectedSize, 1, 1073741823);
    }

    public void B(int entryIndex, @kzb K key, @kzb V value, int hash, int mask) {
        setEntry(entryIndex, xc2.d(hash, 0, mask));
        setKey(entryIndex, key);
        setValue(entryIndex, value);
    }

    public Iterator<K> C() {
        Map<K, V> mapV = v();
        return mapV != null ? mapV.keySet().iterator() : new a();
    }

    public void D(int dstIndex, int mask) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int size = size();
        int i = size - 1;
        if (dstIndex >= i) {
            objArrRequireKeys[dstIndex] = null;
            objArrRequireValues[dstIndex] = null;
            iArrRequireEntries[dstIndex] = 0;
            return;
        }
        Object obj = objArrRequireKeys[i];
        objArrRequireKeys[dstIndex] = obj;
        objArrRequireValues[dstIndex] = objArrRequireValues[i];
        objArrRequireKeys[i] = null;
        objArrRequireValues[i] = null;
        iArrRequireEntries[dstIndex] = iArrRequireEntries[i];
        iArrRequireEntries[i] = 0;
        int iD = q57.d(obj) & mask;
        int iH = xc2.h(objRequireTable, iD);
        if (iH == size) {
            xc2.i(objRequireTable, iD, dstIndex + 1);
            return;
        }
        while (true) {
            int i2 = iH - 1;
            int i3 = iArrRequireEntries[i2];
            int iC = xc2.c(i3, mask);
            if (iC == size) {
                iArrRequireEntries[i2] = xc2.d(i3, dstIndex + 1, mask);
                return;
            }
            iH = iC;
        }
    }

    public boolean E() {
        return this.a == null;
    }

    public void F(int newCapacity) {
        this.b = Arrays.copyOf(requireEntries(), newCapacity);
        this.c = Arrays.copyOf(requireKeys(), newCapacity);
        this.d = Arrays.copyOf(requireValues(), newCapacity);
    }

    public Iterator<V> G() {
        Map<K, V> mapV = v();
        return mapV != null ? mapV.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (E()) {
            return;
        }
        z();
        Map<K, V> mapV = v();
        if (mapV != null) {
            this.e = y08.constrainToRange(size(), 3, 1073741823);
            mapV.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.f, (Object) null);
        Arrays.fill(requireValues(), 0, this.f, (Object) null);
        xc2.g(requireTable());
        Arrays.fill(requireEntries(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@tv1 Object key) {
        Map<K, V> mapV = v();
        if (mapV != null) {
            return mapV.containsKey(key);
        }
        return indexOf(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@tv1 Object value) {
        Map<K, V> mapV = v();
        if (mapV != null) {
            return mapV.containsValue(value);
        }
        for (int i = 0; i < this.f; i++) {
            if (v3b.equal(value, value(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.C;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setR = r();
        this.C = setR;
        return setR;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tv1
    public V get(@tv1 Object key) {
        Map<K, V> mapV = v();
        if (mapV != null) {
            return mapV.get(key);
        }
        int iIndexOf = indexOf(key);
        if (iIndexOf == -1) {
            return null;
        }
        n(iIndexOf);
        return value(iIndexOf);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.m;
        if (set != null) {
            return set;
        }
        Set<K> setT = t();
        this.m = setT;
        return setT;
    }

    public void n(int index) {
    }

    public int o(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    @vn1
    public int p() {
        bqc.checkState(E(), "Arrays already allocated");
        int i = this.e;
        int iJ = xc2.j(i);
        this.a = xc2.a(iJ);
        setHashTableMask(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        this.d = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V put(@kzb K k, @kzb V v) {
        int iResizeTable;
        int i;
        if (E()) {
            p();
        }
        Map<K, V> mapV = v();
        if (mapV != null) {
            return mapV.put(k, v);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int i2 = this.f;
        int i3 = i2 + 1;
        int iD = q57.d(k);
        int iHashTableMask = hashTableMask();
        int i4 = iD & iHashTableMask;
        int iH = xc2.h(requireTable(), i4);
        if (iH != 0) {
            int iB = xc2.b(iD, iHashTableMask);
            int i5 = 0;
            while (true) {
                int i6 = iH - 1;
                int i7 = iArrRequireEntries[i6];
                if (xc2.b(i7, iHashTableMask) == iB && v3b.equal(k, objArrRequireKeys[i6])) {
                    V v2 = (V) objArrRequireValues[i6];
                    objArrRequireValues[i6] = v;
                    n(i6);
                    return v2;
                }
                int iC = xc2.c(i7, iHashTableMask);
                i5++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i5 >= 9) {
                        return q().put(k, v);
                    }
                    if (i3 > iHashTableMask) {
                        iResizeTable = resizeTable(iHashTableMask, xc2.e(iHashTableMask), iD, i2);
                        i = iResizeTable;
                    } else {
                        iArrRequireEntries[i6] = xc2.d(i7, i3, iHashTableMask);
                        i = iHashTableMask;
                    }
                }
            }
        } else if (i3 > iHashTableMask) {
            iResizeTable = resizeTable(iHashTableMask, xc2.e(iHashTableMask), iD, i2);
            i = iResizeTable;
        } else {
            xc2.i(requireTable(), i4, i3);
            i = iHashTableMask;
        }
        resizeMeMaybe(i3);
        B(i2, k, v, iD, i);
        this.f = i3;
        z();
        return null;
    }

    @vn1
    public Map<K, V> q() {
        Map<K, V> mapS = s(hashTableMask() + 1);
        int iX = x();
        while (iX >= 0) {
            mapS.put(key(iX), value(iX));
            iX = y(iX);
        }
        this.a = mapS;
        this.b = null;
        this.c = null;
        this.d = null;
        z();
        return mapS;
    }

    public Set<Map.Entry<K, V>> r() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @vn1
    @tv1
    public V remove(@tv1 Object obj) {
        Map<K, V> mapV = v();
        if (mapV != null) {
            return mapV.remove(obj);
        }
        V v = (V) removeHelper(obj);
        if (v == H) {
            return null;
        }
        return v;
    }

    public Map<K, V> s(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapV = v();
        return mapV != null ? mapV.size() : this.f;
    }

    public Set<K> t() {
        return new f();
    }

    public void trimToSize() {
        if (E()) {
            return;
        }
        Map<K, V> mapV = v();
        if (mapV != null) {
            Map<K, V> mapS = s(size());
            mapS.putAll(mapV);
            this.a = mapS;
            return;
        }
        int i = this.f;
        if (i < requireEntries().length) {
            F(i);
        }
        int iJ = xc2.j(i);
        int iHashTableMask = hashTableMask();
        if (iJ < iHashTableMask) {
            resizeTable(iHashTableMask, iJ, 0, 0);
        }
    }

    public Collection<V> u() {
        return new h();
    }

    @tv1
    @nkh
    public Map<K, V> v() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.F;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionU = u();
        this.F = collectionU;
        return collectionU;
    }

    public Iterator<Map.Entry<K, V>> w() {
        Map<K, V> mapV = v();
        return mapV != null ? mapV.entrySet().iterator() : new b();
    }

    public int x() {
        return isEmpty() ? -1 : 0;
    }

    public int y(int entryIndex) {
        int i = entryIndex + 1;
        if (i < this.f) {
            return i;
        }
        return -1;
    }

    public void z() {
        this.e += 32;
    }

    public vc2(int expectedSize) {
        A(expectedSize);
    }

    public abstract class e<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c;

        private e() {
            this.a = vc2.this.e;
            this.b = vc2.this.x();
            this.c = -1;
        }

        private void checkForConcurrentModification() {
            if (vc2.this.e != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        @kzb
        public abstract T a(int entry);

        public void b() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            checkForConcurrentModification();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.c = i;
            T tA = a(i);
            this.b = vc2.this.y(this.b);
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForConcurrentModification();
            a82.e(this.c >= 0);
            b();
            vc2 vc2Var = vc2.this;
            vc2Var.remove(vc2Var.key(this.c));
            this.b = vc2.this.o(this.b, this.c);
            this.c = -1;
        }

        public /* synthetic */ e(vc2 vc2Var, a aVar) {
            this();
        }
    }
}
