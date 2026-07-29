package com.google.android.gms.auth.api.credentials;

import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface CredentialsApi {
    public static final int ACTIVITY_RESULT_ADD_ACCOUNT = 1000;
    public static final int ACTIVITY_RESULT_NO_HINTS_AVAILABLE = 1002;
    public static final int ACTIVITY_RESULT_OTHER_ACCOUNT = 1001;
    public static final int CREDENTIAL_PICKER_REQUEST_CODE = 2000;

    @kya
    PendingResult<Status> delete(@kya GoogleApiClient googleApiClient, @kya Credential credential);

    @kya
    PendingResult<Status> disableAutoSignIn(@kya GoogleApiClient googleApiClient);

    @kya
    PendingIntent getHintPickerIntent(@kya GoogleApiClient googleApiClient, @kya HintRequest hintRequest);

    @kya
    PendingResult<CredentialRequestResult> request(@kya GoogleApiClient googleApiClient, @kya CredentialRequest credentialRequest);

    @kya
    PendingResult<Status> save(@kya GoogleApiClient googleApiClient, @kya Credential credential);
}
