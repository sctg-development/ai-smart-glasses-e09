package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class rr8 {
    public static final String a = "pl_droidsonroids_gif";

    @nrf({"StaticFieldLeak"})
    public static Context b;

    private rr8() {
    }

    public static void a() {
        try {
            System.loadLibrary(a);
        } catch (UnsatisfiedLinkError unused) {
            h8d.loadLibrary(getContext(), a);
        }
    }

    private static Context getContext() {
        if (b == null) {
            try {
                b = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Exception e) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e);
            }
        }
        return b;
    }

    public static void initialize(@kya Context context) {
        b = context.getApplicationContext();
    }
}
