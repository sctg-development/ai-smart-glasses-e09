package com.google.android.recaptcha.internal;

import defpackage.wja;

/* JADX INFO: loaded from: classes4.dex */
final class zzkl {
    public static void zza(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + wja.c + j + ", " + j2 + wja.d);
    }

    public static void zzb(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
