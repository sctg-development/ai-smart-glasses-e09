package com.google.android.gms.common.util;

import android.os.StrictMode;
import defpackage.la4;
import defpackage.smd;

/* JADX INFO: loaded from: classes4.dex */
@smd(31)
final class zzc {
    @la4
    public static StrictMode.VmPolicy.Builder zza(StrictMode.VmPolicy.Builder builder) {
        return builder.permitUnsafeIntentLaunch();
    }
}
