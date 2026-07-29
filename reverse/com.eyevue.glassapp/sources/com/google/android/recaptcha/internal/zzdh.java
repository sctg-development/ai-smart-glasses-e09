package com.google.android.recaptcha.internal;

import android.os.Build;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.recaptcha.RecaptchaException;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzdh extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzdt zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdh(zzdt zzdtVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzdtVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzdh(this.zzb, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdh) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) throws RecaptchaException {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i == 0) {
            int iZza = new zzbs(GoogleApiAvailabilityLight.getInstance()).zza(this.zzb.zzr());
            zzdt zzdtVar = this.zzb;
            String str = zzdtVar.zza;
            String packageName = zzdtVar.zzr().getPackageName();
            String strZzd = this.zzb.zzb.zzd();
            zzbf zzbfVarZzt = this.zzb.zzt();
            int i2 = Build.VERSION.SDK_INT;
            String strZza = zzbfVarZzt.zza();
            zztn zztnVarZzf = zzto.zzf();
            zztnVarZzf.zzt(str);
            zztnVarZzf.zzq(packageName);
            zztnVarZzf.zzu(iZza);
            zztnVarZzf.zzr("18.6.1");
            zztnVarZzf.zzs(strZzd);
            zztnVarZzf.zzf(String.valueOf(i2));
            zztnVarZzf.zze(strZza);
            zzto zztoVar = (zzto) zztnVarZzf.zzk();
            zzdt zzdtVar2 = this.zzb;
            zzff zzffVarZzg = zzdt.zzg(zzdtVar2);
            String strZzb = zzdt.zzd(zzdtVar2).zzb();
            this.zza = 1;
            obj = zzffVarZzg.zzc(strZzb, zztoVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
