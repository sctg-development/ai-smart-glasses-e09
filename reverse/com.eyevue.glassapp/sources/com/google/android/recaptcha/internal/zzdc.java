package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.med;
import defpackage.of1;
import defpackage.opd;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdc implements RecaptchaClient, RecaptchaTasksClient {

    @dza
    private static final med zza = new med("^[a-zA-Z0-9/_]{0,100}$");

    @dza
    private final zzcn zzb;

    @dza
    private final String zzc;

    @dza
    private final zzek zzd;

    @dza
    private final zzbi zze;

    public zzdc(@dza zzcn zzcnVar, @dza String str, @dza zzbi zzbiVar, @dza zzek zzekVar) {
        this.zzb = zzcnVar;
        this.zzc = str;
        this.zze = zzbiVar;
        this.zzd = zzekVar;
    }

    public static final /* synthetic */ void zze(zzdc zzdcVar, long j, RecaptchaAction recaptchaAction) throws zzbd {
        zzbd zzbdVar = !zza.matches(recaptchaAction.getAction()) ? new zzbd(zzbb.zzg, zzba.zzh, null) : null;
        if (j < 5000) {
            zzbdVar = new zzbd(zzbb.zzb, zzba.zzI, null);
        }
        if (zzbdVar != null) {
            throw zzbdVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzf(RecaptchaAction recaptchaAction, long j, uy2 uy2Var) {
        zzcy zzcyVar;
        if (uy2Var instanceof zzcy) {
            zzcyVar = (zzcy) uy2Var;
            int i = zzcyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcyVar = new zzcy(this, uy2Var);
            }
        } else {
            zzcyVar = new zzcy(this, uy2Var);
        }
        Object objZzg = zzcyVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzcyVar.zzc;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(objZzg);
                String string = UUID.randomUUID().toString();
                wm6 zzczVar = new zzcz(this, j, recaptchaAction, string, null);
                zzcyVar.zzc = 1;
                objZzg = zzg(string, zzczVar, zzcyVar);
                if (objZzg == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(objZzg);
            }
            return ((lpd) objZzg).m3134unboximpl();
        } catch (zzbd e) {
            lpd.a aVar = lpd.b;
            return lpd.m3125constructorimpl(opd.createFailure(e.zzc()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object zzg(String str, wm6 wm6Var, uy2 uy2Var) throws zzbd {
        zzdb zzdbVar;
        if (uy2Var instanceof zzdb) {
            zzdbVar = (zzdb) uy2Var;
            int i = zzdbVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdbVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdbVar = new zzdb(this, uy2Var);
            }
        } else {
            zzdbVar = new zzdb(this, uy2Var);
        }
        Object objInvoke = zzdbVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzdbVar.zzc;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(objInvoke);
                zzek zzekVarZza = this.zzd.zza();
                zzekVarZza.zzc(str);
                zzen zzenVarZzf = zzekVarZza.zzf(9);
                zzdbVar.zzd = zzenVarZzf;
                zzdbVar.zzc = 1;
                objInvoke = wm6Var.invoke(zzekVarZza, zzdbVar);
                str = zzenVarZzf;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzen zzenVar = zzdbVar.zzd;
                opd.throwOnFailure(objInvoke);
                str = zzenVar;
            }
            str.zza();
            return objInvoke;
        } catch (zzbd e) {
            str.zzb(e);
            throw e;
        } catch (Exception e2) {
            zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzX, e2.getMessage());
            str.zzb(zzbdVar);
            throw zzbdVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    @k1b
    /* JADX INFO: renamed from: execute-0E7RQCE */
    public final Object mo1052execute0E7RQCE(@dza RecaptchaAction recaptchaAction, long j, @dza uy2<? super lpd<String>> uy2Var) {
        zzcw zzcwVar;
        if (uy2Var instanceof zzcw) {
            zzcwVar = (zzcw) uy2Var;
            int i = zzcwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcwVar = new zzcw(this, uy2Var);
            }
        } else {
            zzcwVar = new zzcw(this, uy2Var);
        }
        Object obj = zzcwVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzcwVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return ((lpd) obj).m3134unboximpl();
        }
        opd.throwOnFailure(obj);
        zzcwVar.zzc = 1;
        Object objZzf = zzf(recaptchaAction, j, zzcwVar);
        return objZzf == coroutine_suspended ? coroutine_suspended : objZzf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    @k1b
    /* JADX INFO: renamed from: execute-gIAlu-s */
    public final Object mo1053executegIAlus(@dza RecaptchaAction recaptchaAction, @dza uy2<? super lpd<String>> uy2Var) {
        zzcx zzcxVar;
        if (uy2Var instanceof zzcx) {
            zzcxVar = (zzcx) uy2Var;
            int i = zzcxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcxVar = new zzcx(this, uy2Var);
            }
        } else {
            zzcxVar = new zzcx(this, uy2Var);
        }
        Object obj = zzcxVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzcxVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return ((lpd) obj).m3134unboximpl();
        }
        opd.throwOnFailure(obj);
        zzcxVar.zzc = 1;
        Object objMo1052execute0E7RQCE = mo1052execute0E7RQCE(recaptchaAction, 10000L, zzcxVar);
        return objMo1052execute0E7RQCE == coroutine_suspended ? coroutine_suspended : objMo1052execute0E7RQCE;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    @dza
    public final Task<String> executeTask(@dza RecaptchaAction recaptchaAction) {
        return zzas.zza(of1.async$default(this.zze.zzb(), null, null, new zzda(this, recaptchaAction, 10000L, null), 3, null));
    }

    @dza
    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    @dza
    public final Task<String> executeTask(@dza RecaptchaAction recaptchaAction, long j) {
        return zzas.zza(of1.async$default(this.zze.zzb(), null, null, new zzda(this, recaptchaAction, j, null), 3, null));
    }
}
