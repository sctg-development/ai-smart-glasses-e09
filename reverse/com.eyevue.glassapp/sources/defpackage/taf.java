package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n1#1,273:1\n275#2,9:274\n288#2,5:283\n296#2,5:288\n304#2,8:293\n320#2,9:301\n353#2,40:310\n396#2,2:350\n353#2,47:352\n403#2,3:399\n353#2,40:402\n407#2:442\n412#2,4:443\n419#2:447\n423#2,4:448\n431#2,8:452\n443#2,5:460\n451#2,4:465\n459#2,9:469\n472#2:478\n477#2:479\n459#2,9:480\n482#2,8:489\n493#2,17:497\n513#2,21:514\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n130#1:274,9\n135#1:283,5\n144#1:288,5\n152#1:293,8\n163#1:301,9\n169#1:310,40\n176#1:350,2\n176#1:352,47\n186#1:399,3\n186#1:402,40\n186#1:442\n191#1:443,4\n205#1:447\n212#1:448,4\n218#1:452,8\n224#1:460,5\n234#1:465,4\n246#1:469,9\n249#1:478\n252#1:479\n252#1:480,9\n257#1:489,8\n263#1:497,17\n271#1:514,21\n*E\n"})
public class taf<E> implements Cloneable {

    @cb8
    public /* synthetic */ boolean a;

    @cb8
    public /* synthetic */ int[] b;

    @cb8
    public /* synthetic */ Object[] c;

    @cb8
    public /* synthetic */ int d;

    @gb8
    public taf() {
        this(0, 1, null);
    }

    public void append(int i, E e) {
        int i2 = this.d;
        if (i2 != 0 && i <= this.b[i2 - 1]) {
            put(i, e);
            return;
        }
        if (this.a && i2 >= this.b.length) {
            uaf.gc(this);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.b, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        this.b[i3] = i;
        this.c[i3] = e;
        this.d = i3 + 1;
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

    public boolean containsKey(int i) {
        return indexOfKey(i) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public boolean containsValue(E e) {
        if (this.a) {
            uaf.gc(this);
        }
        int i = this.d;
        int i2 = 0;
        while (i2 < i) {
            if (this.c[i2] == e) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    @qz3(message = "Alias for remove(int).", replaceWith = @bkd(expression = "remove(key)", imports = {}))
    public void delete(int i) {
        remove(i);
    }

    @k1b
    public E get(int i) {
        return (E) uaf.commonGet(this, i);
    }

    @fb8(name = "getIsEmpty")
    public final boolean getIsEmpty() {
        return isEmpty();
    }

    public int indexOfKey(int i) {
        if (this.a) {
            uaf.gc(this);
        }
        return bv2.binarySearch(this.b, this.d, i);
    }

    public int indexOfValue(E e) {
        if (this.a) {
            uaf.gc(this);
        }
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.c[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public int keyAt(int i) {
        if (this.a) {
            uaf.gc(this);
        }
        return this.b[i];
    }

    public void put(int i, E e) {
        int iBinarySearch = bv2.binarySearch(this.b, this.d, i);
        if (iBinarySearch >= 0) {
            this.c[iBinarySearch] = e;
            return;
        }
        int i2 = ~iBinarySearch;
        if (i2 < this.d && this.c[i2] == uaf.a) {
            this.b[i2] = i;
            this.c[i2] = e;
            return;
        }
        if (this.a && this.d >= this.b.length) {
            uaf.gc(this);
            i2 = ~bv2.binarySearch(this.b, this.d, i);
        }
        int i3 = this.d;
        if (i3 >= this.b.length) {
            int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.b, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        int i4 = this.d;
        if (i4 - i2 != 0) {
            int[] iArr = this.b;
            int i5 = i2 + 1;
            q70.copyInto(iArr, iArr, i5, i2, i4);
            Object[] objArr = this.c;
            q70.copyInto(objArr, objArr, i5, i2, this.d);
        }
        this.b[i2] = i;
        this.c[i2] = e;
        this.d++;
    }

    public void putAll(@dza taf<? extends E> tafVar) {
        t08.checkNotNullParameter(tafVar, "other");
        int size = tafVar.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = tafVar.keyAt(i);
            E eValueAt = tafVar.valueAt(i);
            int iBinarySearch = bv2.binarySearch(this.b, this.d, iKeyAt);
            if (iBinarySearch >= 0) {
                this.c[iBinarySearch] = eValueAt;
            } else {
                int i2 = ~iBinarySearch;
                if (i2 >= this.d || this.c[i2] != uaf.a) {
                    if (this.a && this.d >= this.b.length) {
                        uaf.gc(this);
                        i2 = ~bv2.binarySearch(this.b, this.d, iKeyAt);
                    }
                    int i3 = this.d;
                    if (i3 >= this.b.length) {
                        int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.b, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                        this.b = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.c, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        this.c = objArrCopyOf;
                    }
                    int i4 = this.d;
                    if (i4 - i2 != 0) {
                        int[] iArr = this.b;
                        int i5 = i2 + 1;
                        q70.copyInto(iArr, iArr, i5, i2, i4);
                        Object[] objArr = this.c;
                        q70.copyInto(objArr, objArr, i5, i2, this.d);
                    }
                    this.b[i2] = iKeyAt;
                    this.c[i2] = eValueAt;
                    this.d++;
                } else {
                    this.b[i2] = iKeyAt;
                    this.c[i2] = eValueAt;
                }
            }
        }
    }

    @k1b
    public E putIfAbsent(int i, E e) {
        E e2 = (E) uaf.commonGet(this, i);
        if (e2 == null) {
            int iBinarySearch = bv2.binarySearch(this.b, this.d, i);
            if (iBinarySearch >= 0) {
                this.c[iBinarySearch] = e;
            } else {
                int i2 = ~iBinarySearch;
                if (i2 >= this.d || this.c[i2] != uaf.a) {
                    if (this.a && this.d >= this.b.length) {
                        uaf.gc(this);
                        i2 = ~bv2.binarySearch(this.b, this.d, i);
                    }
                    int i3 = this.d;
                    if (i3 >= this.b.length) {
                        int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.b, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                        this.b = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.c, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        this.c = objArrCopyOf;
                    }
                    int i4 = this.d;
                    if (i4 - i2 != 0) {
                        int[] iArr = this.b;
                        int i5 = i2 + 1;
                        q70.copyInto(iArr, iArr, i5, i2, i4);
                        Object[] objArr = this.c;
                        q70.copyInto(objArr, objArr, i5, i2, this.d);
                    }
                    this.b[i2] = i;
                    this.c[i2] = e;
                    this.d++;
                } else {
                    this.b[i2] = i;
                    this.c[i2] = e;
                }
            }
        }
        return e2;
    }

    public void remove(int i) {
        uaf.commonRemove(this, i);
    }

    public void removeAt(int i) {
        if (this.c[i] != uaf.a) {
            this.c[i] = uaf.a;
            this.a = true;
        }
    }

    public void removeAtRange(int i, int i2) {
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            removeAt(i);
            i++;
        }
    }

    @k1b
    public E replace(int i, E e) {
        int iIndexOfKey = indexOfKey(i);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.c;
        E e2 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e;
        return e2;
    }

    public void setValueAt(int i, E e) {
        if (this.a) {
            uaf.gc(this);
        }
        this.c[i] = e;
    }

    public int size() {
        if (this.a) {
            uaf.gc(this);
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
            if (eValueAt != this) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public E valueAt(int i) {
        if (this.a) {
            uaf.gc(this);
        }
        return (E) this.c[i];
    }

    @gb8
    public taf(int i) {
        if (i == 0) {
            this.b = bv2.a;
            this.c = bv2.c;
        } else {
            int iIdealIntArraySize = bv2.idealIntArraySize(i);
            this.b = new int[iIdealIntArraySize];
            this.c = new Object[iIdealIntArraySize];
        }
    }

    @dza
    public taf<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        t08.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        taf<E> tafVar = (taf) objClone;
        tafVar.b = (int[]) this.b.clone();
        tafVar.c = (Object[]) this.c.clone();
        return tafVar;
    }

    public E get(int i, E e) {
        return (E) uaf.commonGet(this, i, e);
    }

    public boolean remove(int i, @k1b Object obj) {
        int iIndexOfKey = indexOfKey(i);
        if (iIndexOfKey < 0 || !t08.areEqual(obj, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public boolean replace(int i, E e, E e2) {
        int iIndexOfKey = indexOfKey(i);
        if (iIndexOfKey < 0 || !t08.areEqual(this.c[iIndexOfKey], e)) {
            return false;
        }
        this.c[iIndexOfKey] = e2;
        return true;
    }

    public /* synthetic */ taf(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
