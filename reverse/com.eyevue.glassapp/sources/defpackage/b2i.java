package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class b2i {
    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }
}
