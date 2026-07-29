package com.google.android.recaptcha;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.uy2;
import defpackage.w08;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
public final class Recaptcha$getClient$1 extends xy2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recaptcha$getClient$1(Recaptcha recaptcha, uy2 uy2Var) {
        super(uy2Var);
        this.zzb = recaptcha;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objM1051getClientBWLJW6A = this.zzb.m1051getClientBWLJW6A(null, null, 0L, this);
        return objM1051getClientBWLJW6A == w08.getCOROUTINE_SUSPENDED() ? objM1051getClientBWLJW6A : lpd.m3124boximpl(objM1051getClientBWLJW6A);
    }
}
