package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class GoogleSignInResult implements Result {
    private final Status zba;

    @l1b
    private final GoogleSignInAccount zbb;

    public GoogleSignInResult(@l1b GoogleSignInAccount googleSignInAccount, @kya Status status) {
        this.zbb = googleSignInAccount;
        this.zba = status;
    }

    @l1b
    public GoogleSignInAccount getSignInAccount() {
        return this.zbb;
    }

    @Override // com.google.android.gms.common.api.Result
    @kya
    public Status getStatus() {
        return this.zba;
    }

    public boolean isSuccess() {
        return this.zba.isSuccess();
    }
}
