package com.google.android.recaptcha.internal;

import defpackage.ff2;
import defpackage.gdd;
import defpackage.opd;
import defpackage.pcg;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzam extends yrf implements wm6 {
    Object zza;
    int zzb;
    final /* synthetic */ zzan zzc;
    final /* synthetic */ zzen zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzam(zzan zzanVar, zzen zzenVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzc = zzanVar;
        this.zzd = zzenVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzam(this.zzc, this.zzd, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzam) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        gdd.h hVar;
        Exception e;
        Throwable th;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            hVar = (gdd.h) this.zza;
            try {
                opd.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                ff2 ff2VarZzf = this.zzc.zzf();
                th = (Throwable) hVar.a;
                if (th == null) {
                    th = e;
                }
                ff2VarZzf.completeExceptionally(th);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e.getMessage()));
            }
        } else {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            try {
                zzal zzalVar = new zzal(this.zzc, this.zzd, hVar2, null);
                this.zza = hVar2;
                this.zzb = 1;
                if (pcg.withTimeout(60000L, zzalVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e3) {
                hVar = hVar2;
                e = e3;
                ff2 ff2VarZzf2 = this.zzc.zzf();
                th = (Throwable) hVar.a;
                if (th == null) {
                    th = e;
                }
                ff2VarZzf2.completeExceptionally(th);
                this.zzc.zze = zzao.zza;
                this.zzd.zzb(new zzbd(zzbb.zzb, zzba.zza, e.getMessage()));
            }
        }
        return u1h.a;
    }
}
