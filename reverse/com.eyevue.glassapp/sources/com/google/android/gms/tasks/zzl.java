package com.google.android.gms.tasks;

import defpackage.i1b;
import defpackage.kya;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzl implements zzq {
    private final Executor zza;
    private final Object zzb = new Object();

    @i1b
    private OnFailureListener zzc;

    public zzl(@kya Executor executor, @kya OnFailureListener onFailureListener) {
        this.zza = executor;
        this.zzc = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        synchronized (this.zzb) {
            this.zzc = null;
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@kya Task task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        synchronized (this.zzb) {
            try {
                if (this.zzc == null) {
                    return;
                }
                this.zza.execute(new zzk(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
