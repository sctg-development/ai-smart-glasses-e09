package com.google.android.gms.auth.api.identity;

import android.content.Intent;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public interface AuthorizationClient extends HasApiKey<zbc> {
    @kya
    Task<AuthorizationResult> authorize(@kya AuthorizationRequest authorizationRequest);

    @kya
    AuthorizationResult getAuthorizationResultFromIntent(@l1b Intent intent) throws ApiException;
}
