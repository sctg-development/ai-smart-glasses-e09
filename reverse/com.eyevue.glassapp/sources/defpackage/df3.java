package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
public class df3 {
    public static final String i = "firebase_crashlytics_collection_enabled";
    public final SharedPreferences a;
    public final jl5 b;
    public final Object c;
    public TaskCompletionSource<Void> d;
    public boolean e;
    public boolean f;

    @l1b
    public Boolean g;
    public final TaskCompletionSource<Void> h;

    public df3(jl5 jl5Var) {
        Object obj = new Object();
        this.c = obj;
        this.d = new TaskCompletionSource<>();
        this.e = false;
        this.f = false;
        this.h = new TaskCompletionSource<>();
        Context applicationContext = jl5Var.getApplicationContext();
        this.b = jl5Var;
        this.a = pc2.getSharedPrefs(applicationContext);
        Boolean dataCollectionValueFromSharedPreferences = getDataCollectionValueFromSharedPreferences();
        this.g = dataCollectionValueFromSharedPreferences == null ? getDataCollectionValueFromManifest(applicationContext) : dataCollectionValueFromSharedPreferences;
        synchronized (obj) {
            try {
                if (isAutomaticDataCollectionEnabled()) {
                    this.d.trySetResult(null);
                    this.e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l1b
    private Boolean getDataCollectionValueFromManifest(Context context) {
        Boolean crashlyticsDataCollectionEnabledFromManifest = readCrashlyticsDataCollectionEnabledFromManifest(context);
        if (crashlyticsDataCollectionEnabledFromManifest == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(crashlyticsDataCollectionEnabledFromManifest));
    }

    @l1b
    private Boolean getDataCollectionValueFromSharedPreferences() {
        if (!this.a.contains(i)) {
            return null;
        }
        this.f = false;
        return Boolean.valueOf(this.a.getBoolean(i, true));
    }

    private boolean isFirebaseDataCollectionDefaultEnabled() {
        try {
            return this.b.isDataCollectionDefaultEnabled();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    private void logDataCollectionState(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        w59.getLogger().d(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    @l1b
    private static Boolean readCrashlyticsDataCollectionEnabledFromManifest(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(i)) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean(i));
        } catch (PackageManager.NameNotFoundException e) {
            w59.getLogger().e("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    @nrf({"ApplySharedPref"})
    private static void storeDataCollectionValueInSharedPreferences(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean(i, bool.booleanValue());
        } else {
            editorEdit.remove(i);
        }
        editorEdit.apply();
    }

    public void grantDataCollectionPermission(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.h.trySetResult(null);
    }

    public synchronized boolean isAutomaticDataCollectionEnabled() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.g;
            zBooleanValue = bool != null ? bool.booleanValue() : isFirebaseDataCollectionDefaultEnabled();
            logDataCollectionState(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public synchronized void setCrashlyticsDataCollectionEnabled(@l1b Boolean bool) {
        if (bool != null) {
            try {
                this.f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = bool != null ? bool : getDataCollectionValueFromManifest(this.b.getApplicationContext());
        storeDataCollectionValueInSharedPreferences(this.a, bool);
        synchronized (this.c) {
            try {
                if (isAutomaticDataCollectionEnabled()) {
                    if (!this.e) {
                        this.d.trySetResult(null);
                        this.e = true;
                    }
                } else if (this.e) {
                    this.d = new TaskCompletionSource<>();
                    this.e = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Task<Void> waitForAutomaticDataCollectionEnabled() {
        Task<Void> task;
        synchronized (this.c) {
            task = this.d.getTask();
        }
        return task;
    }

    public Task<Void> waitForDataCollectionPermission() {
        return n43.race(this.h.getTask(), waitForAutomaticDataCollectionEnabled());
    }
}
