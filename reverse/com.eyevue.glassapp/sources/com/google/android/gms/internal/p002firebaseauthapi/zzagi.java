package com.google.android.gms.internal.p002firebaseauthapi;

import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzagi {
    @l1b
    public static String zza(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
