package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.recaptcha.RecaptchaException;
import defpackage.dza;
import defpackage.gx2;
import defpackage.ira;
import defpackage.k1b;
import defpackage.kcg;
import defpackage.mm8;
import defpackage.opd;
import defpackage.ora;
import defpackage.t08;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcv {

    @dza
    private final Application zza;

    @k1b
    private zzdc zzc;

    @dza
    private final zzl zze;

    @dza
    private final ira zzb = ora.Mutex$default(false, 1, null);

    @dza
    private final String zzd = UUID.randomUUID().toString();

    @dza
    private zzbi zzf = new zzbi();

    /* JADX WARN: Multi-variable type inference failed */
    public zzcv(@dza Application application) {
        this.zza = application;
        int i = 1;
        this.zze = new zzl(null, i, 0 == true ? 1 : 0);
        int i2 = zzav.zza;
        zzaw[] zzawVarArr = {new zzaw(zzaz.class.getName().hashCode(), new zzaz(null, 1, null)), new zzaw(zzfu.class.getName().hashCode(), new zzfu()), new zzaw(zzbe.class.getName().hashCode(), new zzbe()), new zzaw(zzjd.class.getName().hashCode(), new zzjd()), new zzaw(zzbr.class.getName().hashCode(), new zzbr("https://www.recaptcha.net/recaptcha/api3")), new zzaw(zzex.class.getName().hashCode(), new zzex(0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), new zzaw(zzfk.class.getName().hashCode(), new zzfk(true)), new zzaw(Application.class.getName().hashCode(), application), new zzaw(zzbf.class.getName().hashCode(), new zzbf(application)), new zzaw(zzfj.class.getName().hashCode(), new zzfj()), new zzaw(zzaq.class.getName().hashCode(), new zzbm(application)), new zzaw(zzey.class.getName().hashCode(), new zzfa()), new zzaw(zzff.class.getName().hashCode(), new zzff())};
        for (int i3 = 0; i3 < 13; i3++) {
            zzaw zzawVar = zzawVarArr[i3];
            if (!zzav.zzc.containsKey(Integer.valueOf(zzawVar.zza()))) {
                zzav.zzc.put(Integer.valueOf(zzawVar.zza()), zzawVar);
            }
        }
    }

    public static final /* synthetic */ zzdc zza(zzcv zzcvVar, String str) throws zzbd {
        zzdc zzdcVar = zzcvVar.zzc;
        if (zzdcVar == null) {
            return null;
        }
        if (t08.areEqual(zzdcVar.zzd(), str)) {
            return zzdcVar;
        }
        throw new zzbd(zzbb.zzd, zzba.zzam, null);
    }

    public static final /* synthetic */ void zzc(zzcv zzcvVar, long j) throws zzbd {
        if (j < 5000) {
            throw new zzbd(zzbb.zzj, zzba.zzI, null);
        }
        if (gx2.checkSelfPermission(zzcvVar.zza, "android.permission.INTERNET") != 0) {
            throw new zzbd(zzbb.zzc, zzba.zzao, null);
        }
    }

    public static final /* synthetic */ zzcn zze(zzcv zzcvVar, String str, zzbi zzbiVar, zzch zzchVar, zzek zzekVar) {
        zzdt zzdtVar = new zzdt(str, zzbiVar, zzekVar, zzcvVar.zze);
        return t08.areEqual(zzchVar, zzch.zza) ? new zzef(zzdtVar) : new zzec(zzdtVar, zzbiVar, zzekVar, new zzbo());
    }

    public static /* synthetic */ Object zzh(zzcv zzcvVar, String str, long j, zzcn zzcnVar, zzbi zzbiVar, zzch zzchVar, uy2 uy2Var, int i, Object obj) throws RecaptchaException, ApiException, kcg {
        return zzcvVar.zzg(str, (i & 2) != 0 ? 10000L : j, null, (i & 8) != 0 ? zzcvVar.zzf : zzbiVar, (i & 16) != 0 ? zzch.zza : zzchVar, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzj(String str, int i, wm6 wm6Var, uy2 uy2Var) throws RecaptchaException {
        zzcu zzcuVar;
        Exception e;
        zzen zzenVar;
        zzbd e2;
        if (uy2Var instanceof zzcu) {
            zzcuVar = (zzcu) uy2Var;
            int i2 = zzcuVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcuVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzcuVar = new zzcu(this, uy2Var);
            }
        } else {
            zzcuVar = new zzcu(this, uy2Var);
        }
        Object objInvoke = zzcuVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = zzcuVar.zzc;
        if (i3 == 0) {
            opd.throwOnFailure(objInvoke);
            zzek zzekVarZzk = zzk(str, this.zzf, i);
            zzen zzenVarZzf = zzekVarZzk.zzf(6);
            try {
                zzcuVar.zzd = zzenVarZzf;
                zzcuVar.zzc = 1;
                objInvoke = wm6Var.invoke(zzekVarZzk, zzcuVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzenVar = zzenVarZzf;
            } catch (zzbd e3) {
                e2 = e3;
                zzenVar = zzenVarZzf;
                zzenVar.zzb(e2);
                throw e2.zzc();
            } catch (Exception e4) {
                e = e4;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zza, e.getMessage());
                zzenVar.zzb(zzbdVar);
                throw zzbdVar.zzc();
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzenVar = zzcuVar.zzd;
            try {
                opd.throwOnFailure(objInvoke);
            } catch (zzbd e5) {
                e2 = e5;
                zzenVar.zzb(e2);
                throw e2.zzc();
            } catch (Exception e6) {
                e = e6;
                zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zza, e.getMessage());
                zzenVar.zzb(zzbdVar2);
                throw zzbdVar2.zzc();
            }
        }
        zzenVar.zza();
        return objInvoke;
    }

    private final zzek zzk(String str, zzbi zzbiVar, int i) {
        String string = UUID.randomUUID().toString();
        int i2 = zzav.zza;
        zzes zzesVar = new zzes(this.zza, new zzeu(((zzbr) mm8.lazy(zzcr.zza).getValue()).zzc()), zzbiVar.zza());
        zzek zzekVar = new zzek(str, this.zzd, string, i, this.zza, zzesVar, null);
        zzekVar.zzc(string);
        return zzekVar;
    }

    @dza
    public final zzbi zzd() {
        return this.zzf;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @k1b
    public final Object zzg(@dza String str, long j, @k1b zzcn zzcnVar, @dza zzbi zzbiVar, @dza zzch zzchVar, @dza uy2 uy2Var) throws Throwable {
        zzcs zzcsVar;
        String str2;
        ira iraVar;
        zzcv zzcvVar;
        zzbi zzbiVar2;
        zzch zzchVar2;
        long j2;
        ira iraVar2;
        int i;
        int i2;
        if (uy2Var instanceof zzcs) {
            zzcsVar = (zzcs) uy2Var;
            int i3 = zzcsVar.zzg;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzcsVar.zzg = i3 - Integer.MIN_VALUE;
            } else {
                zzcsVar = new zzcs(this, uy2Var);
            }
        } else {
            zzcsVar = new zzcs(this, uy2Var);
        }
        Object objZzj = zzcsVar.zze;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = zzcsVar.zzg;
        try {
            if (i4 == 0) {
                opd.throwOnFailure(objZzj);
                ira iraVar3 = this.zzb;
                zzcsVar.zza = this;
                str2 = str;
                zzcsVar.zzh = str2;
                zzcsVar.zzb = null;
                zzcsVar.zzj = zzbiVar;
                zzcsVar.zzi = zzchVar;
                zzcsVar.zzc = iraVar3;
                zzcsVar.zzd = j;
                zzcsVar.zzg = 1;
                if (iraVar3.lock(null, zzcsVar) != coroutine_suspended) {
                    iraVar = iraVar3;
                    zzcvVar = this;
                    zzbiVar2 = zzbiVar;
                    zzchVar2 = zzchVar;
                    j2 = j;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iraVar2 = (ira) zzcsVar.zza;
                try {
                    opd.throwOnFailure(objZzj);
                    zzdc zzdcVar = (zzdc) objZzj;
                    iraVar2.unlock(null);
                    return zzdcVar;
                } catch (Throwable th) {
                    th = th;
                    iraVar2.unlock(null);
                    throw th;
                }
            }
            long j3 = zzcsVar.zzd;
            ira iraVar4 = (ira) zzcsVar.zzc;
            zzch zzchVar3 = zzcsVar.zzi;
            zzbi zzbiVar3 = zzcsVar.zzj;
            String str3 = zzcsVar.zzh;
            zzcv zzcvVar2 = (zzcv) zzcsVar.zza;
            opd.throwOnFailure(objZzj);
            zzchVar2 = zzchVar3;
            zzbiVar2 = zzbiVar3;
            zzcvVar = zzcvVar2;
            iraVar = iraVar4;
            str2 = str3;
            j2 = j3;
            if (!t08.areEqual(zzchVar2, zzch.zza)) {
                if (t08.areEqual(zzchVar2, zzch.zzb)) {
                    i2 = 4;
                } else {
                    i = 2;
                }
                zzct zzctVar = new zzct(zzcvVar, str2, j2, null, zzbiVar2, zzchVar2, null);
                zzcsVar.zza = iraVar;
                zzcsVar.zzh = null;
                zzcsVar.zzb = null;
                zzcsVar.zzj = null;
                zzcsVar.zzi = null;
                zzcsVar.zzc = null;
                zzcsVar.zzg = 2;
                objZzj = zzcvVar.zzj(str2, i, zzctVar, zzcsVar);
                if (objZzj != coroutine_suspended) {
                    iraVar2 = iraVar;
                    zzdc zzdcVar2 = (zzdc) objZzj;
                    iraVar2.unlock(null);
                    return zzdcVar2;
                }
                return coroutine_suspended;
            }
            i2 = 3;
            i = i2;
            zzct zzctVar2 = new zzct(zzcvVar, str2, j2, null, zzbiVar2, zzchVar2, null);
            zzcsVar.zza = iraVar;
            zzcsVar.zzh = null;
            zzcsVar.zzb = null;
            zzcsVar.zzj = null;
            zzcsVar.zzi = null;
            zzcsVar.zzc = null;
            zzcsVar.zzg = 2;
            objZzj = zzcvVar.zzj(str2, i, zzctVar2, zzcsVar);
            if (objZzj != coroutine_suspended) {
                iraVar2 = iraVar;
                zzdc zzdcVar3 = (zzdc) objZzj;
                iraVar2.unlock(null);
                return zzdcVar3;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            iraVar2 = iraVar;
            iraVar2.unlock(null);
            throw th;
        }
    }
}
