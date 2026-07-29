package defpackage;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class b2g {
    public static final int d = -1;
    public static final int e = -2;
    public static final Pattern f = Pattern.compile("\\s+");
    public static final ml7<String> g = ml7.of("auto", "none");
    public static final ml7<String> h = ml7.of(itg.y0, itg.z0, itg.A0);
    public static final ml7<String> i = ml7.of(itg.B0, itg.C0);
    public static final ml7<String> j = ml7.of(itg.e0, itg.d0, itg.f0);
    public final int a;
    public final int b;
    public final int c;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private b2g(int i2, int i3, int i4) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    @l1b
    public static b2g parse(@l1b String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = e80.toLowerCase(str.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return parseWords(ml7.copyOf(TextUtils.split(lowerCase, f)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    private static b2g parseWords(ml7<String> ml7Var) {
        byte b;
        int i2;
        int i3;
        String str;
        int iHashCode;
        String str2 = (String) e48.getFirst(sne.intersection(j, ml7Var), itg.f0);
        int iHashCode2 = str2.hashCode();
        int i4 = 2;
        byte b2 = 0;
        int i5 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals(itg.e0)) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str2.equals(itg.f0)) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str2.equals(itg.d0)) {
            b = 2;
        } else {
            b = -1;
        }
        if (b != 0) {
            i2 = b != 1 ? 1 : -2;
        } else {
            i2 = 2;
        }
        sne.m mVarIntersection = sne.intersection(g, ml7Var);
        if (!mVarIntersection.isEmpty()) {
            String str3 = (String) mVarIntersection.iterator().next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i5 = 0;
            }
            return new b2g(i5, 0, i2);
        }
        sne.m mVarIntersection2 = sne.intersection(i, ml7Var);
        sne.m mVarIntersection3 = sne.intersection(h, ml7Var);
        if (mVarIntersection2.isEmpty() && mVarIntersection3.isEmpty()) {
            return new b2g(-1, 0, i2);
        }
        String str4 = (String) e48.getFirst(mVarIntersection2, itg.B0);
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str4.equals(itg.C0)) {
                i3 = 2;
            }
            str = (String) e48.getFirst(mVarIntersection3, itg.A0);
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 || !str.equals(itg.y0)) {
                        b2 = -1;
                    }
                } else if (str.equals(itg.z0)) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals(itg.A0)) {
                b2 = 2;
            } else {
                b2 = -1;
            }
            if (b2 != 0) {
                if (b2 != 1) {
                    i4 = 1;
                } else {
                    i4 = 3;
                }
            }
            return new b2g(i4, i3, i2);
        }
        str4.equals(itg.B0);
        i3 = 1;
        str = (String) e48.getFirst(mVarIntersection3, itg.A0);
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    b2 = -1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals(itg.z0)) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals(itg.A0)) {
            b2 = 2;
        } else {
            b2 = -1;
        }
        if (b2 != 0) {
            if (b2 != 1) {
                i4 = 1;
            } else {
                i4 = 3;
            }
        }
        return new b2g(i4, i3, i2);
    }
}
