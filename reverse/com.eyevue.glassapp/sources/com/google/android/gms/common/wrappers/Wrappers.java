package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class Wrappers {
    private static final Wrappers zzb = new Wrappers();

    @l1b
    private PackageManagerWrapper zza = null;

    @kya
    @KeepForSdk
    public static PackageManagerWrapper packageManager(@kya Context context) {
        return zzb.zza(context);
    }

    @kya
    @mkh
    public final synchronized PackageManagerWrapper zza(@kya Context context) {
        try {
            if (this.zza == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.zza = new PackageManagerWrapper(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zza;
    }
}
