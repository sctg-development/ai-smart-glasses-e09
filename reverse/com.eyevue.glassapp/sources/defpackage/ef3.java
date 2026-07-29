package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class ef3 {
    public static final String e = "com.google.firebase.common.prefs:";

    @mkh
    public static final String f = "firebase_data_collection_default_enabled";
    public final Context a;
    public final SharedPreferences b;
    public final q1d c;
    public boolean d;

    public ef3(Context context, String str, q1d q1dVar) {
        Context contextDirectBootSafe = directBootSafe(context);
        this.a = contextDirectBootSafe;
        this.b = contextDirectBootSafe.getSharedPreferences(e + str, 0);
        this.c = q1dVar;
        this.d = readAutoDataCollectionEnabled();
    }

    private static Context directBootSafe(Context context) {
        return gx2.createDeviceProtectedStorageContext(context);
    }

    private boolean readAutoDataCollectionEnabled() {
        return this.b.contains(f) ? this.b.getBoolean(f, true) : readManifestDataCollectionEnabled();
    }

    private boolean readManifestDataCollectionEnabled() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(f)) {
                return true;
            }
            return applicationInfo.metaData.getBoolean(f);
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void updateDataCollectionDefaultEnabled(boolean z) {
        if (this.d != z) {
            this.d = z;
            this.c.publish(new ix4<>(ff3.class, new ff3(z)));
        }
    }

    public synchronized boolean isEnabled() {
        return this.d;
    }

    public synchronized void setEnabled(Boolean bool) {
        try {
            if (bool == null) {
                this.b.edit().remove(f).apply();
                updateDataCollectionDefaultEnabled(readManifestDataCollectionEnabled());
            } else {
                boolean zEquals = Boolean.TRUE.equals(bool);
                this.b.edit().putBoolean(f, zEquals).apply();
                updateDataCollectionDefaultEnabled(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
