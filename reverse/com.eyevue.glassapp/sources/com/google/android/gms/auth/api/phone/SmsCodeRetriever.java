package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.p001authapiphone.zzr;
import com.google.android.gms.internal.p001authapiphone.zzv;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public final class SmsCodeRetriever {

    @kya
    public static final String EXTRA_SMS_CODE = "com.google.android.gms.auth.api.phone.EXTRA_SMS_CODE";

    @kya
    public static final String EXTRA_SMS_CODE_LINE = "com.google.android.gms.auth.api.phone.EXTRA_SMS_CODE_LINE";

    @kya
    public static final String EXTRA_STATUS = "com.google.android.gms.auth.api.phone.EXTRA_STATUS";

    @kya
    public static final String SMS_CODE_RETRIEVED_ACTION = "com.google.android.gms.auth.api.phone.SMS_CODE_RETRIEVED";

    private SmsCodeRetriever() {
    }

    @kya
    public static SmsCodeAutofillClient getAutofillClient(@kya Activity activity) {
        return new zzr(activity);
    }

    @kya
    public static SmsCodeBrowserClient getBrowserClient(@kya Activity activity) {
        return new zzv(activity);
    }

    @kya
    public static SmsCodeAutofillClient getAutofillClient(@kya Context context) {
        return new zzr(context);
    }

    @kya
    public static SmsCodeBrowserClient getBrowserClient(@kya Context context) {
        return new zzv(context);
    }
}
