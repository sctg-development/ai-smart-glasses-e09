package com.google.android.recaptcha;

import defpackage.dza;
import defpackage.kya;
import defpackage.oo3;

/* JADX INFO: loaded from: classes4.dex */
public final class RecaptchaException extends Exception {

    @dza
    private final RecaptchaErrorCode errorCode;

    @dza
    private final String errorMessage;

    public RecaptchaException(@kya RecaptchaErrorCode recaptchaErrorCode, @kya String str) {
        super(str);
        this.errorCode = recaptchaErrorCode;
        this.errorMessage = str;
    }

    @dza
    public final RecaptchaErrorCode getErrorCode() {
        return this.errorCode;
    }

    @dza
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public /* synthetic */ RecaptchaException(@kya RecaptchaErrorCode recaptchaErrorCode, @kya String str, int i, @kya oo3 oo3Var) {
        this(recaptchaErrorCode, (i & 2) != 0 ? recaptchaErrorCode.getErrorMessage() : str);
    }
}
