package com.google.android.gms.internal.auth;

import android.net.Uri;
import defpackage.i1b;
import defpackage.rte;

/* JADX INFO: loaded from: classes4.dex */
public final class zzci {
    private final rte zza;

    public zzci(rte rteVar) {
        this.zza = rteVar;
    }

    @i1b
    public final String zza(@i1b Uri uri, @i1b String str, @i1b String str2, String str3) {
        if (uri == null) {
            return null;
        }
        rte rteVar = (rte) this.zza.get(uri.toString());
        if (rteVar == null) {
            return null;
        }
        return (String) rteVar.get("".concat(String.valueOf(str3)));
    }
}
