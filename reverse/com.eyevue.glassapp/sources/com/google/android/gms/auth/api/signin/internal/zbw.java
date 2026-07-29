package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import defpackage.oz8;
import defpackage.rz8;

/* JADX INFO: loaded from: classes4.dex */
final class zbw implements rz8.a {
    final /* synthetic */ SignInHubActivity zba;

    public /* synthetic */ zbw(SignInHubActivity signInHubActivity, zbv zbvVar) {
        this.zba = signInHubActivity;
    }

    @Override // rz8.a
    public final oz8 onCreateLoader(int i, Bundle bundle) {
        return new zbc(this.zba, GoogleApiClient.getAllClients());
    }

    @Override // rz8.a
    public final /* bridge */ /* synthetic */ void onLoadFinished(oz8 oz8Var, Object obj) {
        SignInHubActivity signInHubActivity = this.zba;
        signInHubActivity.setResult(signInHubActivity.zbe, signInHubActivity.zbf);
        this.zba.finish();
    }

    @Override // rz8.a
    public final void onLoaderReset(oz8 oz8Var) {
    }
}
