package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class dy2 {
    public static Context a;

    public static Context getAppContext() {
        Context context = a;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("MyLibrary not initialized. Call initialize() first.");
    }

    public static void initialize(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        vdg.init(applicationContext);
    }
}
