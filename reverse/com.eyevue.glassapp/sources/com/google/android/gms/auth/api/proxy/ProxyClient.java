package com.google.android.gms.auth.api.proxy;

import com.google.android.gms.auth.api.AuthProxyOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.tasks.Task;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@KeepForSdk
public interface ProxyClient extends HasApiKey<AuthProxyOptions> {
    @kya
    @KeepForSdk
    Task<String> getSpatulaHeader();

    @kya
    @KeepForSdk
    Task<ProxyResponse> performProxyRequest(@kya ProxyRequest proxyRequest);
}
