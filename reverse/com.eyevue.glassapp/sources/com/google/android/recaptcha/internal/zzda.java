package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.lpd;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzda extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzdc zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzda(zzdc zzdcVar, RecaptchaAction recaptchaAction, long j, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzdcVar;
        this.zzc = recaptchaAction;
        this.zzd = j;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzda(this.zzb, this.zzc, this.zzd, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzda) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object objZzf;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i != 0) {
            objZzf = ((lpd) obj).m3134unboximpl();
        } else {
            zzdc zzdcVar = this.zzb;
            RecaptchaAction recaptchaAction = this.zzc;
            long j = this.zzd;
            this.zza = 1;
            objZzf = zzdcVar.zzf(recaptchaAction, j, this);
            if (objZzf == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        opd.throwOnFailure(objZzf);
        return objZzf;
    }
}
