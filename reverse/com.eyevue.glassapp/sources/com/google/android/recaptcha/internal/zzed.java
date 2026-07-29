package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.dza;
import defpackage.k1b;
import defpackage.uy2;
import defpackage.xy2;

/* JADX INFO: loaded from: classes4.dex */
final class zzed extends xy2 {
    double zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzef zzc;
    int zzd;
    zzef zze;
    String zzf;
    RecaptchaAction zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzed(zzef zzefVar, uy2 uy2Var) {
        super(uy2Var);
        this.zzc = zzefVar;
    }

    @Override // defpackage.wo0
    @k1b
    public final Object invokeSuspend(@dza Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zza(null, null, 0L, this);
    }
}
