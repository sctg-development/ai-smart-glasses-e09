package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class ts7 {
    public static final String b = "";
    public String a;

    private static String loadInstallerPackageName(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    public synchronized String a(Context context) {
        try {
            if (this.a == null) {
                this.a = loadInstallerPackageName(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return "".equals(this.a) ? null : this.a;
    }
}
