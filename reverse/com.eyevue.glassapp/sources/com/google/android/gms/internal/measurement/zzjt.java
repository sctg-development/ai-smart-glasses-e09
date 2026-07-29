package com.google.android.gms.internal.measurement;

import android.net.Uri;
import defpackage.rte;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjt {
    private final rte zza;

    public zzjt(rte rteVar) {
        this.zza = rteVar;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        rte rteVar = uri != null ? (rte) this.zza.get(uri.toString()) : null;
        if (rteVar == null) {
            return null;
        }
        return (String) rteVar.get("".concat(str3));
    }
}
