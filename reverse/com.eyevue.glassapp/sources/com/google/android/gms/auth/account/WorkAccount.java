package com.google.android.gms.auth.account;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzal;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class WorkAccount {

    @kya
    public static final Api<Api.ApiOptions.NoOptions> API;

    @kya
    @Deprecated
    public static final WorkAccountApi WorkAccountApi;
    private static final Api.ClientKey zza;
    private static final Api.AbstractClientBuilder zzb;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zzf zzfVar = new zzf();
        zzb = zzfVar;
        API = new Api<>("WorkAccount.API", zzfVar, clientKey);
        WorkAccountApi = new zzal();
    }

    private WorkAccount() {
    }

    @kya
    public static WorkAccountClient getClient(@kya Activity activity) {
        return new WorkAccountClient(activity);
    }

    @kya
    public static WorkAccountClient getClient(@kya Context context) {
        return new WorkAccountClient(context);
    }
}
