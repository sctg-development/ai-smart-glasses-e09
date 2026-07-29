package com.google.firebase.auth;

import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OAuthCredential extends AuthCredential {
    @l1b
    public abstract String getAccessToken();

    @l1b
    public abstract String getIdToken();

    @l1b
    public abstract String getSecret();
}
