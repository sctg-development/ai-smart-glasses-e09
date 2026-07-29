package com.google.android.recaptcha.internal;

import defpackage.lpd;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzd extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zze zzb;
    final /* synthetic */ zzsc zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zze zzeVar, zzsc zzscVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzeVar;
        this.zzc = zzscVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzd(this.zzb, this.zzc, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) throws zzbd {
        Object objZzh;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i != 0) {
            objZzh = ((lpd) obj).m3134unboximpl();
        } else {
            zze zzeVar = this.zzb;
            zzsc zzscVar = this.zzc;
            this.zza = 1;
            objZzh = zzeVar.zzh(zzscVar, this);
            if (objZzh == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return lpd.m3124boximpl(objZzh);
    }
}
