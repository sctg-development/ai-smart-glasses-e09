package com.google.android.gms.fido;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.Fido2ApiClient;
import com.google.android.gms.fido.fido2.Fido2PrivilegedApiClient;
import com.google.android.gms.fido.u2f.U2fApiClient;
import com.google.android.gms.internal.fido.zzaa;
import com.google.android.gms.internal.fido.zzab;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class Fido {

    @kya
    public static final String FIDO2_KEY_CREDENTIAL_EXTRA = "FIDO2_CREDENTIAL_EXTRA";

    @kya
    @Deprecated
    public static final String FIDO2_KEY_ERROR_EXTRA = "FIDO2_ERROR_EXTRA";

    @kya
    @Deprecated
    public static final String FIDO2_KEY_RESPONSE_EXTRA = "FIDO2_RESPONSE_EXTRA";

    @kya
    public static final String KEY_RESPONSE_EXTRA = "RESPONSE_EXTRA";

    @kya
    public static final Api.ClientKey zza;

    @kya
    public static final Api zzb;
    public static final zzaa zzc;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zzb = new Api("Fido.U2F_ZERO_PARTY_API", new zzab(), clientKey);
        zzc = new zzaa();
    }

    private Fido() {
    }

    @kya
    public static Fido2ApiClient getFido2ApiClient(@kya Activity activity) {
        return new Fido2ApiClient(activity);
    }

    @kya
    public static Fido2PrivilegedApiClient getFido2PrivilegedApiClient(@kya Activity activity) {
        return new Fido2PrivilegedApiClient(activity);
    }

    @kya
    public static U2fApiClient getU2fApiClient(@kya Activity activity) {
        return new U2fApiClient(activity);
    }

    @kya
    public static Fido2ApiClient getFido2ApiClient(@kya Context context) {
        return new Fido2ApiClient(context);
    }

    @kya
    public static Fido2PrivilegedApiClient getFido2PrivilegedApiClient(@kya Context context) {
        return new Fido2PrivilegedApiClient(context);
    }

    @kya
    public static U2fApiClient getU2fApiClient(@kya Context context) {
        return new U2fApiClient(context);
    }
}
