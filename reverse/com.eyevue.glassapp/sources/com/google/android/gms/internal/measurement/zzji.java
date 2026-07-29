package com.google.android.gms.internal.measurement;

import defpackage.k07;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzji {

    @k07("GservicesDelegateSupplier.class")
    @l1b
    private static zzjh zza;

    public static synchronized void zza(zzjh zzjhVar) {
        if (zza != null) {
            throw new IllegalStateException("init() already called");
        }
        zza = zzjhVar;
    }

    public static synchronized zzjh zzb() {
        try {
            if (zza == null) {
                zza(new zzjl());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
