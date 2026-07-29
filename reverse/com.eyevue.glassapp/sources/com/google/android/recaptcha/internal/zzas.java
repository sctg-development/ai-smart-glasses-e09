package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.bw3;
import defpackage.dza;

/* JADX INFO: loaded from: classes4.dex */
public final class zzas {
    @dza
    public static final Task zza(@dza bw3 bw3Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(new CancellationTokenSource().getToken());
        bw3Var.invokeOnCompletion(new zzar(taskCompletionSource, bw3Var));
        return taskCompletionSource.getTask();
    }
}
