package com.google.android.recaptcha.internal;

import defpackage.ah8;
import defpackage.dm6;

/* JADX INFO: loaded from: classes4.dex */
public final class zzit extends ah8 implements dm6 {
    public static final zzit zza = new zzit();

    public zzit() {
        super(0);
    }

    @Override // defpackage.dm6
    public final Object invoke() throws zzbd {
        int i = zzav.zza;
        Object objZzb = zzau.zza().zzb(zzbr.class.getName().hashCode());
        if (objZzb != null) {
            return (zzbr) objZzb;
        }
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
