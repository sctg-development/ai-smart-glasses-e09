package com.google.android.gms.common.config;

import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public abstract class GservicesValue<T> {
    private static final Object zzc = new Object();

    @kya
    protected final String zza;

    @kya
    protected final Object zzb;

    @l1b
    private Object zzd = null;

    public GservicesValue(@kya String str, @kya Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    @KeepForSdk
    public static boolean isInitialized() {
        synchronized (zzc) {
        }
        return false;
    }

    @kya
    @KeepForSdk
    public static GservicesValue<Float> value(@kya String str, @kya Float f) {
        return new zzd(str, f);
    }

    @kya
    @KeepForSdk
    public final T get() {
        T t;
        T t2 = (T) this.zzd;
        if (t2 != null) {
            return t2;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        Object obj = zzc;
        synchronized (obj) {
        }
        synchronized (obj) {
            try {
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        }
        try {
            t = (T) zza(this.zza);
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Object objZza = zza(this.zza);
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                t = (T) objZza;
            } catch (Throwable th2) {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                throw th2;
            }
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        return t;
    }

    @kya
    @KeepForSdk
    @Deprecated
    public final T getBinderSafe() {
        return get();
    }

    @KeepForSdk
    @mkh
    public void override(@kya T t) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.zzd = t;
        Object obj = zzc;
        synchronized (obj) {
            synchronized (obj) {
            }
        }
    }

    @KeepForSdk
    @mkh
    public void resetOverride() {
        this.zzd = null;
    }

    @kya
    public abstract Object zza(@kya String str);

    @kya
    @KeepForSdk
    public static GservicesValue<Integer> value(@kya String str, @kya Integer num) {
        return new zzc(str, num);
    }

    @kya
    @KeepForSdk
    public static GservicesValue<Long> value(@kya String str, @kya Long l) {
        return new zzb(str, l);
    }

    @kya
    @KeepForSdk
    public static GservicesValue<String> value(@kya String str, @kya String str2) {
        return new zze(str, str2);
    }

    @kya
    @KeepForSdk
    public static GservicesValue<Boolean> value(@kya String str, boolean z) {
        return new zza(str, Boolean.valueOf(z));
    }
}
