package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class qte<K, V> {
    public static final int d = 8;

    @dza
    public int[] a;

    @dza
    public Object[] b;
    public int c;

    @gb8
    public qte() {
        this(0, 1, null);
    }

    public static /* synthetic */ void size$annotations() {
    }

    public final int a() {
        return this.c;
    }

    public final int b(@dza Object obj, int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return -1;
        }
        int iBinarySearchInternal = av2.binarySearchInternal(this.a, i2, i);
        if (iBinarySearchInternal < 0 || t08.areEqual(obj, this.b[iBinarySearchInternal << 1])) {
            return iBinarySearchInternal;
        }
        int i3 = iBinarySearchInternal + 1;
        while (i3 < i2 && this.a[i3] == i) {
            if (t08.areEqual(obj, this.b[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iBinarySearchInternal - 1; i4 >= 0 && this.a[i4] == i; i4--) {
            if (t08.areEqual(obj, this.b[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c() {
        int i = this.c;
        if (i == 0) {
            return -1;
        }
        int iBinarySearchInternal = av2.binarySearchInternal(this.a, i, 0);
        if (iBinarySearchInternal < 0 || this.b[iBinarySearchInternal << 1] == null) {
            return iBinarySearchInternal;
        }
        int i2 = iBinarySearchInternal + 1;
        while (i2 < i && this.a[i2] == 0) {
            if (this.b[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iBinarySearchInternal - 1; i3 >= 0 && this.a[i3] == 0; i3--) {
            if (this.b[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final void clear() {
        if (this.c > 0) {
            this.a = av2.a;
            this.b = av2.b;
            this.c = 0;
        }
        if (this.c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(K k) {
        return indexOfKey(k) >= 0;
    }

    public final boolean containsValue(V v) {
        return indexOfValue$ui_text_release(v) >= 0;
    }

    public final void d(int i) {
        this.c = i;
    }

    public final void ensureCapacity(int i) {
        int i2 = this.c;
        int[] iArr = this.a;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.b, i << 1);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.b = objArrCopyOf;
        }
        if (this.c != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof qte) {
                qte qteVar = (qte) obj;
                int i = this.c;
                if (i != qteVar.c) {
                    return false;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    K kKeyAt = keyAt(i2);
                    V vValueAt = valueAt(i2);
                    Object obj2 = qteVar.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj2 != null || !qteVar.containsKey(kKeyAt)) {
                            return false;
                        }
                    } else if (!t08.areEqual(vValueAt, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.c != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.c;
            for (int i4 = 0; i4 < i3; i4++) {
                K kKeyAt2 = keyAt(i4);
                V vValueAt2 = valueAt(i4);
                Object obj3 = ((Map) obj).get(kKeyAt2);
                if (vValueAt2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(kKeyAt2)) {
                        return false;
                    }
                } else if (!t08.areEqual(vValueAt2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @k1b
    public final V get(K k) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0) {
            return (V) this.b[(iIndexOfKey << 1) + 1];
        }
        return null;
    }

    public final V getOrDefault(K k, V v) {
        int iIndexOfKey = indexOfKey(k);
        return iIndexOfKey >= 0 ? (V) this.b[(iIndexOfKey << 1) + 1] : v;
    }

    public int hashCode() {
        int[] iArr = this.a;
        Object[] objArr = this.b;
        int i = this.c;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final int indexOfKey(@k1b Object obj) {
        return obj == null ? c() : b(obj, obj.hashCode());
    }

    public final int indexOfValue$ui_text_release(V v) {
        int i = this.c << 1;
        Object[] objArr = this.b;
        if (v == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (t08.areEqual(v, objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.c <= 0;
    }

    public final K keyAt(int i) {
        return (K) this.b[i << 1];
    }

    @k1b
    public final V put(K k, V v) {
        int iHashCode;
        int iB;
        int i = this.c;
        if (k == null) {
            iB = c();
            iHashCode = 0;
        } else {
            iHashCode = k.hashCode();
            iB = b(k, iHashCode);
        }
        if (iB >= 0) {
            int i2 = (iB << 1) + 1;
            Object[] objArr = this.b;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        int i3 = ~iB;
        int[] iArr = this.a;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.b, i4 << 1);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.b = objArrCopyOf;
            if (i != this.c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.a;
            int i5 = i3 + 1;
            q70.copyInto(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.b;
            q70.copyInto(objArr2, objArr2, i5 << 1, i3 << 1, this.c << 1);
        }
        int i6 = this.c;
        if (i == i6) {
            int[] iArr3 = this.a;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.b;
                int i7 = i3 << 1;
                objArr3[i7] = k;
                objArr3[i7 + 1] = v;
                this.c = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final void putAll(@dza qte<? extends K, ? extends V> qteVar) {
        int i = qteVar.c;
        ensureCapacity(this.c + i);
        if (this.c != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(qteVar.keyAt(i2), qteVar.valueAt(i2));
            }
        } else if (i > 0) {
            q70.copyInto(qteVar.a, this.a, 0, 0, i);
            q70.copyInto(qteVar.b, this.b, 0, 0, i << 1);
            this.c = i;
        }
    }

    @k1b
    public final V putIfAbsent(K k, V v) {
        V v2 = get(k);
        return v2 == null ? put(k, v) : v2;
    }

    @k1b
    public final V remove(K k) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    @k1b
    public final V removeAt(int i) {
        Object[] objArr = this.b;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.c;
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.a;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i4) {
                    int i5 = i + 1;
                    q70.copyInto(iArr, iArr, i, i5, i3);
                    Object[] objArr2 = this.b;
                    q70.copyInto(objArr2, objArr2, i2, i5 << 1, i3 << 1);
                }
                Object[] objArr3 = this.b;
                int i6 = i4 << 1;
                objArr3[i6] = null;
                objArr3[i6 + 1] = null;
            } else {
                int i7 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                int[] iArr2 = new int[i7];
                this.a = iArr2;
                this.b = new Object[i7 << 1];
                if (i > 0) {
                    q70.copyInto(iArr, iArr2, 0, 0, i);
                    q70.copyInto(objArr, this.b, 0, 0, i2);
                }
                if (i < i4) {
                    int i8 = i + 1;
                    q70.copyInto(iArr, this.a, i, i8, i3);
                    q70.copyInto(objArr, this.b, i2, i8 << 1, i3 << 1);
                }
            }
            if (i3 != this.c) {
                throw new ConcurrentModificationException();
            }
            this.c = i4;
        }
        return v;
    }

    @k1b
    public final V replace(K k, V v) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, v);
        }
        return null;
    }

    public final V setValueAt(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.b;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    public final int size() {
        return this.c;
    }

    @dza
    public String toString() {
        if (isEmpty()) {
            return eca.c;
        }
        StringBuilder sb = new StringBuilder(this.c * 28);
        sb.append('{');
        int i = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            K kKeyAt = keyAt(i2);
            if (kKeyAt != this) {
                sb.append(kKeyAt);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vValueAt = valueAt(i2);
            if (vValueAt != this) {
                sb.append(vValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final V valueAt(int i) {
        return (V) this.b[(i << 1) + 1];
    }

    @gb8
    public qte(int i) {
        if (i == 0) {
            this.a = av2.a;
            this.b = av2.b;
        } else {
            this.a = new int[i];
            this.b = new Object[i << 1];
        }
        this.c = 0;
    }

    public final boolean remove(K k, V v) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey < 0 || !t08.areEqual(v, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public final boolean replace(K k, V v, V v2) {
        int iIndexOfKey = indexOfKey(k);
        if (iIndexOfKey < 0 || valueAt(iIndexOfKey) != v) {
            return false;
        }
        setValueAt(iIndexOfKey, v2);
        return true;
    }

    public /* synthetic */ qte(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qte(@k1b qte<K, V> qteVar) {
        this(0, 1, null);
        if (qteVar != 0) {
            putAll(qteVar);
        }
    }
}
