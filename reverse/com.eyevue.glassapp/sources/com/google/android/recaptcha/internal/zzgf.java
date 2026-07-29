package com.google.android.recaptcha.internal;

import defpackage.dza;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgf {

    @dza
    private final zzge zza;

    @dza
    private final HashMap zzb;

    @dza
    private final zzfw zzc;

    @dza
    private final zzcg zzd;

    public zzgf(@dza zzfw zzfwVar, @dza zzcg zzcgVar, @dza zzbo zzboVar) {
        this.zzc = zzfwVar;
        this.zzd = zzcgVar;
        zzge zzgeVar = new zzge();
        this.zza = zzgeVar;
        HashMap map = new HashMap();
        this.zzb = map;
        zzgeVar.zzd(173, map);
    }

    @dza
    public final zzge zza() {
        return this.zza;
    }

    public final void zzb() {
        this.zza.zzc();
        this.zza.zzd(173, this.zzb);
    }

    @dza
    public final zzcg zzc() {
        return this.zzd;
    }

    @dza
    public final zzfw zzd() {
        return this.zzc;
    }

    public final void zze(@dza int i, @dza Object obj) {
        this.zzb.put(Integer.valueOf(i - 2), obj);
    }
}
