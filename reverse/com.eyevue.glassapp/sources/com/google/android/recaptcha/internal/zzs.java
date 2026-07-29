package com.google.android.recaptcha.internal;

import defpackage.jl0;
import defpackage.lpd;
import defpackage.of1;
import defpackage.opd;
import defpackage.r13;
import defpackage.s68;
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
final class zzs extends yrf implements wm6 {
    int zza;
    final /* synthetic */ zzv zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzv zzvVar, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzvVar;
        this.zzc = str;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzs zzsVar = new zzs(this.zzb, this.zzc, uy2Var);
        zzsVar.zzd = obj;
        return zzsVar;
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        opd.throwOnFailure(obj);
        if (i == 0) {
            r13 r13Var = (r13) this.zzd;
            ArrayList arrayList = new ArrayList();
            zzv zzvVar = this.zzb;
            zzvVar.zzo().put(this.zzc, arrayList);
            ArrayList arrayList2 = new ArrayList();
            List list = this.zzb.zzb;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzy) obj2).zzf()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(of1.launch$default(r13Var, null, null, new zzr((zzy) it.next(), this.zzc, arrayList, null), 3, null));
            }
            s68[] s68VarArr = (s68[]) arrayList2.toArray(new s68[0]);
            s68[] s68VarArr2 = (s68[]) Arrays.copyOf(s68VarArr, s68VarArr.length);
            this.zza = 1;
            if (jl0.joinAll(s68VarArr2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        lpd.a aVar = lpd.b;
        return lpd.m3124boximpl(lpd.m3125constructorimpl(this.zzb.zzq(this.zzc)));
    }
}
