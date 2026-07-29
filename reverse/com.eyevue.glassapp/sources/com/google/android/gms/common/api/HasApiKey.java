package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiKey;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface HasApiKey<O extends Api.ApiOptions> {
    @kya
    @KeepForSdk
    ApiKey<O> getApiKey();
}
