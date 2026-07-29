package com.google.android.recaptcha.internal;

import defpackage.gm6;
import defpackage.opd;
import defpackage.pcg;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzdy extends yrf implements gm6 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzec zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(long j, zzec zzecVar, uy2 uy2Var) {
        super(1, uy2Var);
        this.zzb = j;
        this.zzc = zzecVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(uy2 uy2Var) {
        return new zzdy(this.zzb, this.zzc, uy2Var);
    }

    @Override // defpackage.gm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzdy) create((uy2) obj)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i == 0) {
            long j = this.zzb;
            zzdx zzdxVar = new zzdx(this.zzc, null);
            this.zza = 1;
            if (pcg.withTimeout(j, zzdxVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return u1h.a;
    }
}
