package com.google.android.recaptcha.internal;

import defpackage.lpd;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzu extends yrf implements wm6 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzsc zzd;
    final /* synthetic */ zzv zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzsc zzscVar, zzv zzvVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzd = zzscVar;
        this.zze = zzvVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzu(this.zzd, this.zze, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzu) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        zzse zzseVarZzj;
        Iterator it;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            it = (Iterator) this.zzb;
            zzseVarZzj = (zzse) this.zza;
            opd.throwOnFailure(obj);
        } else {
            opd.throwOnFailure(obj);
            if (!this.zzd.zzS()) {
                lpd.a aVar = lpd.b;
                return lpd.m3124boximpl(lpd.m3125constructorimpl(opd.createFailure(new zzbd(zzbb.zzb, zzba.zzab, null))));
            }
            zzseVarZzj = this.zzd.zzj();
            if (zzseVarZzj.zzi().zzd() == 0) {
                lpd.a aVar2 = lpd.b;
                return lpd.m3124boximpl(lpd.m3125constructorimpl(opd.createFailure(new zzbd(zzbb.zzb, zzba.zzab, null))));
            }
            this.zze.zzc = zzseVarZzj.zzi();
            it = this.zze.zzb.iterator();
        }
        while (it.hasNext()) {
            zzy zzyVar = (zzy) it.next();
            this.zza = zzseVarZzj;
            this.zzb = it;
            this.zzc = 1;
            if (zzyVar.zzd(zzseVarZzj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        lpd.a aVar3 = lpd.b;
        return lpd.m3124boximpl(lpd.m3125constructorimpl(u1h.a));
    }
}
