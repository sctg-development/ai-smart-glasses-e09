package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class r1i {
    public static Locale a = Locale.CHINA;

    public static String a(int i) {
        String[] strArr = l2i.a;
        if (a.equals(Locale.US)) {
            strArr = p2i.a;
        } else if (a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = v2i.a;
        }
        return (i <= 0 || i >= strArr.length) ? b(1) : strArr[i];
    }

    public static String b(int i) {
        String[] strArr = l2i.b;
        if (a.equals(Locale.US)) {
            strArr = p2i.b;
        } else if (a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = v2i.b;
        }
        return (i < 0 || i >= strArr.length) ? "" : strArr[i];
    }
}
