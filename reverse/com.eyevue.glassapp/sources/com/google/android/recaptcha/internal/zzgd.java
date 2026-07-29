package com.google.android.recaptcha.internal;

import defpackage.dza;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgd {
    public zzbn zza;

    @dza
    private final zzgf zzb;
    private int zzd;

    @dza
    private final zzge zze;

    @dza
    private final zzfw zzg;

    @dza
    private final zzcg zzh;

    @dza
    private String zzc = "recaptcha.m.Main.rge";

    @dza
    private final zzbn zzf = new zzbn();

    public zzgd(@dza zzgf zzgfVar) {
        this.zzb = zzgfVar;
        this.zze = zzgfVar.zza();
        this.zzg = zzgfVar.zzd();
        this.zzh = zzgfVar.zzc();
    }

    public final int zza() {
        return this.zzd;
    }

    @dza
    public final zzbn zzb() {
        return this.zzf;
    }

    @dza
    public final zzge zzc() {
        return this.zze;
    }

    @dza
    public final String zzd() {
        return this.zzc;
    }

    public final void zze() {
        this.zzb.zzb();
    }

    public final void zzf(@dza String str) {
        this.zzc = str;
    }

    public final void zzg(int i) {
        this.zzd = i;
    }

    @dza
    public final zzcg zzh() {
        return this.zzh;
    }

    @dza
    public final zzfw zzi() {
        return this.zzg;
    }
}
