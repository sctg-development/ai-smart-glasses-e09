package com.google.android.recaptcha;

import com.google.android.gms.tasks.Task;
import defpackage.dza;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface RecaptchaTasksClient {
    @dza
    Task<String> executeTask(@kya RecaptchaAction recaptchaAction);

    @dza
    Task<String> executeTask(@kya RecaptchaAction recaptchaAction, long j);
}
