package com.google.android.recaptcha.internal;

import defpackage.a80;
import defpackage.dza;
import defpackage.fb1;
import defpackage.ira;
import defpackage.k1b;
import defpackage.opd;
import defpackage.ora;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcb {
    private Object zza;

    @dza
    private final ira zzb = ora.Mutex$default(false, 1, null);

    public zzcb(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zza(Object obj, @dza uy2 uy2Var) {
        zzby zzbyVar;
        ira iraVar;
        zzcb zzcbVar;
        if (uy2Var instanceof zzby) {
            zzbyVar = (zzby) uy2Var;
            int i = zzbyVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbyVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbyVar = new zzby(this, uy2Var);
            }
        } else {
            zzbyVar = new zzby(this, uy2Var);
        }
        Object obj2 = zzbyVar.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzbyVar.zzd;
        if (i2 == 0) {
            opd.throwOnFailure(obj2);
            iraVar = this.zzb;
            zzbyVar.zze = this;
            zzbyVar.zzf = (zzje) obj;
            zzbyVar.zza = iraVar;
            zzbyVar.zzd = 1;
            if (iraVar.lock(null, zzbyVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzcbVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ira iraVar2 = (ira) zzbyVar.zza;
            zzje zzjeVar = zzbyVar.zzf;
            zzcbVar = zzbyVar.zze;
            opd.throwOnFailure(obj2);
            iraVar = iraVar2;
            obj = zzjeVar;
        }
        try {
            return fb1.boxBoolean(t08.areEqual(zzcbVar.zza, obj));
        } finally {
            iraVar.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zzb(@dza Object[] objArr, @dza uy2 uy2Var) {
        zzbz zzbzVar;
        ira iraVar;
        zzcb zzcbVar;
        if (uy2Var instanceof zzbz) {
            zzbzVar = (zzbz) uy2Var;
            int i = zzbzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzbzVar = new zzbz(this, uy2Var);
            }
        } else {
            zzbzVar = new zzbz(this, uy2Var);
        }
        Object obj = zzbzVar.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzbzVar.zzd;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            iraVar = this.zzb;
            zzbzVar.zze = this;
            zzbzVar.zzf = (zzje[]) objArr;
            zzbzVar.zza = iraVar;
            zzbzVar.zzd = 1;
            if (iraVar.lock(null, zzbzVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzcbVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ira iraVar2 = (ira) zzbzVar.zza;
            zzje[] zzjeVarArr = zzbzVar.zzf;
            zzcbVar = zzbzVar.zze;
            opd.throwOnFailure(obj);
            iraVar = iraVar2;
            objArr = zzjeVarArr;
        }
        try {
            return fb1.boxBoolean(a80.contains(objArr, zzcbVar.zza));
        } finally {
            iraVar.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zzc(Object obj, @dza uy2 uy2Var) {
        zzca zzcaVar;
        ira iraVar;
        zzcb zzcbVar;
        if (uy2Var instanceof zzca) {
            zzcaVar = (zzca) uy2Var;
            int i = zzcaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcaVar = new zzca(this, uy2Var);
            }
        } else {
            zzcaVar = new zzca(this, uy2Var);
        }
        Object obj2 = zzcaVar.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzcaVar.zzd;
        if (i2 == 0) {
            opd.throwOnFailure(obj2);
            iraVar = this.zzb;
            zzcaVar.zze = this;
            zzcaVar.zzf = (zzje) obj;
            zzcaVar.zza = iraVar;
            zzcaVar.zzd = 1;
            if (iraVar.lock(null, zzcaVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzcbVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ira iraVar2 = (ira) zzcaVar.zza;
            zzje zzjeVar = zzcaVar.zzf;
            zzcbVar = zzcaVar.zze;
            opd.throwOnFailure(obj2);
            iraVar = iraVar2;
            obj = zzjeVar;
        }
        try {
            zzcbVar.zza = obj;
            return u1h.a;
        } finally {
            iraVar.unlock(null);
        }
    }
}
