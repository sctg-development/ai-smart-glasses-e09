package com.google.android.gms.tasks;

import defpackage.i1b;
import defpackage.kya;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzh implements zzq {
    private final Executor zza;
    private final Object zzb = new Object();

    @i1b
    private OnCanceledListener zzc;

    public zzh(@kya Executor executor, @kya OnCanceledListener onCanceledListener) {
        this.zza = executor;
        this.zzc = onCanceledListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        synchronized (this.zzb) {
            this.zzc = null;
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@kya Task task) {
        if (task.isCanceled()) {
            synchronized (this.zzb) {
                try {
                    if (this.zzc == null) {
                        return;
                    }
                    this.zza.execute(new zzg(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
