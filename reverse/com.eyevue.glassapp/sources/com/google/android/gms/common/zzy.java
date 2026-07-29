package com.google.android.gms.common;

import android.util.Log;
import com.google.android.gms.common.internal.ShowFirstParty;
import defpackage.i1b;
import defpackage.kya;
import defpackage.mkh;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
public class zzy {
    private static final zzy zze = new zzy(true, 3, 1, null, null, -1);
    final boolean zza;

    @i1b
    final String zzb;

    @i1b
    final Throwable zzc;
    final int zzd;

    private zzy(boolean z, int i, int i2, @i1b String str, @i1b Throwable th, long j) {
        this.zza = z;
        this.zzd = i;
        this.zzb = str;
        this.zzc = th;
    }

    @Deprecated
    public static zzy zzb() {
        return zze;
    }

    public static zzy zzc(@kya String str) {
        return new zzy(false, 1, 5, str, null, -1L);
    }

    public static zzy zzd(@kya String str, @kya Throwable th) {
        return new zzy(false, 1, 5, str, th, -1L);
    }

    @mkh(otherwise = 3)
    public static zzy zzf(int i, long j) {
        return new zzy(true, i, 1, null, null, j);
    }

    public static zzy zzg(int i, int i2, @kya String str, @i1b Throwable th) {
        return new zzy(false, i, i2, str, th, -1L);
    }

    @i1b
    public String zza() {
        return this.zzb;
    }

    public final void zze() {
        if (this.zza || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.zzc != null) {
            zza();
        } else {
            zza();
        }
    }

    public /* synthetic */ zzy(boolean z, int i, int i2, String str, Throwable th, long j, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
