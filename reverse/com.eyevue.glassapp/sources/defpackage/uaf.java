package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSparseArrayCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n1#1,535:1\n244#1,6:536\n244#1,6:542\n353#1,40:548\n353#1,40:588\n459#1,9:628\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n*L\n255#1:536,6\n260#1:542,6\n397#1:548,40\n405#1:588,40\n477#1:628,9\n*E\n"})
public final class uaf {

    @dza
    public static final Object a = new Object();

    public static final <E> void commonAppend(@dza taf<E> tafVar, int i, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int i2 = tafVar.d;
        if (i2 != 0 && i <= tafVar.b[i2 - 1]) {
            tafVar.put(i, e);
            return;
        }
        if (tafVar.a && i2 >= tafVar.b.length) {
            gc(tafVar);
        }
        int i3 = tafVar.d;
        if (i3 >= tafVar.b.length) {
            int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(tafVar.b, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            tafVar.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(tafVar.c, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            tafVar.c = objArrCopyOf;
        }
        tafVar.b[i3] = i;
        tafVar.c[i3] = e;
        tafVar.d = i3 + 1;
    }

    public static final <E> void commonClear(@dza taf<E> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int i = tafVar.d;
        Object[] objArr = tafVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        tafVar.d = 0;
        tafVar.a = false;
    }

    public static final <E> boolean commonContainsKey(@dza taf<E> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return tafVar.indexOfKey(i) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static final <E> boolean commonContainsValue(@dza taf<E> tafVar, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        int i = tafVar.d;
        int i2 = 0;
        while (i2 < i) {
            if (tafVar.c[i2] == e) {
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

    @k1b
    public static final <E> E commonGet(@dza taf<E> tafVar, int i) {
        E e;
        t08.checkNotNullParameter(tafVar, "<this>");
        int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, i);
        if (iBinarySearch < 0 || (e = (E) tafVar.c[iBinarySearch]) == a) {
            return null;
        }
        return e;
    }

    public static final <E> int commonIndexOfKey(@dza taf<E> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        return bv2.binarySearch(tafVar.b, tafVar.d, i);
    }

    public static final <E> int commonIndexOfValue(@dza taf<E> tafVar, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        int i = tafVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (tafVar.c[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@dza taf<E> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        return tafVar.size() == 0;
    }

    public static final <E> int commonKeyAt(@dza taf<E> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        return tafVar.b[i];
    }

    public static final <E> void commonPut(@dza taf<E> tafVar, int i, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, i);
        if (iBinarySearch >= 0) {
            tafVar.c[iBinarySearch] = e;
            return;
        }
        int i2 = ~iBinarySearch;
        if (i2 < tafVar.d && tafVar.c[i2] == a) {
            tafVar.b[i2] = i;
            tafVar.c[i2] = e;
            return;
        }
        if (tafVar.a && tafVar.d >= tafVar.b.length) {
            gc(tafVar);
            i2 = ~bv2.binarySearch(tafVar.b, tafVar.d, i);
        }
        int i3 = tafVar.d;
        if (i3 >= tafVar.b.length) {
            int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
            int[] iArrCopyOf = Arrays.copyOf(tafVar.b, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            tafVar.b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(tafVar.c, iIdealIntArraySize);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            tafVar.c = objArrCopyOf;
        }
        int i4 = tafVar.d;
        if (i4 - i2 != 0) {
            int[] iArr = tafVar.b;
            int i5 = i2 + 1;
            q70.copyInto(iArr, iArr, i5, i2, i4);
            Object[] objArr = tafVar.c;
            q70.copyInto(objArr, objArr, i5, i2, tafVar.d);
        }
        tafVar.b[i2] = i;
        tafVar.c[i2] = e;
        tafVar.d++;
    }

    public static final <E> void commonPutAll(@dza taf<E> tafVar, @dza taf<? extends E> tafVar2) {
        t08.checkNotNullParameter(tafVar, "<this>");
        t08.checkNotNullParameter(tafVar2, "other");
        int size = tafVar2.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = tafVar2.keyAt(i);
            E eValueAt = tafVar2.valueAt(i);
            int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, iKeyAt);
            if (iBinarySearch >= 0) {
                tafVar.c[iBinarySearch] = eValueAt;
            } else {
                int i2 = ~iBinarySearch;
                if (i2 >= tafVar.d || tafVar.c[i2] != a) {
                    if (tafVar.a && tafVar.d >= tafVar.b.length) {
                        gc(tafVar);
                        i2 = ~bv2.binarySearch(tafVar.b, tafVar.d, iKeyAt);
                    }
                    int i3 = tafVar.d;
                    if (i3 >= tafVar.b.length) {
                        int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(tafVar.b, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                        tafVar.b = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(tafVar.c, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        tafVar.c = objArrCopyOf;
                    }
                    int i4 = tafVar.d;
                    if (i4 - i2 != 0) {
                        int[] iArr = tafVar.b;
                        int i5 = i2 + 1;
                        q70.copyInto(iArr, iArr, i5, i2, i4);
                        Object[] objArr = tafVar.c;
                        q70.copyInto(objArr, objArr, i5, i2, tafVar.d);
                    }
                    tafVar.b[i2] = iKeyAt;
                    tafVar.c[i2] = eValueAt;
                    tafVar.d++;
                } else {
                    tafVar.b[i2] = iKeyAt;
                    tafVar.c[i2] = eValueAt;
                }
            }
        }
    }

    @k1b
    public static final <E> E commonPutIfAbsent(@dza taf<E> tafVar, int i, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        E e2 = (E) commonGet(tafVar, i);
        if (e2 == null) {
            int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, i);
            if (iBinarySearch >= 0) {
                tafVar.c[iBinarySearch] = e;
            } else {
                int i2 = ~iBinarySearch;
                if (i2 >= tafVar.d || tafVar.c[i2] != a) {
                    if (tafVar.a && tafVar.d >= tafVar.b.length) {
                        gc(tafVar);
                        i2 = ~bv2.binarySearch(tafVar.b, tafVar.d, i);
                    }
                    int i3 = tafVar.d;
                    if (i3 >= tafVar.b.length) {
                        int iIdealIntArraySize = bv2.idealIntArraySize(i3 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(tafVar.b, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                        tafVar.b = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(tafVar.c, iIdealIntArraySize);
                        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        tafVar.c = objArrCopyOf;
                    }
                    int i4 = tafVar.d;
                    if (i4 - i2 != 0) {
                        int[] iArr = tafVar.b;
                        int i5 = i2 + 1;
                        q70.copyInto(iArr, iArr, i5, i2, i4);
                        Object[] objArr = tafVar.c;
                        q70.copyInto(objArr, objArr, i5, i2, tafVar.d);
                    }
                    tafVar.b[i2] = i;
                    tafVar.c[i2] = e;
                    tafVar.d++;
                } else {
                    tafVar.b[i2] = i;
                    tafVar.c[i2] = e;
                }
            }
        }
        return e2;
    }

    public static final <E> void commonRemove(@dza taf<E> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, i);
        if (iBinarySearch >= 0) {
            Object[] objArr = tafVar.c;
            Object obj = objArr[iBinarySearch];
            Object obj2 = a;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                tafVar.a = true;
            }
        }
    }

    public static final <E> void commonRemoveAt(@dza taf<E> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.c[i] != a) {
            tafVar.c[i] = a;
            tafVar.a = true;
        }
    }

    public static final <E> void commonRemoveAtRange(@dza taf<E> tafVar, int i, int i2) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            tafVar.removeAt(i);
            i++;
        }
    }

    @k1b
    public static final <E> E commonReplace(@dza taf<E> tafVar, int i, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int iIndexOfKey = tafVar.indexOfKey(i);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = tafVar.c;
        E e2 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e;
        return e2;
    }

    public static final <E> void commonSetValueAt(@dza taf<E> tafVar, int i, E e) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        tafVar.c[i] = e;
    }

    public static final <E> int commonSize(@dza taf<E> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        return tafVar.d;
    }

    @dza
    public static final <E> String commonToString(@dza taf<E> tafVar) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.size() <= 0) {
            return eca.c;
        }
        StringBuilder sb = new StringBuilder(tafVar.d * 28);
        sb.append('{');
        int i = tafVar.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(tafVar.keyAt(i2));
            sb.append('=');
            E eValueAt = tafVar.valueAt(i2);
            if (eValueAt != tafVar) {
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

    public static final <E> E commonValueAt(@dza taf<E> tafVar, int i) {
        t08.checkNotNullParameter(tafVar, "<this>");
        if (tafVar.a) {
            gc(tafVar);
        }
        return (E) tafVar.c[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void gc(taf<E> tafVar) {
        int i = tafVar.d;
        int[] iArr = tafVar.b;
        Object[] objArr = tafVar.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        tafVar.a = false;
        tafVar.d = i2;
    }

    private static final <E, T extends E> T internalGet(taf<E> tafVar, int i, T t) {
        T t2;
        int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, i);
        return (iBinarySearch < 0 || (t2 = (T) tafVar.c[iBinarySearch]) == a) ? t : t2;
    }

    public static final <E> E commonGet(@dza taf<E> tafVar, int i, E e) {
        E e2;
        t08.checkNotNullParameter(tafVar, "<this>");
        int iBinarySearch = bv2.binarySearch(tafVar.b, tafVar.d, i);
        return (iBinarySearch < 0 || (e2 = (E) tafVar.c[iBinarySearch]) == a) ? e : e2;
    }

    public static final <E> boolean commonReplace(@dza taf<E> tafVar, int i, E e, E e2) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int iIndexOfKey = tafVar.indexOfKey(i);
        if (iIndexOfKey < 0 || !t08.areEqual(tafVar.c[iIndexOfKey], e)) {
            return false;
        }
        tafVar.c[iIndexOfKey] = e2;
        return true;
    }

    public static final <E> boolean commonRemove(@dza taf<E> tafVar, int i, @k1b Object obj) {
        t08.checkNotNullParameter(tafVar, "<this>");
        int iIndexOfKey = tafVar.indexOfKey(i);
        if (iIndexOfKey < 0 || !t08.areEqual(obj, tafVar.valueAt(iIndexOfKey))) {
            return false;
        }
        tafVar.removeAt(iIndexOfKey);
        return true;
    }
}
