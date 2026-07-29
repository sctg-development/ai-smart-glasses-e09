package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.oo3;
import defpackage.opd;
import defpackage.s13;
import defpackage.t82;
import defpackage.uy2;
import defpackage.w08;
import defpackage.y82;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzl {

    @dza
    private final List zza;

    @k1b
    private zzek zzb;

    /* JADX WARN: Multi-variable type inference failed */
    public zzl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void zzh(zze... zzeVarArr) {
        y82.addAll(this.zza, zzeVarArr);
    }

    @k1b
    public final Object zzb(@dza String str, long j, @dza uy2 uy2Var) {
        return s13.coroutineScope(new zzh(this, str, j, null), uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @k1b
    public final Object zzc(long j, @dza zzsc zzscVar, @dza zzek zzekVar, @dza uy2 uy2Var) {
        zzi zziVar;
        if (uy2Var instanceof zzi) {
            zziVar = (zzi) uy2Var;
            int i = zziVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziVar = new zzi(this, uy2Var);
            }
        } else {
            zziVar = new zzi(this, uy2Var);
        }
        Object objCoroutineScope = zziVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zziVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objCoroutineScope);
            zzk zzkVar = new zzk(this, zzekVar, j, zzscVar, null);
            zziVar.zzc = 1;
            objCoroutineScope = s13.coroutineScope(zzkVar, zziVar);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objCoroutineScope);
        }
        return ((lpd) objCoroutineScope).m3134unboximpl();
    }

    @dza
    public final List zzd() {
        return this.zza;
    }

    public final void zzf(@dza zze... zzeVarArr) {
        zzh((zze[]) Arrays.copyOf(zzeVarArr, 1));
    }

    public final void zzg(@dza zzsr zzsrVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzk(zzsrVar);
        }
    }

    public /* synthetic */ zzl(List list, int i, oo3 oo3Var) {
        List listEmptyList = t82.emptyList();
        this.zza = new ArrayList();
        zze[] zzeVarArr = (zze[]) listEmptyList.toArray(new zze[0]);
        zzh((zze[]) Arrays.copyOf(zzeVarArr, zzeVarArr.length));
    }
}
