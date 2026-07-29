package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.Objects;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class ApiKey<O extends Api.ApiOptions> {
    private final int zaa;
    private final Api zab;

    @l1b
    private final Api.ApiOptions zac;

    @l1b
    private final String zad;

    private ApiKey(Api api, @l1b Api.ApiOptions apiOptions, @l1b String str) {
        this.zab = api;
        this.zac = apiOptions;
        this.zad = str;
        this.zaa = Objects.hashCode(api, apiOptions, str);
    }

    @kya
    @KeepForSdk
    public static <O extends Api.ApiOptions> ApiKey<O> getSharedApiKey(@kya Api<O> api, @l1b O o, @l1b String str) {
        return new ApiKey<>(api, o, str);
    }

    public final boolean equals(@l1b Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApiKey)) {
            return false;
        }
        ApiKey apiKey = (ApiKey) obj;
        return Objects.equal(this.zab, apiKey.zab) && Objects.equal(this.zac, apiKey.zac) && Objects.equal(this.zad, apiKey.zad);
    }

    public final int hashCode() {
        return this.zaa;
    }

    @kya
    public final String zaa() {
        return this.zab.zad();
    }
}
