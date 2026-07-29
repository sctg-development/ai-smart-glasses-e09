package com.google.android.gms.internal.measurement;

import android.os.Binder;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
interface zzjv {
    static Object zzh(zzju zzjuVar) {
        try {
            return zzjuVar.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzjuVar.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    @l1b
    Object zze(String str);
}
