package com.google.android.gms.auth.api.credentials;

import android.accounts.Account;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class IdentityProviders {

    @kya
    public static final String FACEBOOK = "https://www.facebook.com";

    @kya
    public static final String GOOGLE = "https://accounts.google.com";

    @kya
    public static final String LINKEDIN = "https://www.linkedin.com";

    @kya
    public static final String MICROSOFT = "https://login.live.com";

    @kya
    public static final String PAYPAL = "https://www.paypal.com";

    @kya
    public static final String TWITTER = "https://twitter.com";

    @kya
    public static final String YAHOO = "https://login.yahoo.com";

    private IdentityProviders() {
    }

    @l1b
    public static final String getIdentityProviderForAccount(@kya Account account) {
        Preconditions.checkNotNull(account, "account cannot be null");
        if ("com.google".equals(account.type)) {
            return GOOGLE;
        }
        if ("com.facebook.auth.login".equals(account.type)) {
            return FACEBOOK;
        }
        return null;
    }
}
