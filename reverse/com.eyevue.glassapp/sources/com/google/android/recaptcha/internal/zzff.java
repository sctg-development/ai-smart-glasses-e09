package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaException;
import defpackage.dza;
import defpackage.k1b;
import defpackage.kk8;
import defpackage.mm8;
import defpackage.s13;
import defpackage.ulf;
import defpackage.uy2;

/* JADX INFO: loaded from: classes4.dex */
public final class zzff {

    @dza
    private final kk8 zza;

    @dza
    private final kk8 zzb;

    @dza
    private final kk8 zzc;

    public zzff() {
        int i = zzav.zza;
        this.zza = mm8.lazy(zzfc.zza);
        this.zzb = mm8.lazy(zzfd.zza);
        this.zzc = mm8.lazy(zzfe.zza);
    }

    public static final /* synthetic */ zzfk zzb(zzff zzffVar) {
        return (zzfk) zzffVar.zza.getValue();
    }

    public static /* synthetic */ Object zze(zzff zzffVar, zzsc zzscVar, zzek zzekVar, uy2 uy2Var) throws Exception {
        try {
            String strZzl = zzscVar.zzl();
            String strZzM = zzscVar.zzM();
            zzaq zzaqVarZzf = zzffVar.zzf();
            String strZzb = null;
            if (zzaqVarZzf != null && zzaqVarZzf.zzd(strZzM)) {
                zzen zzenVarZzf = zzekVar.zzf(25);
                try {
                    String strZza = zzffVar.zzf().zza(strZzM);
                    if (strZza != null) {
                        zzenVarZzf.zza();
                        strZzb = strZza;
                    } else {
                        zzenVarZzf.zzb(new zzbd(zzbb.zzk, zzba.zzS, null));
                    }
                } catch (Exception e) {
                    zzenVarZzf.zzb(new zzbd(zzbb.zzk, zzba.zzR, e.getMessage()));
                }
            }
            if (strZzb == null) {
                zzaq zzaqVarZzf2 = zzffVar.zzf();
                if (zzaqVarZzf2 != null) {
                    zzaqVarZzf2.zzb();
                }
                zzen zzenVarZzf2 = zzekVar.zzf(23);
                try {
                    strZzb = zzffVar.zzg().zzb(strZzl);
                    zzenVarZzf2.zza();
                    zzen zzenVarZzf3 = zzekVar.zzf(24);
                    try {
                        zzaq zzaqVarZzf3 = zzffVar.zzf();
                        if (zzaqVarZzf3 != null) {
                            zzaqVarZzf3.zzc(strZzM, strZzb);
                        }
                        zzenVarZzf3.zza();
                    } catch (Exception e2) {
                        zzenVarZzf3.zzb(new zzbd(zzbb.zzk, zzba.zzT, e2.getMessage()));
                    }
                } catch (zzbd e3) {
                    zzenVarZzf2.zzb(e3);
                    throw e3;
                }
            }
            return ulf.replace$default(zzscVar.zzk(), "JAVASCRIPT_TAG", strZzb, false, 4, (Object) null);
        } catch (Exception e4) {
            if (e4 instanceof zzbd) {
                throw e4;
            }
            throw new zzbd(zzbb.zzb, zzba.zzL, e4.getMessage());
        }
    }

    private final zzaq zzf() {
        return (zzaq) this.zzb.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzey zzg() {
        return (zzey) this.zzc.getValue();
    }

    @k1b
    public final Object zzc(@dza String str, @dza zzto zztoVar, @dza uy2 uy2Var) throws RecaptchaException {
        return s13.coroutineScope(new zzfb(this, str, zztoVar, null), uy2Var);
    }

    @k1b
    public final Object zzd(@dza zzsc zzscVar, @dza zzek zzekVar, @dza uy2 uy2Var) throws zzbd {
        return zze(this, zzscVar, zzekVar, uy2Var);
    }
}
