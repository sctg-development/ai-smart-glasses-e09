package com.google.android.recaptcha.internal;

import defpackage.bw3;
import defpackage.jl0;
import defpackage.lpd;
import defpackage.of1;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzk extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ zzek zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzsc zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzl zzlVar, zzek zzekVar, long j, zzsc zzscVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzlVar;
        this.zzc = zzekVar;
        this.zzd = j;
        this.zze = zzscVar;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, uy2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll;
        zzen zzenVar;
        Object objM3125constructorimpl;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            zzenVar = (zzen) this.zzf;
            opd.throwOnFailure(obj);
            objAwaitAll = obj;
        } else {
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.zzf;
            this.zzb.zzb = this.zzc;
            zzek zzekVar = this.zzc;
            zzekVar.zzc(zzekVar.zzd());
            zzen zzenVarZzf = zzekVar.zzf(30);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(of1.async$default(r13Var, null, null, new zzj((zze) it.next(), this.zzd, this.zze, null), 3, null));
            }
            bw3[] bw3VarArr = (bw3[]) arrayList.toArray(new bw3[0]);
            bw3[] bw3VarArr2 = (bw3[]) Arrays.copyOf(bw3VarArr, bw3VarArr.length);
            this.zzf = zzenVarZzf;
            this.zza = 1;
            objAwaitAll = jl0.awaitAll(bw3VarArr2, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzenVar = zzenVarZzf;
        }
        List list = (List) objAwaitAll;
        if ((list instanceof Collection) && list.isEmpty()) {
            zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzY, null);
            zzenVar.zzb(zzbdVar);
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(zzbdVar));
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!lpd.m3131isFailureimpl(((lpd) it2.next()).m3134unboximpl())) {
                    zzenVar.zza();
                    objM3125constructorimpl = lpd.m3125constructorimpl(u1h.a);
                }
            }
            zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zzY, null);
            zzenVar.zzb(zzbdVar2);
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(zzbdVar2));
        }
        return lpd.m3124boximpl(objM3125constructorimpl);
    }
}
