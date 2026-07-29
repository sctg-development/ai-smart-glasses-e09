package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class kfd<K, V> extends uk7<K, V> {
    public static final byte F = -1;
    public static final int H = 128;
    public static final int L = 32768;
    public static final int M = 255;
    public static final int N = 65535;
    public static final uk7<Object, Object> Q = new kfd(null, new Object[0], 0);

    @i48
    private static final long serialVersionUID = 0;
    public final transient int C;

    @tv1
    public final transient Object f;

    @nkh
    public final transient Object[] m;

    public static class a<K, V> extends ml7<Map.Entry<K, V>> {
        public final transient Object[] C;
        public final transient int F;
        public final transient int H;
        public final transient uk7<K, V> m;

        /* JADX INFO: renamed from: kfd$a$a, reason: collision with other inner class name */
        public class C0467a extends qk7<Map.Entry<K, V>> {
            public C0467a() {
            }

            @Override // defpackage.gk7
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.H;
            }

            @Override // defpackage.qk7, defpackage.gk7
            @i48
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // java.util.List
            public Map.Entry<K, V> get(int index) {
                bqc.checkElementIndex(index, a.this.H);
                int i = index * 2;
                Object obj = a.this.C[a.this.F + i];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.C[i + (a.this.F ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
        }

        public a(uk7<K, V> map, Object[] alternatingKeysAndValues, int keyOffset, int size) {
            this.m = map;
            this.C = alternatingKeysAndValues;
            this.F = keyOffset;
            this.H = size;
        }

        @Override // defpackage.gk7
        public int a(Object[] dst, int offset) {
            return asList().a(dst, offset);
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.m.get(key));
        }

        @Override // defpackage.ml7
        public qk7<Map.Entry<K, V>> h() {
            return new C0467a();
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.H;
        }

        @Override // defpackage.ml7, defpackage.gk7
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

    public static final class b<K> extends ml7<K> {
        public final transient qk7<K> C;
        public final transient uk7<K, ?> m;

        public b(uk7<K, ?> map, qk7<K> list) {
            this.m = map;
            this.C = list;
        }

        @Override // defpackage.gk7
        public int a(Object[] dst, int offset) {
            return asList().a(dst, offset);
        }

        @Override // defpackage.ml7, defpackage.gk7
        public qk7<K> asList() {
            return this.C;
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            return this.m.get(object) != null;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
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
        public i3h<K> iterator() {
            return asList().iterator();
        }
    }

    public static final class c extends qk7<Object> {
        public final transient Object[] d;
        public final transient int e;
        public final transient int f;

        public c(Object[] alternatingKeysAndValues, int offset, int size) {
            this.d = alternatingKeysAndValues;
            this.e = offset;
            this.f = size;
        }

        @Override // java.util.List
        public Object get(int index) {
            bqc.checkElementIndex(index, this.f);
            Object obj = this.d[(index * 2) + this.e];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f;
        }

        @Override // defpackage.qk7, defpackage.gk7
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    private kfd(@tv1 Object hashTable, Object[] alternatingKeysAndValues, int size) {
        this.f = hashTable;
        this.m = alternatingKeysAndValues;
        this.C = size;
    }

    @tv1
    private static Object createHashTable(Object[] alternatingKeysAndValues, int n, int tableSize, int keyOffset) {
        uk7.d.a aVar = null;
        if (n == 1) {
            Object obj = alternatingKeysAndValues[keyOffset];
            Objects.requireNonNull(obj);
            Object obj2 = alternatingKeysAndValues[keyOffset ^ 1];
            Objects.requireNonNull(obj2);
            a82.a(obj, obj2);
            return null;
        }
        int i = tableSize - 1;
        int i2 = -1;
        if (tableSize <= 128) {
            byte[] bArr = new byte[tableSize];
            Arrays.fill(bArr, (byte) -1);
            int i3 = 0;
            for (int i4 = 0; i4 < n; i4++) {
                int i5 = (i4 * 2) + keyOffset;
                int i6 = (i3 * 2) + keyOffset;
                Object obj3 = alternatingKeysAndValues[i5];
                Objects.requireNonNull(obj3);
                Object obj4 = alternatingKeysAndValues[i5 ^ 1];
                Objects.requireNonNull(obj4);
                a82.a(obj3, obj4);
                int iC = q57.c(obj3.hashCode());
                while (true) {
                    int i7 = iC & i;
                    int i8 = bArr[i7] & 255;
                    if (i8 == 255) {
                        bArr[i7] = (byte) i6;
                        if (i3 < i4) {
                            alternatingKeysAndValues[i6] = obj3;
                            alternatingKeysAndValues[i6 ^ 1] = obj4;
                        }
                        i3++;
                        break;
                    }
                    if (obj3.equals(alternatingKeysAndValues[i8])) {
                        int i9 = i8 ^ 1;
                        Object obj5 = alternatingKeysAndValues[i9];
                        Objects.requireNonNull(obj5);
                        aVar = new uk7.d.a(obj3, obj4, obj5);
                        alternatingKeysAndValues[i9] = obj4;
                        break;
                    }
                    iC = i7 + 1;
                }
            }
            return i3 == n ? bArr : new Object[]{bArr, Integer.valueOf(i3), aVar};
        }
        if (tableSize <= 32768) {
            short[] sArr = new short[tableSize];
            Arrays.fill(sArr, (short) -1);
            int i10 = 0;
            for (int i11 = 0; i11 < n; i11++) {
                int i12 = (i11 * 2) + keyOffset;
                int i13 = (i10 * 2) + keyOffset;
                Object obj6 = alternatingKeysAndValues[i12];
                Objects.requireNonNull(obj6);
                Object obj7 = alternatingKeysAndValues[i12 ^ 1];
                Objects.requireNonNull(obj7);
                a82.a(obj6, obj7);
                int iC2 = q57.c(obj6.hashCode());
                while (true) {
                    int i14 = iC2 & i;
                    int i15 = sArr[i14] & czg.d;
                    if (i15 == 65535) {
                        sArr[i14] = (short) i13;
                        if (i10 < i11) {
                            alternatingKeysAndValues[i13] = obj6;
                            alternatingKeysAndValues[i13 ^ 1] = obj7;
                        }
                        i10++;
                        break;
                    }
                    if (obj6.equals(alternatingKeysAndValues[i15])) {
                        int i16 = i15 ^ 1;
                        Object obj8 = alternatingKeysAndValues[i16];
                        Objects.requireNonNull(obj8);
                        aVar = new uk7.d.a(obj6, obj7, obj8);
                        alternatingKeysAndValues[i16] = obj7;
                        break;
                    }
                    iC2 = i14 + 1;
                }
            }
            return i10 == n ? sArr : new Object[]{sArr, Integer.valueOf(i10), aVar};
        }
        int[] iArr = new int[tableSize];
        Arrays.fill(iArr, -1);
        int i17 = 0;
        int i18 = 0;
        while (i17 < n) {
            int i19 = (i17 * 2) + keyOffset;
            int i20 = (i18 * 2) + keyOffset;
            Object obj9 = alternatingKeysAndValues[i19];
            Objects.requireNonNull(obj9);
            Object obj10 = alternatingKeysAndValues[i19 ^ 1];
            Objects.requireNonNull(obj10);
            a82.a(obj9, obj10);
            int iC3 = q57.c(obj9.hashCode());
            while (true) {
                int i21 = iC3 & i;
                int i22 = iArr[i21];
                if (i22 == i2) {
                    iArr[i21] = i20;
                    if (i18 < i17) {
                        alternatingKeysAndValues[i20] = obj9;
                        alternatingKeysAndValues[i20 ^ 1] = obj10;
                    }
                    i18++;
                    break;
                }
                if (obj9.equals(alternatingKeysAndValues[i22])) {
                    int i23 = i22 ^ 1;
                    Object obj11 = alternatingKeysAndValues[i23];
                    Objects.requireNonNull(obj11);
                    aVar = new uk7.d.a(obj9, obj10, obj11);
                    alternatingKeysAndValues[i23] = obj10;
                    break;
                }
                iC3 = i21 + 1;
                i2 = -1;
            }
            i17++;
            i2 = -1;
        }
        return i18 == n ? iArr : new Object[]{iArr, Integer.valueOf(i18), aVar};
    }

    public static <K, V> kfd<K, V> j(int n, Object[] alternatingKeysAndValues) {
        return k(n, alternatingKeysAndValues, null);
    }

    public static <K, V> kfd<K, V> k(int n, Object[] alternatingKeysAndValues, uk7.d<K, V> builder) {
        if (n == 0) {
            return (kfd) Q;
        }
        if (n == 1) {
            Object obj = alternatingKeysAndValues[0];
            Objects.requireNonNull(obj);
            Object obj2 = alternatingKeysAndValues[1];
            Objects.requireNonNull(obj2);
            a82.a(obj, obj2);
            return new kfd<>(null, alternatingKeysAndValues, 1);
        }
        bqc.checkPositionIndex(n, alternatingKeysAndValues.length >> 1);
        Object objCreateHashTable = createHashTable(alternatingKeysAndValues, n, ml7.g(n), 0);
        if (objCreateHashTable instanceof Object[]) {
            Object[] objArr = (Object[]) objCreateHashTable;
            uk7.d.a aVar = (uk7.d.a) objArr[2];
            if (builder == null) {
                throw aVar.a();
            }
            builder.e = aVar;
            Object obj3 = objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            alternatingKeysAndValues = Arrays.copyOf(alternatingKeysAndValues, iIntValue * 2);
            objCreateHashTable = obj3;
            n = iIntValue;
        }
        return new kfd<>(objCreateHashTable, alternatingKeysAndValues, n);
    }

    @tv1
    public static Object l(Object[] alternatingKeysAndValues, int n, int tableSize, int keyOffset) {
        Object objCreateHashTable = createHashTable(alternatingKeysAndValues, n, tableSize, keyOffset);
        if (objCreateHashTable instanceof Object[]) {
            throw ((uk7.d.a) ((Object[]) objCreateHashTable)[2]).a();
        }
        return objCreateHashTable;
    }

    @tv1
    public static Object m(@tv1 Object hashTableObject, Object[] alternatingKeysAndValues, int size, int keyOffset, @tv1 Object key) {
        if (key == null) {
            return null;
        }
        if (size == 1) {
            Object obj = alternatingKeysAndValues[keyOffset];
            Objects.requireNonNull(obj);
            if (!obj.equals(key)) {
                return null;
            }
            Object obj2 = alternatingKeysAndValues[keyOffset ^ 1];
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if (hashTableObject == null) {
            return null;
        }
        if (hashTableObject instanceof byte[]) {
            byte[] bArr = (byte[]) hashTableObject;
            int length = bArr.length - 1;
            int iC = q57.c(key.hashCode());
            while (true) {
                int i = iC & length;
                int i2 = bArr[i] & 255;
                if (i2 == 255) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i2])) {
                    return alternatingKeysAndValues[i2 ^ 1];
                }
                iC = i + 1;
            }
        } else if (hashTableObject instanceof short[]) {
            short[] sArr = (short[]) hashTableObject;
            int length2 = sArr.length - 1;
            int iC2 = q57.c(key.hashCode());
            while (true) {
                int i3 = iC2 & length2;
                int i4 = sArr[i3] & czg.d;
                if (i4 == 65535) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i4])) {
                    return alternatingKeysAndValues[i4 ^ 1];
                }
                iC2 = i3 + 1;
            }
        } else {
            int[] iArr = (int[]) hashTableObject;
            int length3 = iArr.length - 1;
            int iC3 = q57.c(key.hashCode());
            while (true) {
                int i5 = iC3 & length3;
                int i6 = iArr[i5];
                if (i6 == -1) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i6])) {
                    return alternatingKeysAndValues[i6 ^ 1];
                }
                iC3 = i5 + 1;
            }
        }
    }

    @Override // defpackage.uk7
    public ml7<Map.Entry<K, V>> c() {
        return new a(this, this.m, 0, this.C);
    }

    @Override // defpackage.uk7
    public ml7<K> d() {
        return new b(this, new c(this.m, 0, this.C));
    }

    @Override // defpackage.uk7
    public gk7<V> e() {
        return new c(this.m, 1, this.C);
    }

    @Override // defpackage.uk7, java.util.Map
    @tv1
    public V get(@tv1 Object obj) {
        V v = (V) m(this.f, this.m, this.C, 0, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // defpackage.uk7
    public boolean h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.C;
    }

    @Override // defpackage.uk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }
}
