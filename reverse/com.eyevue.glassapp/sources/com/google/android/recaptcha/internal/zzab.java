package com.google.android.recaptcha.internal;

import android.os.Build;
import defpackage.dza;
import defpackage.k1b;
import defpackage.s82;
import defpackage.u1h;
import defpackage.uy2;

/* JADX INFO: loaded from: classes4.dex */
public final class zzab implements zzy {

    @dza
    private final zzek zza;

    public zzab(@dza zzek zzekVar) {
        this.zza = zzekVar;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 10;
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
        int i = Build.VERSION.SDK_INT;
        zzenVarZzb.zza();
        zztf zztfVarZzf = zzti.zzf();
        zztg zztgVarZzf = zzth.zzf();
        zztgVarZzf.zzw(String.valueOf(i));
        zztfVarZzf.zze(s82.listOf(zztgVarZzf.zzk()));
        return zzz.zza(this, (zzti) zztfVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    @k1b
    public final Object zzd(@dza zzse zzseVar, @dza uy2 uy2Var) {
        zzz.zzc(this).zza();
        return u1h.a;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(@dza zzsr zzsrVar) {
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return true;
    }
}
