package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import defpackage.bw3;
import defpackage.dza;
import defpackage.ff2;
import defpackage.hf2;
import defpackage.s68;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbx {
    @dza
    public static final bw3 zza(@dza Task task) {
        final ff2 ff2VarCompletableDeferred$default = hf2.CompletableDeferred$default(null, 1, null);
        task.addOnCompleteListener(zzbv.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzbu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                ff2 ff2Var = ff2VarCompletableDeferred$default;
                Exception exception = task2.getException();
                if (exception != null) {
                    ff2Var.completeExceptionally(exception);
                } else if (task2.isCanceled()) {
                    s68.a.cancel$default((s68) ff2Var, (CancellationException) null, 1, (Object) null);
                } else {
                    ff2Var.complete(task2.getResult());
                }
            }
        });
        return new zzbw(ff2VarCompletableDeferred$default);
    }
}
