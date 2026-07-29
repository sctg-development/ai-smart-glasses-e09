package com.google.android.recaptcha.internal;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.recaptcha.RecaptchaAction;
import defpackage.d92;
import defpackage.dza;
import defpackage.jl0;
import defpackage.k1b;
import defpackage.kcg;
import defpackage.kk8;
import defpackage.lpd;
import defpackage.mf1;
import defpackage.mm8;
import defpackage.og9;
import defpackage.opd;
import defpackage.pcg;
import defpackage.rtg;
import defpackage.t08;
import defpackage.u1h;
import defpackage.u82;
import defpackage.uy2;
import defpackage.w08;
import defpackage.x68;
import defpackage.xge;
import defpackage.y6d;
import defpackage.z68;
import defpackage.zvb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdt {

    @dza
    private final String zza;

    @dza
    private final zzek zzb;

    @dza
    private final zzl zzc;

    @dza
    private final kk8 zzd;

    @dza
    private final kk8 zze;

    @dza
    private final kk8 zzf;

    @dza
    private final kk8 zzg;

    @dza
    private final kk8 zzh;

    @dza
    private final zzbi zzi;

    public zzdt(@dza String str, @dza zzbi zzbiVar, @dza zzek zzekVar, @dza zzl zzlVar) {
        this.zza = str;
        this.zzi = zzbiVar;
        this.zzb = zzekVar;
        this.zzc = zzlVar;
        int i = zzav.zza;
        this.zzd = mm8.lazy(zzdm.zza);
        this.zze = mm8.lazy(zzdn.zza);
        this.zzf = mm8.lazy(zzdo.zza);
        this.zzg = mm8.lazy(zzdp.zza);
        this.zzh = mm8.lazy(zzdq.zza);
    }

    public static final /* synthetic */ zzbr zzd(zzdt zzdtVar) {
        return (zzbr) zzdtVar.zze.getValue();
    }

    public static final /* synthetic */ zzff zzg(zzdt zzdtVar) {
        return (zzff) zzdtVar.zzd.getValue();
    }

    public static final /* synthetic */ zzfj zzh(zzdt zzdtVar) {
        return (zzfj) zzdtVar.zzg.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application zzr() {
        return (Application) this.zzh.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbd zzs(Exception exc, zzbd zzbdVar) {
        return !zzx() ? new zzbd(zzbb.zzc, zzba.zzao, exc.getMessage()) : zzbdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzbf zzt() {
        return (zzbf) this.zzf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzek zzu(String str) {
        zzek zzekVarZza = this.zzb.zza();
        zzekVarZza.zzc(str);
        return zzekVarZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzv(zzsc zzscVar, long j, uy2 uy2Var) throws Throwable {
        zzdj zzdjVar;
        Object objZzc;
        zzdt zzdtVar;
        if (uy2Var instanceof zzdj) {
            zzdjVar = (zzdj) uy2Var;
            int i = zzdjVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdjVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdjVar = new zzdj(this, uy2Var);
            }
        } else {
            zzdjVar = new zzdj(this, uy2Var);
        }
        Object obj = zzdjVar.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzdjVar.zzd;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            zzy(zzscVar.zzO());
            Iterator it = zzw().iterator();
            while (it.hasNext()) {
                this.zzc.zzf((zze) it.next());
            }
            zzl zzlVar = this.zzc;
            zzek zzekVar = this.zzb;
            zzdjVar.zza = this;
            zzdjVar.zzd = 1;
            objZzc = zzlVar.zzc(j, zzscVar, zzekVar, zzdjVar);
            if (objZzc != coroutine_suspended) {
                zzdtVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable th = (Throwable) zzdjVar.zza;
            opd.throwOnFailure(obj);
            throw th;
        }
        zzdtVar = (zzdt) zzdjVar.zza;
        opd.throwOnFailure(obj);
        objZzc = ((lpd) obj).m3134unboximpl();
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objZzc);
        if (thM3128exceptionOrNullimpl == null) {
            return u1h.a;
        }
        z68.cancelChildren$default(zzdtVar.zzi.zzd().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        List list = xge.toList(x68.getJob(zzdtVar.zzi.zzd().getCoroutineContext()).getChildren());
        zzdjVar.zza = thM3128exceptionOrNullimpl;
        zzdjVar.zzd = 2;
        if (jl0.joinAll(list, zzdjVar) != coroutine_suspended) {
            throw thM3128exceptionOrNullimpl;
        }
        return coroutine_suspended;
    }

    private final List zzw() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzv(zzr(), this.zzb.zza(), this.zzi, null, 8, null));
        arrayList.add(new zzja(this.zzb, this.zzi));
        return d92.toList(arrayList);
    }

    private final boolean zzx() {
        NetworkCapabilities networkCapabilities;
        int i = zzav.zza;
        try {
            Object systemService = zzr().getSystemService("connectivity");
            t08.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static final void zzy(String str) throws zzbd {
        try {
            zzrv zzrvVarZzj = zzrv.zzj(zzbt.zza(str));
            int i = zzav.zza;
            ((zzfu) mm8.lazy(zzde.zza).getValue()).zza(zzrvVarZzj);
        } catch (Exception e) {
            throw new zzbd(zzbb.zzl, zzba.zzan, e.getMessage());
        }
    }

    @dza
    public final zzsp zzi(@dza RecaptchaAction recaptchaAction, @dza zzsi zzsiVar, @dza zzsc zzscVar) {
        zzso zzsoVarZzf = zzsp.zzf();
        zzsoVarZzf.zzs(this.zza);
        zzsoVarZzf.zze(recaptchaAction.getAction());
        zzsoVarZzf.zzf(zzscVar.zzN());
        zzsoVarZzf.zzq(zzscVar.zzM());
        zzsoVarZzf.zzr(zzsiVar);
        return (zzsp) zzsoVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zzl(@dza String str, long j, @dza uy2 uy2Var) throws zzbd {
        zzdd zzddVar;
        Exception e;
        zzen zzenVar;
        kcg e2;
        zzbd e3;
        if (uy2Var instanceof zzdd) {
            zzddVar = (zzdd) uy2Var;
            int i = zzddVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzddVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzddVar = new zzdd(this, uy2Var);
            }
        } else {
            zzddVar = new zzdd(this, uy2Var);
        }
        Object obj = zzddVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzddVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            zzen zzenVarZzf = zzu(str).zzf(27);
            try {
                zzl zzlVar = this.zzc;
                zzddVar.zzd = zzenVarZzf;
                zzddVar.zzc = 1;
                Object objZzb = zzlVar.zzb(str, j, zzddVar);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objZzb;
                zzenVar = zzenVarZzf;
            } catch (zzbd e4) {
                e3 = e4;
                zzenVar = zzenVarZzf;
                zzenVar.zzb(e3);
                throw e3;
            } catch (kcg e5) {
                e2 = e5;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzb, e2.getMessage());
                zzenVar.zzb(zzbdVar);
                throw zzbdVar;
            } catch (Exception e6) {
                e = e6;
                zzenVar = zzenVarZzf;
                zzbd zzbdVar2 = new zzbd(zzbb.zzb, zzba.zzaa, e.getMessage());
                zzenVar.zzb(zzbdVar2);
                throw zzbdVar2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzenVar = zzddVar.zzd;
            try {
                opd.throwOnFailure(obj);
            } catch (zzbd e7) {
                e3 = e7;
                zzenVar.zzb(e3);
                throw e3;
            } catch (kcg e8) {
                e2 = e8;
                zzbd zzbdVar3 = new zzbd(zzbb.zzb, zzba.zzb, e2.getMessage());
                zzenVar.zzb(zzbdVar3);
                throw zzbdVar3;
            } catch (Exception e9) {
                e = e9;
                zzbd zzbdVar4 = new zzbd(zzbb.zzb, zzba.zzaa, e.getMessage());
                zzenVar.zzb(zzbdVar4);
                throw zzbdVar4;
            }
        }
        zzsi zzsiVar = (zzsi) obj;
        zzenVar.zza();
        return zzsiVar;
    }

    @k1b
    public final Object zzm(@dza zzsp zzspVar, @dza String str, long j, @dza uy2 uy2Var) {
        return mf1.withContext(this.zzi.zza().getCoroutineContext(), new zzdg(this, str, j, zzspVar, null), uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zzn(@dza zzsc zzscVar, long j, @dza uy2 uy2Var) throws zzbd {
        zzdk zzdkVar;
        if (uy2Var instanceof zzdk) {
            zzdkVar = (zzdk) uy2Var;
            int i = zzdkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdkVar = new zzdk(this, uy2Var);
            }
        } else {
            zzdkVar = new zzdk(this, uy2Var);
        }
        Object obj = zzdkVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzdkVar.zzc;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                zzdl zzdlVar = new zzdl(this, zzscVar, j, null);
                zzdkVar.zzc = 1;
                if (pcg.withTimeout(j, zzdlVar, zzdkVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        } catch (zzbd e) {
            throw e;
        } catch (kcg e2) {
            throw new zzbd(zzbb.zzb, zzba.zzb, e2.getMessage());
        } catch (Exception e3) {
            throw new zzbd(zzbb.zzb, zzba.zzap, e3.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zzo(long j, @dza uy2 uy2Var) throws zzbd {
        zzdr zzdrVar;
        zzdt zzdtVar;
        Exception e;
        zzen zzenVar;
        kcg e2;
        zzbd e3;
        if (uy2Var instanceof zzdr) {
            zzdrVar = (zzdr) uy2Var;
            int i = zzdrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdrVar = new zzdr(this, uy2Var);
            }
        } else {
            zzdrVar = new zzdr(this, uy2Var);
        }
        Object obj = zzdrVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzdrVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            zzen zzenVarZzf = this.zzb.zzf(22);
            try {
                zzds zzdsVar = new zzds(this, zzenVarZzf, null);
                zzdrVar.zzd = this;
                zzdrVar.zze = zzenVarZzf;
                zzdrVar.zzc = 1;
                Object objWithTimeout = pcg.withTimeout(j, zzdsVar, zzdrVar);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzdtVar = this;
                obj = objWithTimeout;
                zzenVar = zzenVarZzf;
            } catch (zzbd e4) {
                zzdtVar = this;
                e3 = e4;
                zzenVar = zzenVarZzf;
                if (t08.areEqual(e3.zzb(), zzbb.zzc)) {
                    e3 = zzdtVar.zzs(e3, e3);
                }
                zzenVar.zzb(e3);
                throw e3;
            } catch (kcg e5) {
                zzdtVar = this;
                e2 = e5;
                zzenVar = zzenVarZzf;
                zzbd zzbdVarZzs = zzdtVar.zzs(e2, new zzbd(zzbb.zzc, zzba.zzb, e2.getMessage()));
                zzenVar.zzb(zzbdVarZzs);
                throw zzbdVarZzs;
            } catch (Exception e6) {
                zzdtVar = this;
                e = e6;
                zzenVar = zzenVarZzf;
                zzbd zzbdVarZzs2 = zzdtVar.zzs(e, new zzbd(zzbb.zzc, zzba.zzaw, e.getMessage()));
                zzenVar.zzb(zzbdVarZzs2);
                throw zzbdVarZzs2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzenVar = zzdrVar.zze;
            zzdtVar = zzdrVar.zzd;
            try {
                opd.throwOnFailure(obj);
            } catch (zzbd e7) {
                e3 = e7;
                if (t08.areEqual(e3.zzb(), zzbb.zzc)) {
                    e3 = zzdtVar.zzs(e3, e3);
                }
                zzenVar.zzb(e3);
                throw e3;
            } catch (kcg e8) {
                e2 = e8;
                zzbd zzbdVarZzs3 = zzdtVar.zzs(e2, new zzbd(zzbb.zzc, zzba.zzb, e2.getMessage()));
                zzenVar.zzb(zzbdVarZzs3);
                throw zzbdVarZzs3;
            } catch (Exception e9) {
                e = e9;
                zzbd zzbdVarZzs4 = zzdtVar.zzs(e, new zzbd(zzbb.zzc, zzba.zzaw, e.getMessage()));
                zzenVar.zzb(zzbdVarZzs4);
                throw zzbdVarZzs4;
            }
        }
        return (zzsc) obj;
    }

    public final void zzq(@dza String str, @dza zzsr zzsrVar) {
        zzen zzenVarZzf = zzu(str).zzf(29);
        try {
            List<zzst> listZzk = zzsrVar.zzk();
            LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(listZzk, 10)), 16));
            for (zzst zzstVar : listZzk) {
                zvb zvbVar = rtg.to(zzstVar.zzg(), zzstVar.zzi());
                linkedHashMap.put(zvbVar.getFirst(), zvbVar.getSecond());
            }
            zzt().zzb(linkedHashMap);
            this.zzc.zzg(zzsrVar);
            zzenVarZzf.zza();
        } catch (zzbd e) {
            zzenVarZzf.zzb(e);
        } catch (Exception e2) {
            zzenVarZzf.zzb(new zzbd(zzbb.zzb, zzba.zzas, e2.getMessage()));
        }
    }
}
