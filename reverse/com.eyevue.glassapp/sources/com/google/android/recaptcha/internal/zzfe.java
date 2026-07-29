package com.google.android.recaptcha.internal;

import defpackage.ah8;
import defpackage.dm6;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfe extends ah8 implements dm6 {
    public static final zzfe zza = new zzfe();

    public zzfe() {
        super(0);
    }

    @Override // defpackage.dm6
    public final Object invoke() throws zzbd {
        int i = zzav.zza;
        Object objZzb = zzau.zza().zzb(zzey.class.getName().hashCode());
        if (objZzb != null) {
            return (zzey) objZzb;
        }
        throw new zzbd(zzbb.zzb, zzba.zzax, null);
    }
}
