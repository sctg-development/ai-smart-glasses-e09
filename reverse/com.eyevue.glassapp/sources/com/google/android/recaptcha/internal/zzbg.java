package com.google.android.recaptcha.internal;

import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzbg extends yrf implements wm6 {
    public zzbg(uy2 uy2Var) {
        super(2, uy2Var);
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzbg(uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbg) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        w08.getCOROUTINE_SUSPENDED();
        opd.throwOnFailure(obj);
        Thread.currentThread().setPriority(8);
        return u1h.a;
    }
}
