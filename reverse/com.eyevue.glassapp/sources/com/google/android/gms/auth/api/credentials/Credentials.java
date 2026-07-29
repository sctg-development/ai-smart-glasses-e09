package com.google.android.gms.auth.api.credentials;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.api.Auth;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class Credentials {
    @kya
    public static CredentialsClient getClient(@kya Activity activity) {
        return new CredentialsClient(activity, (Auth.AuthCredentialsOptions) CredentialsOptions.DEFAULT);
    }

    @kya
    public static CredentialsClient getClient(@kya Activity activity, @kya CredentialsOptions credentialsOptions) {
        return new CredentialsClient(activity, (Auth.AuthCredentialsOptions) credentialsOptions);
    }

    @kya
    public static CredentialsClient getClient(@kya Context context) {
        return new CredentialsClient(context, CredentialsOptions.DEFAULT);
    }

    @kya
    public static CredentialsClient getClient(@kya Context context, @kya CredentialsOptions credentialsOptions) {
        return new CredentialsClient(context, credentialsOptions);
    }
}
