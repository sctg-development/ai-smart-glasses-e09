package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.uy2;
import defpackage.w08;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends xy2 {
    Object zza;
    long zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zze zzd;
    int zze;
    String zzf;
    zzen zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zza(zze zzeVar, uy2 uy2Var) {
        super(uy2Var);
        this.zzd = zzeVar;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) throws zzbd {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        Object objZzc = this.zzd.zzc(null, 0L, this);
        return objZzc == w08.getCOROUTINE_SUSPENDED() ? objZzc : lpd.m3124boximpl(objZzc);
    }
}
