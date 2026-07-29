package com.google.android.gms.auth.api.proxy;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.ShowFirstParty;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@KeepForSdk
public interface ProxyApi {

    @ShowFirstParty
    @KeepForSdk
    public interface ProxyResult extends Result {
        @kya
        @KeepForSdk
        ProxyResponse getResponse();
    }

    @ShowFirstParty
    @KeepForSdk
    public interface SpatulaHeaderResult extends Result {
        @ShowFirstParty
        @kya
        @KeepForSdk
        String getSpatulaHeader();
    }

    @Deprecated
    @ShowFirstParty
    @kya
    @KeepForSdk
    PendingResult<SpatulaHeaderResult> getSpatulaHeader(@kya GoogleApiClient googleApiClient);

    @kya
    @KeepForSdk
    @Deprecated
    PendingResult<ProxyResult> performProxyRequest(@kya GoogleApiClient googleApiClient, @kya ProxyRequest proxyRequest);
}
