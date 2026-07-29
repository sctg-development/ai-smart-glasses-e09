package com.google.android.recaptcha.internal;

import defpackage.d92;
import defpackage.fb1;
import defpackage.opd;
import defpackage.r13;
import defpackage.s13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzfq extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzgd zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzft zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfq(zzgd zzgdVar, List list, zzft zzftVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzgdVar;
        this.zzc = list;
        this.zzd = zzftVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzfq zzfqVar = new zzfq(this.zzb, this.zzc, this.zzd, uy2Var);
        zzfqVar.zze = obj;
        return zzfqVar;
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfq) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i == 0) {
            r13 r13Var = (r13) this.zze;
            while (true) {
                zzgd zzgdVar = this.zzb;
                if (zzgdVar.zza() < 0) {
                    break;
                }
                if (zzgdVar.zza() >= this.zzc.size() || !s13.isActive(r13Var)) {
                    break;
                }
                zzuf zzufVar = (zzuf) this.zzc.get(this.zzb.zza());
                try {
                    zzft.zzf(this.zzd, zzufVar, this.zzb);
                } catch (Exception e) {
                    zzufVar.zzk();
                    fb1.boxInt(zzufVar.zzg());
                    d92.joinToString$default(zzufVar.zzj(), null, null, null, 0, null, new zzfp(this.zzd), 31, null);
                    zzft zzftVar = this.zzd;
                    zzgd zzgdVar2 = this.zzb;
                    this.zza = 1;
                    if (zzftVar.zzh(e, zzgdVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return u1h.a;
        }
        return u1h.a;
    }
}
