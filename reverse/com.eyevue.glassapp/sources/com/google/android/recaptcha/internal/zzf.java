package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.kcg;

/* JADX INFO: loaded from: classes4.dex */
public final class zzf {
    @dza
    public static final zzbd zza(@dza Exception exc, @dza zzbd zzbdVar) {
        if (exc instanceof kcg) {
            return new zzbd(zzbb.zzb, zzba.zzb, exc.getMessage());
        }
        return exc instanceof zzbd ? (zzbd) exc : zzbdVar;
    }
}
