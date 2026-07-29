package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaException;
import defpackage.dza;
import defpackage.k1b;
import defpackage.kcg;
import defpackage.of1;
import defpackage.uy2;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcq {

    @k1b
    private static zzcv zza;

    @dza
    public static final zzcv zza(@dza Application application) {
        zzcv zzcvVar = zza;
        if (zzcvVar == null) {
            zzcvVar = new zzcv(application);
        }
        if (zza == null) {
            zza = zzcvVar;
        }
        return zzcvVar;
    }

    @k1b
    public static final Object zzb(@dza Application application, @dza String str, long j, @dza uy2 uy2Var) throws RecaptchaException, ApiException, kcg {
        return zzcv.zzh(zza(application), str, j, null, null, null, uy2Var, 28, null);
    }

    @dza
    public static final Task zzc(@dza Application application, @dza String str, long j) throws RecaptchaException, ApiException, kcg {
        return zzas.zza(of1.async$default(zza(application).zzd().zza(), null, null, new zzco(application, str, j, null), 3, null));
    }

    @k1b
    public static final Object zzd(@dza Application application, @dza String str, @dza uy2 uy2Var) throws RecaptchaException, ApiException {
        zzcv zzcvVarZza = zza(application);
        return zzcv.zzh(zzcvVarZza, str, 0L, null, zzcvVarZza.zzf, zzch.zzb, uy2Var, 2, null);
    }

    @dza
    public static final Task zze(@dza Application application, @dza String str) throws RecaptchaException, ApiException {
        return zzas.zza(of1.async$default(zza(application).zzd().zza(), null, null, new zzcp(application, str, null), 3, null));
    }
}
