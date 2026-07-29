package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.kk8;
import defpackage.mm8;
import defpackage.og9;
import defpackage.rtg;
import defpackage.s82;
import defpackage.u1h;
import defpackage.uy2;

/* JADX INFO: loaded from: classes4.dex */
public final class zzp implements zzy {

    @dza
    private final zzek zza;

    @dza
    private final kk8 zzb;
    private boolean zzc;

    public zzp(@dza zzek zzekVar) {
        this.zza = zzekVar;
        int i = zzav.zza;
        this.zzb = mm8.lazy(zzo.zza);
        this.zzc = true;
    }

    private final zzbf zzg() {
        return (zzbf) this.zzb.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    @dza
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    @k1b
    public final Object zzc(@dza String str, @dza uy2 uy2Var) {
        zzen zzenVarZzb = zzz.zzb(this, str);
        String strZza = zzg().zza();
        zzenVarZzb.zza();
        zztf zztfVarZzf = zzti.zzf();
        zztg zztgVarZzf = zzth.zzf();
        zztgVarZzf.zzw(strZza);
        zztfVarZzf.zze(s82.listOf(zztgVarZzf.zzk()));
        return zzz.zza(this, (zzti) zztfVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    @k1b
    public final Object zzd(@dza zzse zzseVar, @dza uy2 uy2Var) {
        zzen zzenVarZzc = zzz.zzc(this);
        if (zzseVar.zzl().length() == 0) {
            this.zzc = false;
            zzenVarZzc.zzb(new zzbd(zzbb.zzb, zzba.zzab, null));
            return u1h.a;
        }
        zzg().zzb(og9.mapOf(rtg.to("_GRECAPTCHA_KC", zzseVar.zzl())));
        zzenVarZzc.zza();
        return u1h.a;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(@dza zzsr zzsrVar) {
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return this.zzc;
    }
}
