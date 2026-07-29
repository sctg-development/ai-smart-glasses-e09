package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
@nrf({"AnnotateVersionCheck"})
public final class bw {
    public static final int a = 34;
    public static final int b = 33;
    public static final int c = 32;
    public static final int d = 31;
    public static final int e = 30;
    public static final int f = 29;
    public static final int g = 28;
    public static final int h = 27;
    public static final int i = 26;
    public static final int j = 25;
    public static final int k = 24;
    public static final int l = 23;
    public static final int m = 22;
    public static final int n = 21;
    public static final int o = 19;
    public static final int p = 18;
    public static final int q = 17;
    public static final int r = 16;
    public static final int s = 14;

    public static int a() {
        return Build.VERSION.SDK_INT;
    }

    public static int b(Context context) {
        return context.getApplicationInfo().targetSdkVersion;
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean e() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean f() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public static boolean h() {
        return true;
    }

    public static boolean i() {
        return true;
    }

    public static boolean j() {
        return true;
    }

    public static boolean k() {
        return true;
    }

    public static boolean l() {
        return true;
    }

    public static boolean m() {
        return true;
    }

    public static boolean n() {
        return true;
    }

    public static boolean o() {
        return true;
    }

    public static boolean p() {
        return true;
    }

    public static boolean q() {
        return true;
    }

    public static boolean r() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
