package com.google.android.gms.auth.api.signin;

import android.content.Intent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public interface GoogleSignInApi {

    @kya
    public static final String EXTRA_SIGN_IN_ACCOUNT = "signInAccount";

    @kya
    Intent getSignInIntent(@kya GoogleApiClient googleApiClient);

    @l1b
    GoogleSignInResult getSignInResultFromIntent(@kya Intent intent);

    @kya
    PendingResult<Status> revokeAccess(@kya GoogleApiClient googleApiClient);

    @kya
    PendingResult<Status> signOut(@kya GoogleApiClient googleApiClient);

    @kya
    OptionalPendingResult<GoogleSignInResult> silentSignIn(@kya GoogleApiClient googleApiClient);
}
