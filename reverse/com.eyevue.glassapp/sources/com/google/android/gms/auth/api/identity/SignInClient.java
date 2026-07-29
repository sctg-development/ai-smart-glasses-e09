package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.content.Intent;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public interface SignInClient extends HasApiKey<zbu> {
    @kya
    Task<BeginSignInResult> beginSignIn(@kya BeginSignInRequest beginSignInRequest);

    @kya
    String getPhoneNumberFromIntent(@l1b Intent intent) throws ApiException;

    @kya
    Task<PendingIntent> getPhoneNumberHintIntent(@kya GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest);

    @kya
    SignInCredential getSignInCredentialFromIntent(@l1b Intent intent) throws ApiException;

    @kya
    Task<PendingIntent> getSignInIntent(@kya GetSignInIntentRequest getSignInIntentRequest);

    @kya
    Task<Void> signOut();
}
