package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import defpackage.dza;
import defpackage.fb1;
import defpackage.ff2;
import defpackage.gm6;
import defpackage.hf2;
import defpackage.k1b;
import defpackage.of1;
import defpackage.opd;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class zzec implements zzcn {

    @dza
    private final zzdt zza;

    @dza
    private final zzek zzb;

    @k1b
    private zzbd zzd;
    private zzsc zze;

    @dza
    private final zzbi zzg;

    @dza
    private ff2 zzc = hf2.CompletableDeferred$default(null, 1, null);

    @dza
    private zzcm zzf = zzcm.zza;

    public zzec(@dza zzdt zzdtVar, @dza zzbi zzbiVar, @dza zzek zzekVar, @dza zzbo zzboVar) {
        this.zza = zzdtVar;
        this.zzg = zzbiVar;
        this.zzb = zzekVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(gm6 gm6Var, uy2 uy2Var) {
        zzdv zzdvVar;
        zzbn zzbnVar;
        if (uy2Var instanceof zzdv) {
            zzdvVar = (zzdv) uy2Var;
            int i = zzdvVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdvVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdvVar = new zzdv(this, uy2Var);
            }
        } else {
            zzdvVar = new zzdv(this, uy2Var);
        }
        Object obj = zzdvVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzdvVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            zzbn zzbnVar2 = new zzbn();
            zzdvVar.zzd = zzbnVar2;
            zzdvVar.zzc = 1;
            if (gm6Var.invoke(zzdvVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzbnVar = zzbnVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbnVar = zzdvVar.zzd;
            opd.throwOnFailure(obj);
        }
        zzbnVar.zzc();
        return fb1.boxLong(zzbnVar.zza(TimeUnit.MILLISECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: Exception -> 0x0031, TRY_ENTER, TryCatch #1 {Exception -> 0x0031, blocks: (B:13:0x002d, B:26:0x0065, B:31:0x0077, B:32:0x0080), top: B:53:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzm(long j, uy2 uy2Var) throws zzbd {
        zzdw zzdwVar;
        zzec zzecVar;
        zzec zzecVar2;
        zzbd zzbdVar;
        zzbd zzbdVar2;
        long jLongValue;
        if (uy2Var instanceof zzdw) {
            zzdwVar = (zzdw) uy2Var;
            int i = zzdwVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdwVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdwVar = new zzdw(this, uy2Var);
            }
        } else {
            zzdwVar = new zzdw(this, uy2Var);
        }
        Object objZzl = zzdwVar.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzdwVar.zzd;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(objZzl);
                zzdwVar.zze = this;
                zzdwVar.zza = j;
                zzdwVar.zzd = 1;
                if (zzn(j, zzdwVar) != coroutine_suspended) {
                    zzecVar = this;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = zzdwVar.zza;
                zzecVar2 = zzdwVar.zze;
                try {
                    opd.throwOnFailure(objZzl);
                    jLongValue = j - ((Number) objZzl).longValue();
                    if (jLongValue >= 500) {
                        return fb1.boxLong(jLongValue);
                    }
                    throw new zzbd(zzbb.zzc, zzba.zzar, null);
                } catch (Exception e) {
                    e = e;
                    zzbdVar = e instanceof zzbd ? (zzbd) e : null;
                    if (zzbdVar == null) {
                        zzbdVar = new zzbd(zzbb.zzc, zzba.zzar, e.getMessage());
                    }
                    if (t08.areEqual(zzecVar2.zzf, zzcm.zzd)) {
                    }
                    throw zzbdVar2;
                }
            }
            j = zzdwVar.zza;
            zzecVar = zzdwVar.zze;
            opd.throwOnFailure(objZzl);
            zzdy zzdyVar = new zzdy(j, zzecVar, null);
            zzdwVar.zze = zzecVar;
            zzdwVar.zza = j;
            zzdwVar.zzd = 2;
            objZzl = zzecVar.zzl(zzdyVar, zzdwVar);
            if (objZzl != coroutine_suspended) {
                zzecVar2 = zzecVar;
                jLongValue = j - ((Number) objZzl).longValue();
                if (jLongValue >= 500) {
                    return fb1.boxLong(jLongValue);
                }
                throw new zzbd(zzbb.zzc, zzba.zzar, null);
            }
            return coroutine_suspended;
        } catch (Exception e2) {
            e = e2;
            zzecVar2 = zzecVar;
            if (e instanceof zzbd) {
            }
            if (zzbdVar == null) {
                zzbdVar = new zzbd(zzbb.zzc, zzba.zzar, e.getMessage());
            }
            if ((!t08.areEqual(zzecVar2.zzf, zzcm.zzd) || t08.areEqual(zzecVar2.zzf, zzcm.zzc)) && (zzbdVar2 = zzecVar2.zzd) != null) {
                throw zzbdVar2;
            }
            throw zzbdVar;
        }
    }

    private final Object zzn(long j, uy2 uy2Var) {
        if (t08.areEqual(this.zzf, zzcm.zzb) || t08.areEqual(this.zzf, zzcm.zzc)) {
            return u1h.a;
        }
        if (t08.areEqual(this.zzf, zzcm.zzd) && !zzo(this.zzd)) {
            return u1h.a;
        }
        this.zzf = zzcm.zzc;
        ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
        this.zzc = ff2VarCompletableDeferred$default;
        of1.launch$default(this.zzg.zza(), null, null, new zzeb(this, ff2VarCompletableDeferred$default, j, null), 3, null);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzo(Exception exc) {
        if (!(exc instanceof zzbd)) {
            return true;
        }
        zzbd zzbdVar = (zzbd) exc;
        return (t08.areEqual(zzbdVar.zzb(), zzbb.zzd) || t08.areEqual(zzbdVar.zzb(), zzbb.zze) || t08.areEqual(zzbdVar.zzb(), zzbb.zzf)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.google.android.recaptcha.internal.zzcn
    @k1b
    public final Object zza(@dza String str, @dza RecaptchaAction recaptchaAction, long j, @dza uy2 uy2Var) throws zzbd {
        zzdu zzduVar;
        String str2;
        RecaptchaAction recaptchaAction2;
        Object objZzm;
        zzec zzecVar;
        String str3;
        zzec zzecVar2;
        double d;
        zzsc zzscVar;
        String str4;
        zzec zzecVar3;
        if (uy2Var instanceof zzdu) {
            zzduVar = (zzdu) uy2Var;
            int i = zzduVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzduVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzduVar = new zzdu(this, uy2Var);
            }
        } else {
            zzduVar = new zzdu(this, uy2Var);
        }
        zzdu zzduVar2 = zzduVar;
        Object objZzm2 = zzduVar2.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzduVar2.zzd;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    recaptchaAction2 = zzduVar2.zzg;
                    String str5 = zzduVar2.zzf;
                    zzecVar = zzduVar2.zze;
                    opd.throwOnFailure(objZzm2);
                    objZzm = objZzm2;
                    str2 = str5;
                } else {
                    if (i2 == 2) {
                        d = zzduVar2.zza;
                        recaptchaAction2 = zzduVar2.zzg;
                        String str6 = zzduVar2.zzf;
                        zzec zzecVar4 = zzduVar2.zze;
                        opd.throwOnFailure(objZzm2);
                        zzecVar2 = zzecVar4;
                        str3 = str6;
                        zzsi zzsiVar = (zzsi) objZzm2;
                        zzdt zzdtVar = zzecVar2.zza;
                        zzscVar = zzecVar2.zze;
                        if (zzscVar == null) {
                            zzscVar = null;
                        }
                        zzsp zzspVarZzi = zzdtVar.zzi(recaptchaAction2, zzsiVar, zzscVar);
                        zzduVar2.zze = zzecVar2;
                        zzduVar2.zzf = str3;
                        zzduVar2.zzg = null;
                        zzduVar2.zzd = 3;
                        objZzm2 = zzecVar2.zza.zzm(zzspVarZzi, str3, (long) d, zzduVar2);
                        if (objZzm2 != coroutine_suspended) {
                            str4 = str3;
                            zzecVar3 = zzecVar2;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str4 = zzduVar2.zzf;
                    zzecVar3 = zzduVar2.zze;
                    opd.throwOnFailure(objZzm2);
                }
                zzsr zzsrVar = (zzsr) objZzm2;
                zzecVar3.zza.zzq(str4, zzsrVar);
                return zzsrVar.zzj();
            }
            opd.throwOnFailure(objZzm2);
            zzduVar2.zze = this;
            str2 = str;
            zzduVar2.zzf = str2;
            recaptchaAction2 = recaptchaAction;
            zzduVar2.zzg = recaptchaAction2;
            zzduVar2.zzd = 1;
            objZzm = zzm(j, zzduVar2);
            if (objZzm == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzecVar = this;
            double dLongValue = ((Number) objZzm).longValue();
            zzdt zzdtVar2 = zzecVar.zza;
            double d2 = 0.45d * dLongValue;
            zzduVar2.zze = zzecVar;
            zzduVar2.zzf = str2;
            zzduVar2.zzg = recaptchaAction2;
            double d3 = dLongValue * 0.55d;
            zzduVar2.zza = d3;
            zzduVar2.zzd = 2;
            Object objZzl = zzdtVar2.zzl(str2, (long) d2, zzduVar2);
            if (objZzl != coroutine_suspended) {
                str3 = str2;
                objZzm2 = objZzl;
                zzecVar2 = zzecVar;
                d = d3;
                zzsi zzsiVar2 = (zzsi) objZzm2;
                zzdt zzdtVar3 = zzecVar2.zza;
                zzscVar = zzecVar2.zze;
                if (zzscVar == null) {
                    zzscVar = null;
                }
                zzsp zzspVarZzi2 = zzdtVar3.zzi(recaptchaAction2, zzsiVar2, zzscVar);
                zzduVar2.zze = zzecVar2;
                zzduVar2.zzf = str3;
                zzduVar2.zzg = null;
                zzduVar2.zzd = 3;
                objZzm2 = zzecVar2.zza.zzm(zzspVarZzi2, str3, (long) d, zzduVar2);
                if (objZzm2 != coroutine_suspended) {
                    str4 = str3;
                    zzecVar3 = zzecVar2;
                    zzsr zzsrVar2 = (zzsr) objZzm2;
                    zzecVar3.zza.zzq(str4, zzsrVar2);
                    return zzsrVar2.zzj();
                }
            }
            return coroutine_suspended;
        } catch (zzbd e) {
            throw e;
        } catch (Exception e2) {
            throw new zzbd(zzbb.zzb, zzba.zzay, e2.getMessage());
        }
    }

    @Override // com.google.android.recaptcha.internal.zzcn
    @k1b
    public final Object zzb(long j, @dza uy2 uy2Var) {
        Object objZzn = zzn(j, uy2Var);
        return objZzn == w08.getCOROUTINE_SUSPENDED() ? objZzn : u1h.a;
    }
}
