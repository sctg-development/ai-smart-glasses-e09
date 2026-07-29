package com.google.android.gms.internal.p002firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaib {

    @l1b
    private String zza;

    @l1b
    private String zzb;

    @l1b
    private String zzc;

    @l1b
    private String zzd;

    @l1b
    private String zze;

    @l1b
    private String zzf;

    @l1b
    private String zzg;

    public zzaib() {
    }

    @l1b
    public final Uri zza() {
        if (TextUtils.isEmpty(this.zzc)) {
            return null;
        }
        return Uri.parse(this.zzc);
    }

    @l1b
    public final String zzb() {
        return this.zzb;
    }

    @l1b
    public final String zzc() {
        return this.zzg;
    }

    @l1b
    public final String zzd() {
        return this.zza;
    }

    @l1b
    public final String zze() {
        return this.zzf;
    }

    @l1b
    public final String zzf() {
        return this.zzd;
    }

    @l1b
    public final String zzg() {
        return this.zze;
    }

    public zzaib(@l1b String str, @l1b String str2, @l1b String str3, @l1b String str4, @l1b String str5, @l1b String str6, @l1b String str7) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = null;
        this.zzf = str6;
        this.zzg = str7;
    }

    public final void zza(String str) {
        this.zze = str;
    }
}
