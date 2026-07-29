package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class w2b<K> {
    public static final int i = 1073741824;
    public static final float j = 1.0f;
    public static final long k = 4294967295L;
    public static final long l = -4294967296L;
    public static final int m = 3;
    public static final int n = -1;
    public transient Object[] a;
    public transient int[] b;
    public transient int c;
    public transient int d;
    public transient int[] e;

    @nkh
    public transient long[] f;
    public transient float g;
    public transient int h;

    public class a extends ona.f<K> {

        @kzb
        public final K a;
        public int b;

        public a(int i) {
            this.a = (K) w2b.this.a[i];
            this.b = i;
        }

        public void a() {
            int i = this.b;
            if (i == -1 || i >= w2b.this.q() || !v3b.equal(this.a, w2b.this.a[this.b])) {
                this.b = w2b.this.h(this.a);
            }
        }

        @Override // nna.a
        public int getCount() {
            a();
            int i = this.b;
            if (i == -1) {
                return 0;
            }
            return w2b.this.b[i];
        }

        @Override // nna.a
        @kzb
        public K getElement() {
            return this.a;
        }

        @vn1
        public int setCount(int count) {
            a();
            int i = this.b;
            if (i == -1) {
                w2b.this.put(this.a, count);
                return 0;
            }
            int[] iArr = w2b.this.b;
            int i2 = iArr[i];
            iArr[i] = count;
            return i2;
        }
    }

    public w2b() {
        i(3, 1.0f);
    }

    public static <K> w2b<K> a() {
        return new w2b<>();
    }

    public static <K> w2b<K> b(int expectedSize) {
        return new w2b<>(expectedSize);
    }

    private static int getHash(long entry) {
        return (int) (entry >>> 32);
    }

    private static int getNext(long entry) {
        return (int) entry;
    }

    private int hashTableMask() {
        return this.e.length - 1;
    }

    private static long[] newEntries(int size) {
        long[] jArr = new long[size];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] newTable(int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void resizeMeMaybe(int newSize) {
        int length = this.f.length;
        if (newSize > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                o(iMax);
            }
        }
    }

    private void resizeTable(int newCapacity) {
        if (this.e.length >= 1073741824) {
            this.h = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (newCapacity * this.g)) + 1;
        int[] iArrNewTable = newTable(newCapacity);
        long[] jArr = this.f;
        int length = iArrNewTable.length - 1;
        for (int i3 = 0; i3 < this.c; i3++) {
            int hash = getHash(jArr[i3]);
            int i4 = hash & length;
            int i5 = iArrNewTable[i4];
            iArrNewTable[i4] = i3;
            jArr[i3] = (((long) hash) << 32) | (((long) i5) & 4294967295L);
        }
        this.h = i2;
        this.e = iArrNewTable;
    }

    private static long swapNext(long entry, int newNext) {
        return (entry & l) | (4294967295L & ((long) newNext));
    }

    public void c(int minCapacity) {
        if (minCapacity > this.f.length) {
            o(minCapacity);
        }
        if (minCapacity >= this.h) {
            resizeTable(Math.max(2, Integer.highestOneBit(minCapacity - 1) << 1));
        }
    }

    public void clear() {
        this.d++;
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, 0);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1L);
        this.c = 0;
    }

    public boolean containsKey(@tv1 Object key) {
        return h(key) != -1;
    }

    public int d() {
        return this.c == 0 ? -1 : 0;
    }

    public nna.a<K> e(int index) {
        bqc.checkElementIndex(index, this.c);
        return new a(index);
    }

    @kzb
    public K f(int i2) {
        bqc.checkElementIndex(i2, this.c);
        return (K) this.a[i2];
    }

    public int g(int index) {
        bqc.checkElementIndex(index, this.c);
        return this.b[index];
    }

    public int get(@tv1 Object key) {
        int iH = h(key);
        if (iH == -1) {
            return 0;
        }
        return this.b[iH];
    }

    public int h(@tv1 Object key) {
        int iD = q57.d(key);
        int next = this.e[hashTableMask() & iD];
        while (next != -1) {
            long j2 = this.f[next];
            if (getHash(j2) == iD && v3b.equal(key, this.a[next])) {
                return next;
            }
            next = getNext(j2);
        }
        return -1;
    }

    public void i(int expectedSize, float loadFactor) {
        bqc.checkArgument(expectedSize >= 0, "Initial capacity must be non-negative");
        bqc.checkArgument(loadFactor > 0.0f, "Illegal load factor");
        int iA = q57.a(expectedSize, loadFactor);
        this.e = newTable(iA);
        this.g = loadFactor;
        this.a = new Object[expectedSize];
        this.b = new int[expectedSize];
        this.f = newEntries(expectedSize);
        this.h = Math.max(1, (int) (iA * loadFactor));
    }

    public void j(int entryIndex, @kzb K key, int value, int hash) {
        this.f[entryIndex] = (((long) hash) << 32) | 4294967295L;
        this.a[entryIndex] = key;
        this.b[entryIndex] = value;
    }

    public void k(int dstIndex) {
        int iQ = q() - 1;
        if (dstIndex >= iQ) {
            this.a[dstIndex] = null;
            this.b[dstIndex] = 0;
            this.f[dstIndex] = -1;
            return;
        }
        Object[] objArr = this.a;
        objArr[dstIndex] = objArr[iQ];
        int[] iArr = this.b;
        iArr[dstIndex] = iArr[iQ];
        objArr[iQ] = null;
        iArr[iQ] = 0;
        long[] jArr = this.f;
        long j2 = jArr[iQ];
        jArr[dstIndex] = j2;
        jArr[iQ] = -1;
        int hash = getHash(j2) & hashTableMask();
        int[] iArr2 = this.e;
        int i2 = iArr2[hash];
        if (i2 == iQ) {
            iArr2[hash] = dstIndex;
            return;
        }
        while (true) {
            long j3 = this.f[i2];
            int next = getNext(j3);
            if (next == iQ) {
                this.f[i2] = swapNext(j3, dstIndex);
                return;
            }
            i2 = next;
        }
    }

    public int l(int index) {
        int i2 = index + 1;
        if (i2 < this.c) {
            return i2;
        }
        return -1;
    }

    public int m(int oldNextIndex, int removedIndex) {
        return oldNextIndex - 1;
    }

    @vn1
    public int n(int entryIndex) {
        return remove(this.a[entryIndex], getHash(this.f[entryIndex]));
    }

    public void o(int newCapacity) {
        this.a = Arrays.copyOf(this.a, newCapacity);
        this.b = Arrays.copyOf(this.b, newCapacity);
        long[] jArr = this.f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        if (newCapacity > length) {
            Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
        }
        this.f = jArrCopyOf;
    }

    public void p(int index, int newValue) {
        bqc.checkElementIndex(index, this.c);
        this.b[index] = newValue;
    }

    @vn1
    public int put(@kzb K key, int value) {
        a82.d(value, "count");
        long[] jArr = this.f;
        Object[] objArr = this.a;
        int[] iArr = this.b;
        int iD = q57.d(key);
        int iHashTableMask = hashTableMask() & iD;
        int i2 = this.c;
        int[] iArr2 = this.e;
        int i3 = iArr2[iHashTableMask];
        if (i3 == -1) {
            iArr2[iHashTableMask] = i2;
        } else {
            while (true) {
                long j2 = jArr[i3];
                if (getHash(j2) == iD && v3b.equal(key, objArr[i3])) {
                    int i4 = iArr[i3];
                    iArr[i3] = value;
                    return i4;
                }
                int next = getNext(j2);
                if (next == -1) {
                    jArr[i3] = swapNext(j2, i2);
                    break;
                }
                i3 = next;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i5 = i2 + 1;
        resizeMeMaybe(i5);
        j(i2, key, value, iD);
        this.c = i5;
        if (i2 >= this.h) {
            resizeTable(this.e.length * 2);
        }
        this.d++;
        return 0;
    }

    public int q() {
        return this.c;
    }

    @vn1
    public int remove(@tv1 Object key) {
        return remove(key, q57.d(key));
    }

    private int remove(@tv1 Object key, int hash) {
        int iHashTableMask = hashTableMask() & hash;
        int i2 = this.e[iHashTableMask];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (getHash(this.f[i2]) == hash && v3b.equal(key, this.a[i2])) {
                int i4 = this.b[i2];
                if (i3 == -1) {
                    this.e[iHashTableMask] = getNext(this.f[i2]);
                } else {
                    long[] jArr = this.f;
                    jArr[i3] = swapNext(jArr[i3], getNext(jArr[i2]));
                }
                k(i2);
                this.c--;
                this.d++;
                return i4;
            }
            int next = getNext(this.f[i2]);
            if (next == -1) {
                return 0;
            }
            i3 = i2;
            i2 = next;
        }
    }

    public w2b(w2b<? extends K> map) {
        i(map.q(), 1.0f);
        int iD = map.d();
        while (iD != -1) {
            put(map.f(iD), map.g(iD));
            iD = map.l(iD);
        }
    }

    public w2b(int capacity) {
        this(capacity, 1.0f);
    }

    public w2b(int expectedSize, float loadFactor) {
        i(expectedSize, loadFactor);
    }
}
