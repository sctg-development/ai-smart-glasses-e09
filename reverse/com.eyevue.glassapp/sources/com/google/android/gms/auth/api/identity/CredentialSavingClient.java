package com.google.android.gms.auth.api.identity;

import android.content.Intent;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public interface CredentialSavingClient extends HasApiKey<zbh> {
    @kya
    Status getStatusFromIntent(@l1b Intent intent);

    @kya
    Task<SaveAccountLinkingTokenResult> saveAccountLinkingToken(@kya SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest);

    @kya
    Task<SavePasswordResult> savePassword(@kya SavePasswordRequest savePasswordRequest);
}
