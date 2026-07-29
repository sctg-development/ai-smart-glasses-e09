package defpackage;

import androidx.appcompat.widget.a;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

/* JADX INFO: loaded from: classes7.dex */
public enum ic7 {
    UNUSED(null, null),
    GENERAL(null, null),
    DATE(new Class[]{Date.class, Number.class}, new String[]{"date", a.s}),
    NUMBER(new Class[]{Number.class}, new String[]{"number", "choice"});

    public static final ic7[] C;
    public static final ic7[] m;
    public final Class<?>[] a;
    public final String[] b;

    static {
        ic7 ic7Var = DATE;
        ic7 ic7Var2 = NUMBER;
        m = new ic7[]{ic7Var, ic7Var2};
        C = new ic7[]{ic7Var, ic7Var2};
    }

    ic7(Class[] clsArr, String[] strArr) {
        this.a = clsArr;
        this.b = strArr;
    }

    private static <E> Set<E> arrayToSet(E[] eArr) {
        return new HashSet(Arrays.asList(eArr));
    }

    public static ic7 intersect(ic7 ic7Var, ic7 ic7Var2) {
        ic7 ic7Var3 = UNUSED;
        if (ic7Var == ic7Var3) {
            return ic7Var2;
        }
        if (ic7Var2 == ic7Var3) {
            return ic7Var;
        }
        ic7 ic7Var4 = GENERAL;
        if (ic7Var == ic7Var4) {
            return ic7Var2;
        }
        if (ic7Var2 == ic7Var4) {
            return ic7Var;
        }
        Set setArrayToSet = arrayToSet(ic7Var.a);
        setArrayToSet.retainAll(arrayToSet(ic7Var2.a));
        for (ic7 ic7Var5 : C) {
            if (arrayToSet(ic7Var5.a).equals(setArrayToSet)) {
                return ic7Var5;
            }
        }
        throw new RuntimeException();
    }

    public static boolean isSubsetOf(ic7 ic7Var, ic7 ic7Var2) {
        return intersect(ic7Var, ic7Var2) == ic7Var;
    }

    public static ic7 stringToI18nConversionCategory(String str) {
        String lowerCase = str.toLowerCase();
        for (ic7 ic7Var : m) {
            for (String str2 : ic7Var.b) {
                if (str2.equals(lowerCase)) {
                    return ic7Var;
                }
            }
        }
        throw new IllegalArgumentException("Invalid format type " + lowerCase);
    }

    public static ic7 union(ic7 ic7Var, ic7 ic7Var2) {
        ic7 ic7Var3 = UNUSED;
        return (ic7Var == ic7Var3 || ic7Var2 == ic7Var3 || ic7Var == (ic7Var3 = GENERAL) || ic7Var2 == ic7Var3 || ic7Var == (ic7Var3 = DATE) || ic7Var2 == ic7Var3) ? ic7Var3 : NUMBER;
    }

    public boolean isAssignableFrom(Class<?> cls) {
        Class<?>[] clsArr = this.a;
        if (clsArr == null || cls == Void.TYPE) {
            return true;
        }
        for (Class<?> cls2 : clsArr) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = new StringBuilder(name());
        if (this.a == null) {
            sb.append(" conversion category (all types)");
        } else {
            StringJoiner stringJoiner = new StringJoiner(", ", " conversion category (one of: ", wja.d);
            for (Class<?> cls : this.a) {
                stringJoiner.add(cls.getCanonicalName());
            }
            sb.append(stringJoiner);
        }
        return sb.toString();
    }
}
