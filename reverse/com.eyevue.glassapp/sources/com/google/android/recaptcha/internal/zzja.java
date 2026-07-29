package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import defpackage.d92;
import defpackage.dh3;
import defpackage.dza;
import defpackage.fb1;
import defpackage.ff2;
import defpackage.hf2;
import defpackage.k1b;
import defpackage.kcg;
import defpackage.kk8;
import defpackage.lpd;
import defpackage.mf1;
import defpackage.mm8;
import defpackage.of1;
import defpackage.opd;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzja extends zze {
    public ff2 zza;
    public zzfo zzb;

    @dza
    private final zzek zzc;
    private zzsc zzf;

    @dza
    private final zzek zzj;

    @dza
    private final kk8 zzk;

    @dza
    private final kk8 zzl;

    @dza
    private final kk8 zzm;

    @dza
    private final kk8 zzn;

    @dza
    private final kk8 zzo;

    @k1b
    private zzen zzp;

    @dza
    private final zzbi zzq;

    @dza
    private final Map zzd = zzjb.zza();

    @dza
    private final Map zze = new LinkedHashMap();

    @dza
    private final zzcb zzg = new zzcb(zzje.zza);

    @dza
    private final zzjh zzh = zzjh.zzc();

    @dza
    private final zzij zzi = new zzij(this);

    public zzja(@dza zzek zzekVar, @dza zzbi zzbiVar) {
        this.zzc = zzekVar;
        this.zzq = zzbiVar;
        zzek zzekVarZza = zzekVar.zza();
        zzekVarZza.zzc(zzekVar.zzd());
        this.zzj = zzekVarZza;
        int i = zzav.zza;
        this.zzk = mm8.lazy(zzis.zza);
        this.zzl = mm8.lazy(zzit.zza);
        this.zzm = mm8.lazy(zziu.zza);
        this.zzn = mm8.lazy(zziv.zza);
        this.zzo = mm8.lazy(zziw.zza);
    }

    private final Application zzD() {
        return (Application) this.zzo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzE(zzsc zzscVar, uy2 uy2Var) {
        zzim zzimVar;
        zzbd e;
        zzja zzjaVar;
        if (uy2Var instanceof zzim) {
            zzimVar = (zzim) uy2Var;
            int i = zzimVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzimVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzimVar = new zzim(this, uy2Var);
            }
        } else {
            zzimVar = new zzim(this, uy2Var);
        }
        Object objZzd = zzimVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzimVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objZzd);
            try {
                zzff zzffVar = (zzff) this.zzn.getValue();
                zzek zzekVar = this.zzj;
                zzimVar.zzd = this;
                zzimVar.zzc = 1;
                objZzd = zzffVar.zzd(zzscVar, zzekVar, zzimVar);
                if (objZzd == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzjaVar = this;
            } catch (zzbd e2) {
                e = e2;
                zzjaVar = this;
                zzjaVar.zzA().completeExceptionally(e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzjaVar = zzimVar.zzd;
            try {
                opd.throwOnFailure(objZzd);
            } catch (zzbd e3) {
                e = e3;
                zzjaVar.zzA().completeExceptionally(e);
            }
        }
        of1.launch$default(zzjaVar.zzq.zzb(), null, null, new zzin(zzjaVar, (String) objZzd, null), 3, null);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzF(String str, uy2 uy2Var) {
        zzio zzioVar;
        zzja zzjaVar;
        String str2;
        String str3;
        zzbd zzbdVar;
        zzen zzenVar;
        if (uy2Var instanceof zzio) {
            zzioVar = (zzio) uy2Var;
            int i = zzioVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzioVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzioVar = new zzio(this, uy2Var);
            }
        } else {
            zzioVar = new zzio(this, uy2Var);
        }
        Object obj = zzioVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzioVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            this.zzp = this.zzj.zzf(26);
            try {
                String strZza = ((zzbr) this.zzl.getValue()).zza();
                zzioVar.zzd = this;
                zzioVar.zze = str;
                zzioVar.zzf = strZza;
                zzioVar.zzc = 1;
                Object objZzw = zzw(zzioVar);
                if (objZzw == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                str3 = strZza;
                obj = objZzw;
                zzjaVar = this;
            } catch (Exception e) {
                e = e;
                zzjaVar = this;
                zzbdVar = new zzbd(zzbb.zzb, zzba.zzU, e.getMessage());
                zzenVar = zzjaVar.zzp;
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVar);
                }
                zzjaVar.zzp = null;
                zzjaVar.zzA().completeExceptionally(zzbdVar);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = zzioVar.zzf;
            String str5 = zzioVar.zze;
            zzjaVar = zzioVar.zzd;
            try {
                opd.throwOnFailure(obj);
                str3 = str4;
                str2 = str5;
            } catch (Exception e2) {
                e = e2;
                zzbdVar = new zzbd(zzbb.zzb, zzba.zzU, e.getMessage());
                zzenVar = zzjaVar.zzp;
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVar);
                }
                zzjaVar.zzp = null;
                zzjaVar.zzA().completeExceptionally(zzbdVar);
            }
        }
        ((WebView) obj).loadDataWithBaseURL(str3, str2, "text/html", dh3.c, null);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzG(String str, uy2 uy2Var) {
        zzix zzixVar;
        zzja zzjaVar;
        zzja zzjaVar2;
        if (uy2Var instanceof zzix) {
            zzixVar = (zzix) uy2Var;
            int i = zzixVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzixVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzixVar = new zzix(this, uy2Var);
            }
        } else {
            zzixVar = new zzix(this, uy2Var);
        }
        Object objZzb = zzixVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzixVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objZzb);
            zzcb zzcbVar = this.zzg;
            zzje[] zzjeVarArr = {zzje.zzd, zzje.zzc, zzje.zzb};
            zzixVar.zzd = this;
            zzixVar.zze = str;
            zzixVar.zzc = 1;
            objZzb = zzcbVar.zzb(zzjeVarArr, zzixVar);
            if (objZzb != coroutine_suspended) {
                zzjaVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = zzixVar.zze;
            zzjaVar = zzixVar.zzd;
            opd.throwOnFailure(objZzb);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzixVar.zze;
            zzjaVar2 = zzixVar.zzd;
            opd.throwOnFailure(objZzb);
        }
        zzjaVar2.zza = hf2.CompletableDeferred$default(null, 1, null);
        zzek zzekVar = zzjaVar2.zzj;
        zzekVar.zzc(str);
        of1.launch$default(zzjaVar2.zzq.zza(), null, null, new zziz(zzjaVar2, zzekVar.zzf(42), null), 3, null);
        return u1h.a;
        if (((Boolean) objZzb).booleanValue()) {
            return u1h.a;
        }
        zzcb zzcbVar2 = zzjaVar.zzg;
        zzje zzjeVar = zzje.zzb;
        zzixVar.zzd = zzjaVar;
        zzixVar.zze = str;
        zzixVar.zzc = 2;
        if (zzcbVar2.zzc(zzjeVar, zzixVar) != coroutine_suspended) {
            zzjaVar2 = zzjaVar;
            zzjaVar2.zza = hf2.CompletableDeferred$default(null, 1, null);
            zzek zzekVar2 = zzjaVar2.zzj;
            zzekVar2.zzc(str);
            of1.launch$default(zzjaVar2.zzq.zza(), null, null, new zziz(zzjaVar2, zzekVar2.zzf(42), null), 3, null);
            return u1h.a;
        }
        return coroutine_suspended;
    }

    public static final /* synthetic */ zzfk zzp(zzja zzjaVar) {
        return (zzfk) zzjaVar.zzm.getValue();
    }

    @dza
    public final ff2 zzA() {
        ff2 ff2Var = this.zza;
        if (ff2Var != null) {
            return ff2Var;
        }
        return null;
    }

    @dza
    public final zzft zzC(@dza zzsc zzscVar, @dza zzcg zzcgVar, @dza WebView webView) {
        zzfw zzfwVar = new zzfw(webView, this.zzq.zzb());
        zzhy zzhyVar = new zzhy();
        zzhyVar.zzb(d92.toLongArray(zzscVar.zzP()));
        zzgf zzgfVar = new zzgf(zzfwVar, zzcgVar, new zzbo());
        zzhz zzhzVar = new zzhz(zzhyVar, new zzhw());
        zzgfVar.zze(3, zzD());
        zzgfVar.zze(5, zzig.zza());
        zzgfVar.zze(6, new zzia(zzD()));
        zzgfVar.zze(7, new zzic());
        zzgfVar.zze(8, new zzii(zzD()));
        zzgfVar.zze(9, new zzid(zzD()));
        zzgfVar.zze(10, new zzib(zzD()));
        return new zzft(this.zzq.zzd(), zzgfVar, zzhzVar, zzfn.zza());
    }

    @Override // com.google.android.recaptcha.internal.zze
    @dza
    public final zzen zza(@dza String str) {
        zzek zzekVar = this.zzc;
        zzekVar.zzc(str);
        return zzekVar.zzf(33);
    }

    @Override // com.google.android.recaptcha.internal.zze
    @dza
    public final zzen zzb() {
        zzek zzekVar = this.zzc;
        zzekVar.zzc(zzekVar.zzd());
        return zzekVar.zzf(32);
    }

    @Override // com.google.android.recaptcha.internal.zze
    @k1b
    public final Object zzd(@dza String str, @dza uy2 uy2Var) {
        zzsh zzshVarZzf = zzsi.zzf();
        zzshVarZzf.zze(str);
        return zzshVarZzf.zzk();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0178  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.google.android.recaptcha.internal.zze
    @k1b
    public final Object zzf(@dza String str, @dza uy2 uy2Var) {
        zzip zzipVar;
        String str2;
        zzja zzjaVar;
        zzja zzjaVar2;
        zzja zzjaVar3;
        String str3;
        zzja zzjaVar4;
        ff2 ff2VarZzA;
        zzja zzjaVar5;
        zzbd zzbdVarZza;
        ff2 ff2Var;
        if (uy2Var instanceof zzip) {
            zzipVar = (zzip) uy2Var;
            int i = zzipVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzipVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzipVar = new zzip(this, uy2Var);
            }
        } else {
            zzipVar = new zzip(this, uy2Var);
        }
        Object objZza = zzipVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzipVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objZza);
            zzcb zzcbVar = this.zzg;
            zzje zzjeVar = zzje.zzd;
            zzipVar.zzd = this;
            zzipVar.zze = str;
            zzipVar.zzc = 1;
            objZza = zzcbVar.zza(zzjeVar, zzipVar);
            if (objZza != coroutine_suspended) {
                str2 = str;
                zzjaVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                str2 = zzipVar.zze;
                zzjaVar2 = zzipVar.zzd;
                opd.throwOnFailure(objZza);
                if (!((Boolean) objZza).booleanValue()) {
                    zzipVar.zzd = zzjaVar2;
                    zzipVar.zze = str2;
                    zzipVar.zzc = 3;
                    if (zzjaVar2.zzG(str2, zzipVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                zzjaVar3 = zzjaVar2;
                ff2VarZzA = zzjaVar3.zzA();
                zzipVar.zzd = zzjaVar3;
                zzipVar.zze = str2;
                zzipVar.zzc = 4;
                if (ff2VarZzA.await(zzipVar) != coroutine_suspended) {
                    zzjaVar5 = zzjaVar3;
                    ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
                    zzjaVar5.zze.put(str2, ff2VarCompletableDeferred$default);
                    zztp zztpVarZzf = zztq.zzf();
                    zztpVarZzf.zze(str2);
                    byte[] bArrZzd = ((zztq) zztpVarZzf.zzk()).zzd();
                    of1.launch$default(zzjaVar5.zzq.zzb(), null, null, new zziq(zzjaVar5, zzkh.zzh().zzi(bArrZzd, 0, bArrZzd.length), null), 3, null);
                    zzipVar.zzd = zzjaVar5;
                    zzipVar.zze = str2;
                    zzipVar.zzc = 5;
                    objZza = ff2VarCompletableDeferred$default.await(zzipVar);
                    if (objZza != coroutine_suspended) {
                        str3 = str2;
                        zzjaVar4 = zzjaVar5;
                        zzsi zzsiVar = (zzsi) objZza;
                        zzsh zzshVarZzf = zzsi.zzf();
                        zzshVarZzf.zze(str3);
                        zzsl zzslVarZzf = zzsm.zzf();
                        zzslVarZzf.zze(zzsiVar.zzl());
                        zzshVarZzf.zzq(zzslVarZzf);
                        zzsj zzsjVarZzf = zzsk.zzf();
                        zzsjVarZzf.zze(zzsiVar.zzj());
                        zzsjVarZzf.zzf(zzsiVar.zzM());
                        zzshVarZzf.zzr(zzsjVarZzf);
                        lpd.a aVar = lpd.b;
                        return lpd.m3125constructorimpl(zzshVarZzf.zzk());
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                str2 = zzipVar.zze;
                zzjaVar3 = zzipVar.zzd;
                opd.throwOnFailure(objZza);
                try {
                    ff2VarZzA = zzjaVar3.zzA();
                    zzipVar.zzd = zzjaVar3;
                    zzipVar.zze = str2;
                    zzipVar.zzc = 4;
                    if (ff2VarZzA.await(zzipVar) != coroutine_suspended) {
                        zzjaVar5 = zzjaVar3;
                        ff2 ff2VarCompletableDeferred$default2 = hf2.CompletableDeferred$default(null, 1, null);
                        zzjaVar5.zze.put(str2, ff2VarCompletableDeferred$default2);
                        zztp zztpVarZzf2 = zztq.zzf();
                        zztpVarZzf2.zze(str2);
                        byte[] bArrZzd2 = ((zztq) zztpVarZzf2.zzk()).zzd();
                        of1.launch$default(zzjaVar5.zzq.zzb(), null, null, new zziq(zzjaVar5, zzkh.zzh().zzi(bArrZzd2, 0, bArrZzd2.length), null), 3, null);
                        zzipVar.zzd = zzjaVar5;
                        zzipVar.zze = str2;
                        zzipVar.zzc = 5;
                        objZza = ff2VarCompletableDeferred$default2.await(zzipVar);
                        if (objZza != coroutine_suspended) {
                            str3 = str2;
                            zzjaVar4 = zzjaVar5;
                            zzsi zzsiVar2 = (zzsi) objZza;
                            zzsh zzshVarZzf2 = zzsi.zzf();
                            zzshVarZzf2.zze(str3);
                            zzsl zzslVarZzf2 = zzsm.zzf();
                            zzslVarZzf2.zze(zzsiVar2.zzl());
                            zzshVarZzf2.zzq(zzslVarZzf2);
                            zzsj zzsjVarZzf2 = zzsk.zzf();
                            zzsjVarZzf2.zze(zzsiVar2.zzj());
                            zzsjVarZzf2.zzf(zzsiVar2.zzM());
                            zzshVarZzf2.zzr(zzsjVarZzf2);
                            lpd.a aVar2 = lpd.b;
                            return lpd.m3125constructorimpl(zzshVarZzf2.zzk());
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    str3 = str2;
                    zzjaVar4 = zzjaVar3;
                    zzbdVarZza = zzf.zza(e, new zzbd(zzbb.zzb, zzba.zzW, e.getMessage()));
                    ff2Var = (ff2) zzjaVar4.zze.remove(str3);
                    if (ff2Var != null) {
                        fb1.boxBoolean(ff2Var.completeExceptionally(zzbdVarZza));
                    }
                    lpd.a aVar3 = lpd.b;
                    return lpd.m3125constructorimpl(opd.createFailure(zzbdVarZza));
                }
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = zzipVar.zze;
                zzjaVar4 = zzipVar.zzd;
                try {
                    opd.throwOnFailure(objZza);
                    zzsi zzsiVar3 = (zzsi) objZza;
                    zzsh zzshVarZzf3 = zzsi.zzf();
                    zzshVarZzf3.zze(str3);
                    zzsl zzslVarZzf3 = zzsm.zzf();
                    zzslVarZzf3.zze(zzsiVar3.zzl());
                    zzshVarZzf3.zzq(zzslVarZzf3);
                    zzsj zzsjVarZzf3 = zzsk.zzf();
                    zzsjVarZzf3.zze(zzsiVar3.zzj());
                    zzsjVarZzf3.zzf(zzsiVar3.zzM());
                    zzshVarZzf3.zzr(zzsjVarZzf3);
                    lpd.a aVar4 = lpd.b;
                    return lpd.m3125constructorimpl(zzshVarZzf3.zzk());
                } catch (Exception e2) {
                    e = e2;
                    zzbdVarZza = zzf.zza(e, new zzbd(zzbb.zzb, zzba.zzW, e.getMessage()));
                    ff2Var = (ff2) zzjaVar4.zze.remove(str3);
                    if (ff2Var != null) {
                        fb1.boxBoolean(ff2Var.completeExceptionally(zzbdVarZza));
                    }
                    lpd.a aVar5 = lpd.b;
                    return lpd.m3125constructorimpl(opd.createFailure(zzbdVarZza));
                }
            }
            str2 = zzipVar.zze;
            zzjaVar5 = zzipVar.zzd;
            try {
                opd.throwOnFailure(objZza);
                ff2 ff2VarCompletableDeferred$default3 = hf2.CompletableDeferred$default(null, 1, null);
                zzjaVar5.zze.put(str2, ff2VarCompletableDeferred$default3);
                zztp zztpVarZzf3 = zztq.zzf();
                zztpVarZzf3.zze(str2);
                byte[] bArrZzd3 = ((zztq) zztpVarZzf3.zzk()).zzd();
                of1.launch$default(zzjaVar5.zzq.zzb(), null, null, new zziq(zzjaVar5, zzkh.zzh().zzi(bArrZzd3, 0, bArrZzd3.length), null), 3, null);
                zzipVar.zzd = zzjaVar5;
                zzipVar.zze = str2;
                zzipVar.zzc = 5;
                objZza = ff2VarCompletableDeferred$default3.await(zzipVar);
                if (objZza != coroutine_suspended) {
                    str3 = str2;
                    zzjaVar4 = zzjaVar5;
                    zzsi zzsiVar4 = (zzsi) objZza;
                    zzsh zzshVarZzf4 = zzsi.zzf();
                    zzshVarZzf4.zze(str3);
                    zzsl zzslVarZzf4 = zzsm.zzf();
                    zzslVarZzf4.zze(zzsiVar4.zzl());
                    zzshVarZzf4.zzq(zzslVarZzf4);
                    zzsj zzsjVarZzf4 = zzsk.zzf();
                    zzsjVarZzf4.zze(zzsiVar4.zzj());
                    zzsjVarZzf4.zzf(zzsiVar4.zzM());
                    zzshVarZzf4.zzr(zzsjVarZzf4);
                    lpd.a aVar6 = lpd.b;
                    return lpd.m3125constructorimpl(zzshVarZzf4.zzk());
                }
                return coroutine_suspended;
            } catch (Exception e3) {
                e = e3;
                str3 = str2;
                zzjaVar4 = zzjaVar5;
                zzbdVarZza = zzf.zza(e, new zzbd(zzbb.zzb, zzba.zzW, e.getMessage()));
                ff2Var = (ff2) zzjaVar4.zze.remove(str3);
                if (ff2Var != null) {
                    fb1.boxBoolean(ff2Var.completeExceptionally(zzbdVarZza));
                }
                lpd.a aVar7 = lpd.b;
                return lpd.m3125constructorimpl(opd.createFailure(zzbdVarZza));
            }
        }
        str2 = zzipVar.zze;
        zzjaVar = zzipVar.zzd;
        opd.throwOnFailure(objZza);
        if (((Boolean) objZza).booleanValue()) {
            zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzav, null);
            lpd.a aVar8 = lpd.b;
            return lpd.m3125constructorimpl(opd.createFailure(zzbdVar));
        }
        zzcb zzcbVar2 = zzjaVar.zzg;
        zzje zzjeVar2 = zzje.zzc;
        zzipVar.zzd = zzjaVar;
        zzipVar.zze = str2;
        zzipVar.zzc = 2;
        objZza = zzcbVar2.zza(zzjeVar2, zzipVar);
        if (objZza != coroutine_suspended) {
            zzjaVar2 = zzjaVar;
            if (!((Boolean) objZza).booleanValue()) {
                zzipVar.zzd = zzjaVar2;
                zzipVar.zze = str2;
                zzipVar.zzc = 3;
                if (zzjaVar2.zzG(str2, zzipVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            zzjaVar3 = zzjaVar2;
            ff2VarZzA = zzjaVar3.zzA();
            zzipVar.zzd = zzjaVar3;
            zzipVar.zze = str2;
            zzipVar.zzc = 4;
            if (ff2VarZzA.await(zzipVar) != coroutine_suspended) {
                zzjaVar5 = zzjaVar3;
                ff2 ff2VarCompletableDeferred$default4 = hf2.CompletableDeferred$default(null, 1, null);
                zzjaVar5.zze.put(str2, ff2VarCompletableDeferred$default4);
                zztp zztpVarZzf4 = zztq.zzf();
                zztpVarZzf4.zze(str2);
                byte[] bArrZzd4 = ((zztq) zztpVarZzf4.zzk()).zzd();
                of1.launch$default(zzjaVar5.zzq.zzb(), null, null, new zziq(zzjaVar5, zzkh.zzh().zzi(bArrZzd4, 0, bArrZzd4.length), null), 3, null);
                zzipVar.zzd = zzjaVar5;
                zzipVar.zze = str2;
                zzipVar.zzc = 5;
                objZza = ff2VarCompletableDeferred$default4.await(zzipVar);
                if (objZza != coroutine_suspended) {
                    str3 = str2;
                    zzjaVar4 = zzjaVar5;
                    zzsi zzsiVar5 = (zzsi) objZza;
                    zzsh zzshVarZzf5 = zzsi.zzf();
                    zzshVarZzf5.zze(str3);
                    zzsl zzslVarZzf5 = zzsm.zzf();
                    zzslVarZzf5.zze(zzsiVar5.zzl());
                    zzshVarZzf5.zzq(zzslVarZzf5);
                    zzsj zzsjVarZzf5 = zzsk.zzf();
                    zzsjVarZzf5.zze(zzsiVar5.zzj());
                    zzsjVarZzf5.zzf(zzsiVar5.zzM());
                    zzshVarZzf5.zzr(zzsjVarZzf5);
                    lpd.a aVar9 = lpd.b;
                    return lpd.m3125constructorimpl(zzshVarZzf5.zzk());
                }
            }
            return coroutine_suspended;
        }
        return coroutine_suspended;
    }

    @Override // com.google.android.recaptcha.internal.zze
    @k1b
    public final Object zzg(@dza zzbd zzbdVar, @dza uy2 uy2Var) {
        if (t08.areEqual(zzbdVar.zza(), zzba.zzb)) {
            zzen zzenVar = this.zzp;
            if (zzenVar != null) {
                zzenVar.zzb(zzbdVar);
            }
            this.zzp = null;
        }
        return u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (zzG(r6, r0) != r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r6.zzc(r7, r0) == r1) goto L29;
     */
    @Override // com.google.android.recaptcha.internal.zze
    @defpackage.k1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzh(@defpackage.dza com.google.android.recaptcha.internal.zzsc r6, @defpackage.dza defpackage.uy2 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.google.android.recaptcha.internal.zzir
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.recaptcha.internal.zzir r0 = (com.google.android.recaptcha.internal.zzir) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzir r0 = new com.google.android.recaptcha.internal.zzir
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.zza
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzc
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            defpackage.opd.throwOnFailure(r7)
            goto L5e
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            defpackage.opd.throwOnFailure(r7)
            goto L74
        L38:
            defpackage.opd.throwOnFailure(r7)
            boolean r7 = r6.zzT()
            if (r7 == 0) goto L67
            boolean r7 = r6.zzR()
            if (r7 == 0) goto L67
            boolean r7 = r6.zzQ()
            if (r7 != 0) goto L4e
            goto L67
        L4e:
            r5.zzf = r6
            com.google.android.recaptcha.internal.zzek r6 = r5.zzc
            java.lang.String r6 = r6.zzd()
            r0.zzc = r3
            java.lang.Object r6 = r5.zzG(r6, r0)
            if (r6 == r1) goto L73
        L5e:
            lpd$a r6 = defpackage.lpd.b
            u1h r6 = defpackage.u1h.a
            java.lang.Object r6 = defpackage.lpd.m3125constructorimpl(r6)
            return r6
        L67:
            com.google.android.recaptcha.internal.zzcb r6 = r5.zzg
            com.google.android.recaptcha.internal.zzje r7 = com.google.android.recaptcha.internal.zzje.zzd
            r0.zzc = r4
            java.lang.Object r6 = r6.zzc(r7, r0)
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            lpd$a r6 = defpackage.lpd.b
            com.google.android.recaptcha.internal.zzbd r6 = new com.google.android.recaptcha.internal.zzbd
            com.google.android.recaptcha.internal.zzbb r7 = com.google.android.recaptcha.internal.zzbb.zzb
            com.google.android.recaptcha.internal.zzba r0 = com.google.android.recaptcha.internal.zzba.zzav
            r1 = 0
            r6.<init>(r7, r0, r1)
            java.lang.Object r6 = defpackage.opd.createFailure(r6)
            java.lang.Object r6 = defpackage.lpd.m3125constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzja.zzh(com.google.android.recaptcha.internal.zzsc, uy2):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.zze
    @k1b
    public final Object zzi(@dza String str, long j, @dza Exception exc, @dza uy2 uy2Var) {
        exc.getMessage();
        ff2 ff2Var = (ff2) this.zze.remove(str);
        if (ff2Var != null) {
            fb1.boxBoolean(ff2Var.completeExceptionally(exc));
        }
        return u1h.a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    @k1b
    public final Object zzj(@dza Exception exc, @dza uy2 uy2Var) {
        return ((exc instanceof kcg) && this.zzi.zza() == null) ? new zzbd(zzbb.zzc, zzba.zzH, null) : zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzV, exc.getMessage()));
    }

    @dza
    public final zzcb zzm() {
        return this.zzg;
    }

    @dza
    public final zzij zzq() {
        return this.zzi;
    }

    @k1b
    public final Object zzw(@dza uy2 uy2Var) {
        return mf1.withContext(this.zzq.zzb().getCoroutineContext(), new zzjc((zzjd) this.zzk.getValue(), zzD(), null), uy2Var);
    }

    @k1b
    public final Object zzx(@dza uy2 uy2Var) {
        Object objWithContext = mf1.withContext(this.zzq.zzb().getCoroutineContext(), new zzil(this, null), uy2Var);
        return objWithContext == w08.getCOROUTINE_SUSPENDED() ? objWithContext : u1h.a;
    }
}
