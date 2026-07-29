package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class esg {
    public static final int a = 32;
    public static final int b = 5;
    public static final int c = 31;
    public static final int d = 2;
    public static final int e = 30;

    public static final int indexSegment(int i, int i2) {
        return (i >> i2) & 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> Object[] insertEntryAtIndex(Object[] objArr, int i, K k, V v) {
        Object[] objArr2 = new Object[objArr.length + 2];
        q70.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        q70.copyInto(objArr, objArr2, i + 2, i, objArr.length);
        objArr2[i] = k;
        objArr2[i + 1] = v;
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] removeEntryAtIndex(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 2];
        q70.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        q70.copyInto(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] removeNodeAtIndex(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 1];
        q70.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        q70.copyInto(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] replaceEntryWithNode(Object[] objArr, int i, int i2, xrg<?, ?> xrgVar) {
        Object[] objArr2 = new Object[objArr.length - 1];
        q70.copyInto$default(objArr, objArr2, 0, 0, i, 6, (Object) null);
        q70.copyInto(objArr, objArr2, i, i + 2, i2);
        objArr2[i2 - 2] = xrgVar;
        q70.copyInto(objArr, objArr2, i2 - 1, i2, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> Object[] replaceNodeWithEntry(Object[] objArr, int i, int i2, K k, V v) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        q70.copyInto(objArrCopyOf, objArrCopyOf, i + 2, i + 1, objArr.length);
        q70.copyInto(objArrCopyOf, objArrCopyOf, i2 + 2, i2, i);
        objArrCopyOf[i2] = k;
        objArrCopyOf[i2 + 1] = v;
        return objArrCopyOf;
    }
}
