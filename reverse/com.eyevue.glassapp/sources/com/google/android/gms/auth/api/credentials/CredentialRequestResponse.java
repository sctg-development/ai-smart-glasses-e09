package com.google.android.gms.auth.api.credentials;

import com.google.android.gms.common.api.Response;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class CredentialRequestResponse extends Response<CredentialRequestResult> {
    @l1b
    public Credential getCredential() {
        return getResult().getCredential();
    }
}
