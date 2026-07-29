package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.uy2;
import defpackage.w08;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
final class zzcw extends xy2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(zzdc zzdcVar, uy2 uy2Var) {
        super(uy2Var);
        this.zzb = zzdcVar;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo1052execute0E7RQCE = this.zzb.mo1052execute0E7RQCE(null, 0L, this);
        return objMo1052execute0E7RQCE == w08.getCOROUTINE_SUSPENDED() ? objMo1052execute0E7RQCE : lpd.m3124boximpl(objMo1052execute0E7RQCE);
    }
}
