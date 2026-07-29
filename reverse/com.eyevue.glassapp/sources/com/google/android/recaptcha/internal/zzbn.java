package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.uob;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@uob
public final class zzbn {
    private final long zza = System.currentTimeMillis();

    @dza
    private final zzjh zzb = zzjh.zzb();

    public final long zza(@dza TimeUnit timeUnit) {
        return this.zzb.zza(timeUnit);
    }

    public final long zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zzb.zzf();
    }
}
