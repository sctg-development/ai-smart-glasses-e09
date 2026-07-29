package defpackage;

import com.blankj.utilcode.util.f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 pz2, still in use, count: 1, list:
  (r0v0 pz2) from 0x009c: FILLED_NEW_ARRAY (r0v0 pz2), (r1v1 pz2), (r3v3 pz2), (r12v1 pz2), (r13v1 pz2) A[WRAPPED] elemType: pz2
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes7.dex */
public final class pz2 {
    GENERAL("bBhHsS", null),
    CHAR("cC", Character.class, Byte.class, Short.class, Integer.class),
    INT("doxX", Byte.class, Short.class, Integer.class, Long.class, BigInteger.class),
    FLOAT("eEfgGaA", Float.class, Double.class, BigDecimal.class),
    TIME("tT", Long.class, Calendar.class, Date.class),
    CHAR_AND_INT(null, Byte.class, Short.class, Integer.class),
    INT_AND_TIME(null, Long.class),
    NULL(null, new Class[0]),
    UNUSED(null, null);

    public static final pz2[] M;
    public static final pz2[] N;
    public static final pz2[] Q;
    public final Class<?>[] a;
    public final String b;

    static {
        pz2 pz2Var = CHAR;
        pz2 pz2Var2 = INT;
        pz2 pz2Var3 = FLOAT;
        pz2 pz2Var4 = TIME;
        pz2 pz2Var5 = CHAR_AND_INT;
        pz2 pz2Var6 = INT_AND_TIME;
        pz2 pz2Var7 = NULL;
        M = new pz2[]{pz2Var, pz2Var, pz2Var2, pz2Var3, pz2Var4};
        N = new pz2[]{pz2Var, pz2Var2, pz2Var3, pz2Var4, pz2Var5, pz2Var6, pz2Var7};
        Q = new pz2[]{pz2Var7, pz2Var5, pz2Var6, pz2Var, pz2Var2, pz2Var3, pz2Var4};
    }

    private pz2(String str, Class... clsArr) {
        super(str, i);
        this.b = str;
        if (clsArr == null) {
            this.a = clsArr;
            return;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(cls);
            Class<? extends Object> clsUnwrapPrimitive = unwrapPrimitive(cls);
            if (clsUnwrapPrimitive != null) {
                arrayList.add(clsUnwrapPrimitive);
            }
        }
        this.a = (Class[]) arrayList.toArray(new Class[0]);
    }

    private static <E> Set<E> arrayToSet(E[] eArr) {
        return new HashSet(Arrays.asList(eArr));
    }

    public static pz2 fromConversionChar(char c) {
        for (pz2 pz2Var : M) {
            if (pz2Var.b.contains(String.valueOf(c))) {
                return pz2Var;
            }
        }
        throw new IllegalArgumentException("Bad conversion character " + c);
    }

    public static pz2 intersect(pz2 pz2Var, pz2 pz2Var2) {
        pz2 pz2Var3 = UNUSED;
        if (pz2Var == pz2Var3) {
            return pz2Var2;
        }
        if (pz2Var2 == pz2Var3) {
            return pz2Var;
        }
        pz2 pz2Var4 = GENERAL;
        if (pz2Var == pz2Var4) {
            return pz2Var2;
        }
        if (pz2Var2 == pz2Var4) {
            return pz2Var;
        }
        Set setArrayToSet = arrayToSet(pz2Var.a);
        setArrayToSet.retainAll(arrayToSet(pz2Var2.a));
        for (pz2 pz2Var5 : N) {
            if (arrayToSet(pz2Var5.a).equals(setArrayToSet)) {
                return pz2Var5;
            }
        }
        throw new RuntimeException();
    }

    public static boolean isSubsetOf(pz2 pz2Var, pz2 pz2Var2) {
        return intersect(pz2Var, pz2Var2) == pz2Var;
    }

    public static pz2 union(pz2 pz2Var, pz2 pz2Var2) {
        pz2 pz2Var3 = UNUSED;
        if (pz2Var == pz2Var3 || pz2Var2 == pz2Var3 || pz2Var == (pz2Var3 = GENERAL) || pz2Var2 == pz2Var3) {
            return pz2Var3;
        }
        pz2 pz2Var4 = CHAR_AND_INT;
        if ((pz2Var == pz2Var4 && pz2Var2 == INT_AND_TIME) || (pz2Var == INT_AND_TIME && pz2Var2 == pz2Var4)) {
            return INT;
        }
        Set setArrayToSet = arrayToSet(pz2Var.a);
        setArrayToSet.addAll(arrayToSet(pz2Var2.a));
        for (pz2 pz2Var5 : Q) {
            if (arrayToSet(pz2Var5.a).equals(setArrayToSet)) {
                return pz2Var5;
            }
        }
        return GENERAL;
    }

    private static Class<? extends Object> unwrapPrimitive(Class<?> cls) {
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        return null;
    }

    public static pz2 valueOf(String str) {
        return (pz2) Enum.valueOf(pz2.class, str);
    }

    public static pz2[] values() {
        return (pz2[]) X.clone();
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
    @r1d
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name());
        sb.append(" conversion category");
        Class<?>[] clsArr = this.a;
        if (clsArr == null || clsArr.length == 0) {
            return sb.toString();
        }
        StringJoiner stringJoiner = new StringJoiner(", ", "(one of: ", wja.d);
        for (Class<?> cls : this.a) {
            stringJoiner.add(cls.getSimpleName());
        }
        sb.append(f.z);
        sb.append(stringJoiner);
        return sb.toString();
    }
}
