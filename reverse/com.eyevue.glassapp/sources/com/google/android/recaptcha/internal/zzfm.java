package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.kk8;
import defpackage.mm8;
import defpackage.t08;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfm {

    @dza
    private final kk8 zza;

    public zzfm() {
        int i = zzav.zza;
        this.zza = mm8.lazy(zzfl.zza);
    }

    @dza
    public final HttpURLConnection zza(@dza String str) throws IOException, zzbd {
        if (!((zzfk) this.zza.getValue()).zzb(str)) {
            throw new zzbd(zzbb.zzc, zzba.zzQ, null);
        }
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        t08.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnection;
    }
}
