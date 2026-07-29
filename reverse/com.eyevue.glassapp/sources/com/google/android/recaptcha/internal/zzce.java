package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzce extends Exception {

    @k1b
    private final Throwable zza;

    @dza
    private final zztd zzb;

    @dza
    private final int zzc;

    @dza
    private final int zzd;

    public zzce(@dza int i, @dza int i2, @k1b Throwable th) {
        this.zzc = i;
        this.zzd = i2;
        this.zza = th;
        zztd zztdVarZzf = zzte.zzf();
        zztdVarZzf.zzq(i2);
        zztdVarZzf.zzr(i);
        this.zzb = zztdVarZzf;
    }

    @Override // java.lang.Throwable
    @k1b
    public final Throwable getCause() {
        return this.zza;
    }

    @dza
    public final zztd zza() {
        return this.zzb;
    }

    @dza
    public final int zzb() {
        return this.zzd;
    }
}
