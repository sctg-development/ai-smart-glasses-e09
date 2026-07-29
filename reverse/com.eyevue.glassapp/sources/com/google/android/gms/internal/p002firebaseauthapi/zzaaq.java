package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.PhoneMultiFactorInfo;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaaq {
    private PhoneMultiFactorInfo zza;
    private final String zzb;

    @l1b
    private final String zzc;
    private final long zzd;
    private final boolean zze;

    @l1b
    private final String zzf;

    @l1b
    private final String zzg;

    @l1b
    private final String zzh;
    private final boolean zzi;

    public zzaaq(PhoneMultiFactorInfo phoneMultiFactorInfo, String str, @l1b String str2, long j, boolean z, boolean z2, @l1b String str3, @l1b String str4, @l1b String str5, boolean z3) {
        this.zza = phoneMultiFactorInfo;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = j;
        this.zze = z;
        this.zzf = str3;
        this.zzg = str4;
        this.zzh = str5;
        this.zzi = z3;
    }

    public final long zza() {
        return this.zzd;
    }

    public final PhoneMultiFactorInfo zzb() {
        return this.zza;
    }

    @l1b
    public final String zzc() {
        return this.zzh;
    }

    @l1b
    public final String zzd() {
        return this.zzc;
    }

    public final String zze() {
        return this.zzb;
    }

    @l1b
    public final String zzf() {
        return this.zzg;
    }

    @l1b
    public final String zzg() {
        return this.zzf;
    }

    public final boolean zzh() {
        return this.zze;
    }

    public final boolean zzi() {
        return this.zzi;
    }
}
