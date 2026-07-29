package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class n9h {
    public static Context a;
    public static boolean b;

    public static Context getAppContext() {
        Context context = a;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("MyLibrary not initialized. Call initialize() first.");
    }

    public static boolean getProductFlavors() {
        return b;
    }

    public static void initialize(Context context, boolean isGp) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        a = context.getApplicationContext();
        b = isGp;
    }
}
