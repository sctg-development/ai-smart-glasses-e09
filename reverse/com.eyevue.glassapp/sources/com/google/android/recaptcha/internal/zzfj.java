package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.kk8;
import defpackage.mm8;
import defpackage.opd;
import defpackage.s13;
import defpackage.uy2;
import defpackage.w08;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfj {

    @dza
    private final kk8 zza;

    public zzfj() {
        int i = zzav.zza;
        this.zza = mm8.lazy(zzfi.zza);
    }

    public static final /* synthetic */ zzex zza(zzfj zzfjVar) {
        return (zzex) zzfjVar.zza.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object zzc(zzfj zzfjVar, zzbr zzbrVar, zzsp zzspVar, uy2 uy2Var) {
        zzfg zzfgVar;
        if (uy2Var instanceof zzfg) {
            zzfgVar = (zzfg) uy2Var;
            int i = zzfgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfgVar = new zzfg(zzfjVar, uy2Var);
            }
        } else {
            zzfgVar = new zzfg(zzfjVar, uy2Var);
        }
        Object objCoroutineScope = zzfgVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzfgVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objCoroutineScope);
            zzfh zzfhVar = new zzfh(zzfjVar, zzbrVar, zzspVar, null);
            zzfgVar.zzc = 1;
            objCoroutineScope = s13.coroutineScope(zzfhVar, zzfgVar);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objCoroutineScope);
        }
        return objCoroutineScope;
    }

    @k1b
    public final Object zzb(@dza zzbr zzbrVar, @dza zzsp zzspVar, @dza uy2 uy2Var) {
        return zzc(this, zzbrVar, zzspVar, uy2Var);
    }
}
