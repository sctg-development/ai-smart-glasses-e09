package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.ah8;
import defpackage.bw3;
import defpackage.gm6;
import defpackage.u1h;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class zzar extends ah8 implements gm6 {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ bw3 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzar(TaskCompletionSource taskCompletionSource, bw3 bw3Var) {
        super(1);
        this.zza = taskCompletionSource;
        this.zzb = bw3Var;
    }

    @Override // defpackage.gm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CancellationException) {
            this.zza.setException((Exception) th);
        } else {
            Throwable completionExceptionOrNull = this.zzb.getCompletionExceptionOrNull();
            if (completionExceptionOrNull == null) {
                this.zza.setResult(this.zzb.getCompleted());
            } else {
                TaskCompletionSource taskCompletionSource = this.zza;
                Exception runtimeExecutionException = completionExceptionOrNull instanceof Exception ? (Exception) completionExceptionOrNull : null;
                if (runtimeExecutionException == null) {
                    runtimeExecutionException = new RuntimeExecutionException(completionExceptionOrNull);
                }
                taskCompletionSource.setException(runtimeExecutionException);
            }
        }
        return u1h.a;
    }
}
