package com.google.android.recaptcha.internal;

import defpackage.dza;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhe implements zzgx {

    @dza
    public static final zzhe zza = new zzhe();

    private zzhe() {
    }

    @Override // com.google.android.recaptcha.internal.zzgx
    public final void zza(int i, @dza zzgd zzgdVar, @dza zzue... zzueVarArr) throws zzce {
        if (zzueVarArr.length != 1) {
            throw new zzce(4, 3, null);
        }
        Object objZza = zzgdVar.zzc().zza(zzueVarArr[0]);
        if (true != (objZza instanceof Field)) {
            objZza = null;
        }
        Field field = (Field) objZza;
        if (field == null) {
            throw new zzce(4, 5, null);
        }
        try {
            zzgdVar.zzc().zze(i, field.get(null));
        } catch (Exception e) {
            throw new zzce(6, 16, e);
        }
    }
}
