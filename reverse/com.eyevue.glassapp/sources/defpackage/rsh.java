package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
public final class rsh {
    public static final int a = 8;
    public static final int b = 9;
    public static final int c = 10;

    public static class a {
        private a() {
        }

        public static void a(@kya Window window, boolean z) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | lz0.b.f);
        }
    }

    @smd(28)
    public static class b {
        private b() {
        }

        @la4
        public static <T> T a(Window window, int i) {
            return (T) window.requireViewById(i);
        }
    }

    @smd(30)
    public static class c {
        private c() {
        }

        @la4
        public static void a(@kya Window window, boolean z) {
            window.setDecorFitsSystemWindows(z);
        }
    }

    private rsh() {
    }

    @kya
    public static avh getInsetsController(@kya Window window, @kya View view) {
        return new avh(window, view);
    }

    @kya
    public static <T extends View> T requireViewById(@kya Window window, @me7 int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) b.a(window, i);
        }
        T t = (T) window.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Window");
    }

    public static void setDecorFitsSystemWindows(@kya Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.a(window, z);
        } else {
            a.a(window, z);
        }
    }
}
