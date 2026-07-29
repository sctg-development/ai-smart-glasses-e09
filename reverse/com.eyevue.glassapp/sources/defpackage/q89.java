package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLongSparseArray.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n+ 2 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n1#1,255:1\n243#2:256\n256#2,6:257\n248#2,14:263\n267#2,8:277\n267#2,8:285\n278#2,9:293\n291#2,5:302\n299#2,8:307\n315#2,9:315\n349#2,12:324\n328#2,18:336\n363#2,26:354\n392#2,5:380\n400#2,5:385\n409#2,2:390\n328#2,18:392\n412#2:410\n416#2:411\n420#2,6:412\n328#2,18:418\n427#2:436\n432#2,6:437\n328#2,18:443\n441#2:461\n446#2,6:462\n328#2,18:468\n453#2,2:486\n458#2,2:488\n328#2,18:490\n461#2:508\n466#2,2:509\n328#2,18:511\n469#2,6:529\n479#2:535\n484#2:536\n489#2,8:537\n500#2,6:545\n328#2,18:551\n507#2,10:569\n520#2,21:579\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n*L\n93#1:256\n93#1:257,6\n100#1:263,14\n106#1:277,8\n111#1:285,8\n120#1:293,9\n125#1:302,5\n134#1:307,8\n145#1:315,9\n151#1:324,12\n151#1:336,18\n151#1:354,26\n157#1:380,5\n168#1:385,5\n173#1:390,2\n173#1:392,18\n173#1:410\n180#1:411\n192#1:412,6\n192#1:418,18\n192#1:436\n204#1:437,6\n204#1:443,18\n204#1:461\n212#1:462,6\n212#1:468,18\n212#1:486,2\n219#1:488,2\n219#1:490,18\n219#1:508\n228#1:509,2\n228#1:511,18\n228#1:529,6\n231#1:535\n234#1:536\n239#1:537,8\n245#1:545,6\n245#1:551,18\n245#1:569,10\n253#1:579,21\n*E\n"})
public class q89<E> implements Cloneable {

    @cb8
    public /* synthetic */ boolean a;

    @cb8
    public /* synthetic */ long[] b;

    @cb8
    public /* synthetic */ Object[] c;

    @cb8
    public /* synthetic */ int d;

    @gb8
    public q89() {
        this(0, 1, null);
    }

    public void append(long j, E e) {
        int i = this.d;
        if (i != 0 && j <= this.b[i - 1]) {
            put(j, e);
            return;
        }
        if (this.a) {
            long[] jArr = this.b;
            if (i >= jArr.length) {
                Object[] objArr = this.c;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj = objArr[i3];
                    if (obj != s89.a) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                this.a = false;
                this.d = i2;
            }
        }
        int i4 = this.d;
        if (i4 >= this.b.length) {
            int iIdealLongArraySize = bv2.idealLongArraySize(i4 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.b, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        this.b[i4] = j;
        this.c[i4] = e;
        this.d = i4 + 1;
    }

    public void clear() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    public boolean containsKey(long j) {
        return indexOfKey(j) >= 0;
    }

    public boolean containsValue(E e) {
        return indexOfValue(e) >= 0;
    }

    @qz3(message = "Alias for `remove(key)`.", replaceWith = @bkd(expression = "remove(key)", imports = {}))
    public void delete(long j) {
        int iBinarySearch = bv2.binarySearch(this.b, this.d, j);
        if (iBinarySearch < 0 || this.c[iBinarySearch] == s89.a) {
            return;
        }
        this.c[iBinarySearch] = s89.a;
        this.a = true;
    }

    @k1b
    public E get(long j) {
        int iBinarySearch = bv2.binarySearch(this.b, this.d, j);
        if (iBinarySearch < 0 || this.c[iBinarySearch] == s89.a) {
            return null;
        }
        return (E) this.c[iBinarySearch];
    }

    public int indexOfKey(long j) {
        if (this.a) {
            int i = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != s89.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.a = false;
            this.d = i2;
        }
        return bv2.binarySearch(this.b, this.d, j);
    }

    public int indexOfValue(E e) {
        if (this.a) {
            int i = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != s89.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.a = false;
            this.d = i2;
        }
        int i4 = this.d;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.c[i5] == e) {
                return i5;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public long keyAt(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != s89.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return this.b[i];
    }

    public void put(long j, E e) {
        int iBinarySearch = bv2.binarySearch(this.b, this.d, j);
        if (iBinarySearch >= 0) {
            this.c[iBinarySearch] = e;
            return;
        }
        int i = ~iBinarySearch;
        if (i < this.d && this.c[i] == s89.a) {
            this.b[i] = j;
            this.c[i] = e;
            return;
        }
        if (this.a) {
            int i2 = this.d;
            long[] jArr = this.b;
            if (i2 >= jArr.length) {
                Object[] objArr = this.c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != s89.a) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.a = false;
                this.d = i3;
                i = ~bv2.binarySearch(this.b, i3, j);
            }
        }
        int i5 = this.d;
        if (i5 >= this.b.length) {
            int iIdealLongArraySize = bv2.idealLongArraySize(i5 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.b, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, iIdealLongArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        int i6 = this.d;
        if (i6 - i != 0) {
            long[] jArr2 = this.b;
            int i7 = i + 1;
            q70.copyInto(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = this.c;
            q70.copyInto(objArr2, objArr2, i7, i, this.d);
        }
        this.b[i] = j;
        this.c[i] = e;
        this.d++;
    }

    public void putAll(@dza q89<? extends E> q89Var) {
        t08.checkNotNullParameter(q89Var, "other");
        int size = q89Var.size();
        for (int i = 0; i < size; i++) {
            put(q89Var.keyAt(i), q89Var.valueAt(i));
        }
    }

    @k1b
    public E putIfAbsent(long j, E e) {
        E e2 = get(j);
        if (e2 == null) {
            put(j, e);
        }
        return e2;
    }

    public void remove(long j) {
        int iBinarySearch = bv2.binarySearch(this.b, this.d, j);
        if (iBinarySearch < 0 || this.c[iBinarySearch] == s89.a) {
            return;
        }
        this.c[iBinarySearch] = s89.a;
        this.a = true;
    }

    public void removeAt(int i) {
        if (this.c[i] != s89.a) {
            this.c[i] = s89.a;
            this.a = true;
        }
    }

    @k1b
    public E replace(long j, E e) {
        int iIndexOfKey = indexOfKey(j);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.c;
        E e2 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e;
        return e2;
    }

    public void setValueAt(int i, E e) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != s89.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        this.c[i] = e;
    }

    public int size() {
        if (this.a) {
            int i = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != s89.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.a = false;
            this.d = i2;
        }
        return this.d;
    }

    @dza
    public String toString() {
        if (size() <= 0) {
            return eca.c;
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(keyAt(i2));
            sb.append('=');
            E eValueAt = valueAt(i2);
            if (eValueAt != sb) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public E valueAt(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i).toString());
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != s89.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return (E) this.c[i];
    }

    @gb8
    public q89(int i) {
        if (i == 0) {
            this.b = bv2.b;
            this.c = bv2.c;
        } else {
            int iIdealLongArraySize = bv2.idealLongArraySize(i);
            this.b = new long[iIdealLongArraySize];
            this.c = new Object[iIdealLongArraySize];
        }
    }

    @dza
    public q89<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        t08.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        q89<E> q89Var = (q89) objClone;
        q89Var.b = (long[]) this.b.clone();
        q89Var.c = (Object[]) this.c.clone();
        return q89Var;
    }

    public E get(long j, E e) {
        int iBinarySearch = bv2.binarySearch(this.b, this.d, j);
        return (iBinarySearch < 0 || this.c[iBinarySearch] == s89.a) ? e : (E) this.c[iBinarySearch];
    }

    public boolean replace(long j, E e, E e2) {
        int iIndexOfKey = indexOfKey(j);
        if (iIndexOfKey < 0 || !t08.areEqual(this.c[iIndexOfKey], e)) {
            return false;
        }
        this.c[iIndexOfKey] = e2;
        return true;
    }

    public boolean remove(long j, E e) {
        int iIndexOfKey = indexOfKey(j);
        if (iIndexOfKey < 0 || !t08.areEqual(e, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public /* synthetic */ q89(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
