package com.google.android.gms.auth.api;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.proxy.ProxyClient;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.auth.zzbo;
import com.google.android.gms.internal.auth.zzbt;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@KeepForSdk
public final class AuthProxy {

    @ShowFirstParty
    @kya
    @KeepForSdk
    public static final Api<AuthProxyOptions> API;

    @ShowFirstParty
    @kya
    @KeepForSdk
    public static final ProxyApi ProxyApi;

    @kya
    public static final Api.ClientKey zza;
    private static final Api.AbstractClientBuilder zzb;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zza zzaVar = new zza();
        zzb = zzaVar;
        API = new Api<>("Auth.PROXY_API", zzaVar, clientKey);
        ProxyApi = new zzbt();
    }

    @kya
    @KeepForSdk
    public static ProxyClient getClient(@kya Activity activity, @l1b AuthProxyOptions authProxyOptions) {
        return new zzbo(activity, authProxyOptions);
    }

    @kya
    @KeepForSdk
    public static ProxyClient getClient(@kya Context context, @l1b AuthProxyOptions authProxyOptions) {
        return new zzbo(context, authProxyOptions);
    }
}
