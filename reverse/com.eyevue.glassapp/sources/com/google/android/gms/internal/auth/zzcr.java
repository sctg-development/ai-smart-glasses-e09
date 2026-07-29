package com.google.android.gms.internal.auth;

import android.net.Uri;
import defpackage.k07;
import defpackage.t60;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcr {

    @k07("PhenotypeConstants.class")
    private static final t60 zza = new t60();

    public static synchronized Uri zza(String str) {
        t60 t60Var = zza;
        Uri uri = (Uri) t60Var.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        t60Var.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
