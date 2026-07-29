package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes7.dex */
public class u28<T> extends yp0<T> {
    public final Object a;

    public u28(T t) {
        this.a = t;
    }

    private static boolean areArrayElementsEqual(Object obj, Object obj2) {
        for (int i = 0; i < Array.getLength(obj); i++) {
            if (!areEqual(Array.get(obj, i), Array.get(obj2, i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean areArrayLengthsEqual(Object obj, Object obj2) {
        return Array.getLength(obj) == Array.getLength(obj2);
    }

    private static boolean areArraysEqual(Object obj, Object obj2) {
        return areArrayLengthsEqual(obj, obj2) && areArrayElementsEqual(obj, obj2);
    }

    private static boolean areEqual(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 == null || !isArray(obj)) {
            return obj.equals(obj2);
        }
        return isArray(obj2) && areArraysEqual(obj, obj2);
    }

    @kd5
    public static <T> oi9<T> equalTo(T t) {
        return new u28(t);
    }

    private static boolean isArray(Object obj) {
        return obj.getClass().isArray();
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendValue(this.a);
    }

    @Override // defpackage.oi9
    public boolean matches(Object obj) {
        return areEqual(obj, this.a);
    }
}
