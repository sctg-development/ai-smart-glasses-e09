package com.google.android.gms.auth.api.identity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p000authapi.zbaq;
import com.google.android.gms.internal.p000authapi.zbaw;
import com.google.android.gms.internal.p000authapi.zbbg;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public final class Identity {
    private Identity() {
    }

    @kya
    public static AuthorizationClient getAuthorizationClient(@kya Activity activity) {
        return new zbaq((Activity) Preconditions.checkNotNull(activity), new zbb(null).zbb());
    }

    @kya
    public static CredentialSavingClient getCredentialSavingClient(@kya Activity activity) {
        return new zbaw((Activity) Preconditions.checkNotNull(activity), new zbh());
    }

    @kya
    public static SignInClient getSignInClient(@kya Activity activity) {
        return new zbbg((Activity) Preconditions.checkNotNull(activity), new zbu());
    }

    @kya
    public static AuthorizationClient getAuthorizationClient(@kya Context context) {
        return new zbaq((Context) Preconditions.checkNotNull(context), new zbb(null).zbb());
    }

    @kya
    public static CredentialSavingClient getCredentialSavingClient(@kya Context context) {
        return new zbaw((Context) Preconditions.checkNotNull(context), new zbh());
    }

    @kya
    public static SignInClient getSignInClient(@kya Context context) {
        return new zbbg((Context) Preconditions.checkNotNull(context), new zbu());
    }
}
