package com.google.android.recaptcha.internal;

import defpackage.dza;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhl implements zzgx {

    @dza
    public static final zzhl zza = new zzhl();

    private zzhl() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i, @dza zzgd zzgdVar, @dza zzue... zzueVarArr) throws zzce {
        if (zzueVarArr.length != 1) {
            throw new zzce(4, 3, null);
        }
        zzgdVar.zzc().zze(i, zzgdVar.zzc().zza(zzueVarArr[0]));
    }
}
