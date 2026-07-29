package com.google.android.gms.common;

import defpackage.i1b;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class PackageVerificationResult {
    private final String zza;
    private final boolean zzb;

    @i1b
    private final String zzc;

    @i1b
    private final Throwable zzd;

    private PackageVerificationResult(String str, int i, boolean z, @i1b String str2, @i1b Throwable th, @i1b com.google.android.gms.common.signatureverification.zza zzaVar) {
        this.zza = str;
        this.zzb = z;
        this.zzc = str2;
        this.zzd = th;
    }

    public static PackageVerificationResult zza(String str, @kya String str2, @i1b Throwable th, @i1b com.google.android.gms.common.signatureverification.zza zzaVar) {
        return new PackageVerificationResult(str, 1, false, str2, th, null);
    }

    public static PackageVerificationResult zzd(String str, int i, @i1b com.google.android.gms.common.signatureverification.zza zzaVar) {
        return new PackageVerificationResult(str, i, true, null, null, null);
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final void zzc() {
        if (this.zzb) {
            return;
        }
        String str = this.zzc;
        Throwable th = this.zzd;
        String strConcat = "PackageVerificationRslt: ".concat(String.valueOf(str));
        if (th == null) {
            throw new SecurityException(strConcat);
        }
        throw new SecurityException(strConcat, th);
    }
}
