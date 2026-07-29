package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class u9c {

    public static final class a<K, V> implements d<K, V> {
        public static final /* synthetic */ boolean c = false;
        public final K[] a;
        public final V[] b;

        public a(K k, V v, K k2, V v2) {
            this(new Object[]{k, k2}, new Object[]{v, v2});
        }

        private int indexOfKey(K k) {
            int i = 0;
            while (true) {
                K[] kArr = this.a;
                if (i >= kArr.length) {
                    return -1;
                }
                if (kArr[i] == k) {
                    return i;
                }
                i++;
            }
        }

        @Override // u9c.d
        public V get(K k, int i, int i2) {
            int i3 = 0;
            while (true) {
                K[] kArr = this.a;
                if (i3 >= kArr.length) {
                    return null;
                }
                if (kArr[i3] == k) {
                    return this.b[i3];
                }
                i3++;
            }
        }

        @Override // u9c.d
        public d<K, V> put(K k, V v, int i, int i2) {
            int iHashCode = this.a[0].hashCode();
            if (iHashCode != i) {
                return b.a(new c(k, v), i, this, iHashCode, i2);
            }
            int iIndexOfKey = indexOfKey(k);
            if (iIndexOfKey != -1) {
                K[] kArr = this.a;
                Object[] objArrCopyOf = Arrays.copyOf(kArr, kArr.length);
                Object[] objArrCopyOf2 = Arrays.copyOf(this.b, this.a.length);
                objArrCopyOf[iIndexOfKey] = k;
                objArrCopyOf2[iIndexOfKey] = v;
                return new a(objArrCopyOf, objArrCopyOf2);
            }
            K[] kArr2 = this.a;
            Object[] objArrCopyOf3 = Arrays.copyOf(kArr2, kArr2.length + 1);
            Object[] objArrCopyOf4 = Arrays.copyOf(this.b, this.a.length + 1);
            K[] kArr3 = this.a;
            objArrCopyOf3[kArr3.length] = k;
            objArrCopyOf4[kArr3.length] = v;
            return new a(objArrCopyOf3, objArrCopyOf4);
        }

        @Override // u9c.d
        public int size() {
            return this.b.length;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("CollisionLeaf(");
            for (int i = 0; i < this.b.length; i++) {
                sb.append("(key=");
                sb.append(this.a[i]);
                sb.append(" value=");
                sb.append(this.b[i]);
                sb.append(") ");
            }
            sb.append(wja.d);
            return sb.toString();
        }

        private a(K[] kArr, V[] vArr) {
            this.a = kArr;
            this.b = vArr;
        }
    }

    public static final class b<K, V> implements d<K, V> {
        public static final int d = 5;
        public static final int e = 31;
        public static final /* synthetic */ boolean f = false;
        public final int a;
        public final d<K, V>[] b;
        public final int c;

        private b(int i, d<K, V>[] dVarArr, int i2) {
            this.a = i;
            this.b = dVarArr;
            this.c = i2;
        }

        public static <K, V> d<K, V> a(d<K, V> dVar, int i, d<K, V> dVar2, int i2, int i3) {
            int iIndexBit = indexBit(i, i3);
            int iIndexBit2 = indexBit(i2, i3);
            if (iIndexBit == iIndexBit2) {
                d dVarA = a(dVar, i, dVar2, i2, i3 + 5);
                return new b(iIndexBit, new d[]{dVarA}, dVarA.size());
            }
            if (uncompressedIndex(i, i3) > uncompressedIndex(i2, i3)) {
                dVar2 = dVar;
                dVar = dVar2;
            }
            return new b(iIndexBit | iIndexBit2, new d[]{dVar, dVar2}, dVar.size() + dVar2.size());
        }

        private int compressedIndex(int i) {
            return Integer.bitCount((i - 1) & this.a);
        }

        private static int indexBit(int i, int i2) {
            return 1 << uncompressedIndex(i, i2);
        }

        private static int uncompressedIndex(int i, int i2) {
            return (i >>> i2) & 31;
        }

        @Override // u9c.d
        public V get(K k, int i, int i2) {
            int iIndexBit = indexBit(i, i2);
            if ((this.a & iIndexBit) == 0) {
                return null;
            }
            return this.b[compressedIndex(iIndexBit)].get(k, i, i2 + 5);
        }

        @Override // u9c.d
        public d<K, V> put(K k, V v, int i, int i2) {
            int iIndexBit = indexBit(i, i2);
            int iCompressedIndex = compressedIndex(iIndexBit);
            int i3 = this.a;
            if ((i3 & iIndexBit) != 0) {
                d<K, V>[] dVarArr = this.b;
                d[] dVarArr2 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length);
                dVarArr2[iCompressedIndex] = this.b[iCompressedIndex].put(k, v, i, i2 + 5);
                return new b(this.a, dVarArr2, (size() + dVarArr2[iCompressedIndex].size()) - this.b[iCompressedIndex].size());
            }
            int i4 = i3 | iIndexBit;
            d<K, V>[] dVarArr3 = this.b;
            d[] dVarArr4 = new d[dVarArr3.length + 1];
            System.arraycopy(dVarArr3, 0, dVarArr4, 0, iCompressedIndex);
            dVarArr4[iCompressedIndex] = new c(k, v);
            d<K, V>[] dVarArr5 = this.b;
            System.arraycopy(dVarArr5, iCompressedIndex, dVarArr4, iCompressedIndex + 1, dVarArr5.length - iCompressedIndex);
            return new b(i4, dVarArr4, size() + 1);
        }

        @Override // u9c.d
        public int size() {
            return this.c;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("CompressedIndex(");
            sb.append(String.format("bitmap=%s ", Integer.toBinaryString(this.a)));
            for (d<K, V> dVar : this.b) {
                sb.append(dVar);
                sb.append(f.z);
            }
            sb.append(wja.d);
            return sb.toString();
        }
    }

    public static final class c<K, V> implements d<K, V> {
        public final K a;
        public final V b;

        public c(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // u9c.d
        public V get(K k, int i, int i2) {
            if (this.a == k) {
                return this.b;
            }
            return null;
        }

        @Override // u9c.d
        public d<K, V> put(K k, V v, int i, int i2) {
            int iHashCode = this.a.hashCode();
            if (iHashCode != i) {
                return b.a(new c(k, v), i, this, iHashCode, i2);
            }
            return this.a == k ? new c(k, v) : new a(this.a, this.b, k, v);
        }

        @Override // u9c.d
        public int size() {
            return 1;
        }

        public String toString() {
            return String.format("Leaf(key=%s value=%s)", this.a, this.b);
        }
    }

    public interface d<K, V> {
        V get(K k, int i, int i2);

        d<K, V> put(K k, V v, int i, int i2);

        int size();
    }

    private u9c() {
    }

    public static <K, V> V a(d<K, V> dVar, K k) {
        if (dVar == null) {
            return null;
        }
        return dVar.get(k, k.hashCode(), 0);
    }

    public static <K, V> d<K, V> b(d<K, V> dVar, K k, V v) {
        return dVar == null ? new c(k, v) : dVar.put(k, v, k.hashCode(), 0);
    }
}
