package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class q1i {
    public static a59 a = a59.VERBOSE;

    public static int a(String str, String str2) {
        if (a.getValue() > a59.DEBUG.getValue()) {
            return 0;
        }
        return Log.d("AEE_" + str, str2);
    }

    public static int b(String str, String str2) {
        if (a.getValue() > a59.ERROR.getValue()) {
            return 0;
        }
        return Log.e("AEE_" + str, str2);
    }

    public static int c(String str, String str2) {
        if (a.getValue() > a59.INFO.getValue()) {
            return 0;
        }
        return Log.i("AEE_" + str, str2);
    }

    public static int d(String str, String str2) {
        if (a != a59.VERBOSE) {
            return 0;
        }
        return Log.v("AEE_" + str, str2);
    }

    public static int e(String str, String str2) {
        if (a.getValue() > a59.WARN.getValue()) {
            return 0;
        }
        return Log.w("AEE_" + str, str2);
    }

    public static int f(String str, String str2) {
        if (a.getValue() > a59.ERROR.getValue()) {
            return 0;
        }
        return Log.wtf("AEE_" + str, str2);
    }

    public static void a(a59 a59Var) {
        a = a59Var;
    }
}
