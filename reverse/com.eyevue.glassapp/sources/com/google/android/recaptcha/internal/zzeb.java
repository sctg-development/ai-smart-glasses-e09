package com.google.android.recaptcha.internal;

import defpackage.ff2;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzeb extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzec zzb;
    final /* synthetic */ ff2 zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeb(zzec zzecVar, ff2 ff2Var, long j, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzecVar;
        this.zzc = ff2Var;
        this.zzd = j;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzeb(this.zzb, this.zzc, this.zzd, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeb) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                opd.throwOnFailure(obj);
            } else {
                opd.throwOnFailure(obj);
                zzbq zzbqVar = zzbq.zza;
                zzdz zzdzVar = new zzdz(this.zzb);
                zzea zzeaVar = new zzea(this.zzb, this.zzd, this.zzc, null);
                this.zza = 1;
                obj = zzbqVar.zza(zzdzVar, 100L, 1000L, 2.0d, zzeaVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((Boolean) obj).booleanValue();
        } catch (zzbd e) {
            this.zzb.zzf = zzcm.zzd;
            this.zzc.completeExceptionally(e);
        }
        return u1h.a;
    }
}
