package com.google.android.gms.auth.api.phone;

import com.google.android.gms.tasks.Task;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public interface SmsRetrieverApi {
    @kya
    Task<Void> startSmsRetriever();

    @kya
    Task<Void> startSmsUserConsent(@l1b String str);
}
