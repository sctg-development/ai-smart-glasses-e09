package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.auth.PhoneAuthProvider;
import defpackage.l1b;
import defpackage.t60;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class zzagb {
    private static final Map<String, zzagd> zza = new t60();

    public static PhoneAuthProvider.a zza(String str, PhoneAuthProvider.a aVar, @l1b zzaff zzaffVar) {
        zza(str, zzaffVar);
        return new zzaga(aVar, str);
    }

    public static void zza() {
        zza.clear();
    }

    private static void zza(String str, @l1b zzaff zzaffVar) {
        zza.put(str, new zzagd(zzaffVar, DefaultClock.getInstance().currentTimeMillis()));
    }

    public static boolean zza(String str, PhoneAuthProvider.a aVar, @l1b Activity activity, Executor executor) {
        Map<String, zzagd> map = zza;
        if (map.containsKey(str)) {
            zzagd zzagdVar = map.get(str);
            if (DefaultClock.getInstance().currentTimeMillis() - zzagdVar.zzb < 120000) {
                zzaff zzaffVar = zzagdVar.zza;
                if (zzaffVar == null) {
                    return true;
                }
                zzaffVar.zza(aVar, activity, executor, str);
                return true;
            }
            zza(str, null);
            return false;
        }
        zza(str, null);
        return false;
    }
}
