package com.google.android.gms.internal.stats;

import defpackage.l1b;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzb implements Closeable {
    private static final zzb zza = new zzb(false, null);

    private zzb(boolean z, @l1b zzd zzdVar) {
    }

    public static zzb zza(boolean z, @l1b zzc zzcVar) {
        return zza;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
