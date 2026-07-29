package com.google.android.recaptcha.internal;

import defpackage.fb1;
import defpackage.ff2;
import defpackage.gm6;
import defpackage.opd;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzea extends yrf implements gm6 {
    Object zza;
    int zzb;
    final /* synthetic */ zzec zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ ff2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzea(zzec zzecVar, long j, ff2 ff2Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.zzc = zzecVar;
        this.zzd = j;
        this.zze = ff2Var;
    }

    @Override // defpackage.wo0
    public final uy2 create(uy2 uy2Var) {
        return new zzea(this.zzc, this.zzd, this.zze, uy2Var);
    }

    @Override // defpackage.gm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzea) create((uy2) obj)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) throws zzbd {
        zzen zzenVar;
        zzbd e;
        zzen zzenVar2;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            opd.throwOnFailure(obj);
            zzen zzenVarZzf = this.zzc.zzb.zzf(41);
            try {
                zzdt zzdtVar = this.zzc.zza;
                long j = this.zzd;
                this.zza = zzenVarZzf;
                this.zzb = 1;
                Object objZzo = zzdtVar.zzo(j, this);
                if (objZzo != coroutine_suspended) {
                    zzenVar2 = zzenVarZzf;
                    obj = objZzo;
                }
                return coroutine_suspended;
            } catch (zzbd e2) {
                zzenVar = zzenVarZzf;
                e = e2;
                this.zzc.zzd = e;
                zzenVar.zzb(e);
                throw e;
            }
        }
        if (i != 1) {
            zzenVar = (zzen) this.zza;
            try {
                opd.throwOnFailure(obj);
                zzenVar.zza();
                this.zzc.zzf = zzcm.zzb;
                return fb1.boxBoolean(this.zze.complete(u1h.a));
            } catch (zzbd e3) {
                e = e3;
                this.zzc.zzd = e;
                zzenVar.zzb(e);
                throw e;
            }
        }
        zzenVar2 = (zzen) this.zza;
        try {
            opd.throwOnFailure(obj);
        } catch (zzbd e4) {
            e = e4;
            zzenVar = zzenVar2;
            this.zzc.zzd = e;
            zzenVar.zzb(e);
            throw e;
        }
        zzsc zzscVar = (zzsc) obj;
        this.zzc.zze = zzscVar;
        zzdt zzdtVar2 = this.zzc.zza;
        long j2 = this.zzd;
        this.zza = zzenVar2;
        this.zzb = 2;
        if (zzdtVar2.zzn(zzscVar, j2, this) != coroutine_suspended) {
            zzenVar = zzenVar2;
            zzenVar.zza();
            this.zzc.zzf = zzcm.zzb;
            return fb1.boxBoolean(this.zze.complete(u1h.a));
        }
        return coroutine_suspended;
    }
}
