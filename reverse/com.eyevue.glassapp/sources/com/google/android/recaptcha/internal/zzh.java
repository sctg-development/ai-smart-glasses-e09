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
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzh extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzl zzlVar, String str, long j, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzlVar;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzh zzhVar = new zzh(this.zzb, this.zzc, this.zzd, uy2Var);
        zzhVar.zze = obj;
        return zzhVar;
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzh) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        zzen zzenVarZzf;
        Object objAwaitAll;
        zzen zzenVar;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            zzenVar = (zzen) this.zze;
            opd.throwOnFailure(obj);
            objAwaitAll = obj;
        } else {
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.zze;
            zzek zzekVar = this.zzb.zzb;
            if (zzekVar != null) {
                zzekVar.zzc(this.zzc);
                zzenVarZzf = zzekVar.zzf(31);
            } else {
                zzenVarZzf = null;
            }
            zzen zzenVar2 = zzenVarZzf;
            ArrayList arrayList = new ArrayList();
            for (zze zzeVar : this.zzb.zzd()) {
                if (zzeVar.zzl()) {
                    arrayList.add(of1.async$default(r13Var, null, null, new zzg(zzeVar, this.zzc, this.zzd, null), 3, null));
                }
            }
            bw3[] bw3VarArr = (bw3[]) arrayList.toArray(new bw3[0]);
            bw3[] bw3VarArr2 = (bw3[]) Arrays.copyOf(bw3VarArr, bw3VarArr.length);
            this.zze = zzenVar2;
            this.zza = 1;
            objAwaitAll = jl0.awaitAll(bw3VarArr2, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzenVar = zzenVar2;
        }
        String str = this.zzc;
        zzsh zzshVarZzf = zzsi.zzf();
        zzshVarZzf.zze(str);
        Iterator it = ((List) objAwaitAll).iterator();
        while (it.hasNext()) {
            Object objM3134unboximpl = ((lpd) it.next()).m3134unboximpl();
            if (lpd.m3132isSuccessimpl(objM3134unboximpl)) {
                zzshVarZzf.zzh((zzsi) objM3134unboximpl);
            }
        }
        zzsi zzsiVar = (zzsi) zzshVarZzf.zzk();
        if (zzenVar != null) {
            zzenVar.zza();
        }
        return zzsiVar;
    }
}
