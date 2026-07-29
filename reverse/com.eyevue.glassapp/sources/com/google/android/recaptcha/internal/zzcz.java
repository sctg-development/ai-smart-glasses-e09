package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.lpd;
import defpackage.opd;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzcz extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzdc zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    final /* synthetic */ String zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcz(zzdc zzdcVar, long j, RecaptchaAction recaptchaAction, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzdcVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
        this.zze = str;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzcz(this.zzb, this.zzc, this.zzd, this.zze, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcz) create((zzek) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) throws zzbd {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i == 0) {
            zzdc.zze(this.zzb, this.zzc, this.zzd);
            zzdc zzdcVar = this.zzb;
            String str = this.zze;
            RecaptchaAction recaptchaAction = this.zzd;
            long j = this.zzc;
            zzcn zzcnVar = zzdcVar.zzb;
            this.zza = 1;
            obj = zzcnVar.zza(str, recaptchaAction, j, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return lpd.m3124boximpl(lpd.m3125constructorimpl((String) obj));
    }
}
