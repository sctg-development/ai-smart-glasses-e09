package com.google.android.gms.internal.p002firebaseauthapi;

import defpackage.i1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbq {
    private boolean zza;
    private zzbk zzb;

    @i1b
    private final zzcb zzc;
    private zzbp zzd;

    @i1b
    private zzbn zze;

    private zzbq(zzcb zzcbVar) {
        this.zzb = zzbk.zza;
        this.zzd = null;
        this.zze = null;
        this.zzc = zzcbVar;
    }

    public final zzbq zzb() {
        this.zzd = zzbp.zza;
        return this;
    }

    public final zzbq zza() {
        zzbn zzbnVar = this.zze;
        if (zzbnVar != null) {
            zzbnVar.zzb();
        }
        this.zza = true;
        return this;
    }
}
