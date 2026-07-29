package com.google.android.recaptcha.internal;

import defpackage.d92;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wja;
import defpackage.wm6;
import defpackage.yrf;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class zzfv extends yrf implements wm6 {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzfw zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfv(String[] strArr, zzfw zzfwVar, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zza = strArr;
        this.zzb = zzfwVar;
        this.zzc = str;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzfv(this.zza, this.zzb, this.zzc, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfv) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        w08.getCOROUTINE_SUSPENDED();
        opd.throwOnFailure(obj);
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("\"" + str + "\"");
        }
        this.zzb.zza.evaluateJavascript(this.zzc + wja.c + d92.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null) + wja.d, null);
        return u1h.a;
    }
}
