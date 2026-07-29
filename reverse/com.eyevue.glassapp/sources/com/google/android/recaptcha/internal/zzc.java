package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.uy2;
import defpackage.w08;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
final class zzc extends xy2 {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zze zzc;
    int zzd;
    zzen zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(zze zzeVar, uy2 uy2Var) {
        super(uy2Var);
        this.zzc = zzeVar;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) throws zzbd {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        Object objZze = this.zzc.zze(0L, null, this);
        return objZze == w08.getCOROUTINE_SUSPENDED() ? objZze : lpd.m3124boximpl(objZze);
    }
}
