package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.uy2;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
final class zzad extends xy2 {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzae zzc;
    int zzd;
    zzen zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzad(zzae zzaeVar, uy2 uy2Var) {
        super(uy2Var);
        this.zzc = zzaeVar;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzd(null, this);
    }
}
