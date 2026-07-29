package com.google.android.gms.auth.account;

import android.accounts.Account;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface WorkAccountApi {

    @Deprecated
    public interface AddAccountResult extends Result {
        @kya
        Account getAccount();
    }

    @kya
    @Deprecated
    PendingResult<AddAccountResult> addWorkAccount(@kya GoogleApiClient googleApiClient, @kya String str);

    @kya
    @Deprecated
    PendingResult<Result> removeWorkAccount(@kya GoogleApiClient googleApiClient, @kya Account account);

    @Deprecated
    void setWorkAuthenticatorEnabled(@kya GoogleApiClient googleApiClient, boolean z);

    @kya
    @Deprecated
    PendingResult<Result> setWorkAuthenticatorEnabledWithResult(@kya GoogleApiClient googleApiClient, boolean z);
}
