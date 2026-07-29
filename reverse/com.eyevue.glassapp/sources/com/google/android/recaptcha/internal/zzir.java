package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.uy2;
import defpackage.w08;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
final class zzir extends xy2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzja zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(zzja zzjaVar, uy2 uy2Var) {
        super(uy2Var);
        this.zzb = zzjaVar;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzh = this.zzb.zzh(null, this);
        return objZzh == w08.getCOROUTINE_SUSPENDED() ? objZzh : lpd.m3124boximpl(objZzh);
    }
}
