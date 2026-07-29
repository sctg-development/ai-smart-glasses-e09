package com.google.android.gms.tasks;

import defpackage.i1b;
import defpackage.kya;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzj implements zzq {
    private final Executor zza;
    private final Object zzb = new Object();

    @i1b
    private OnCompleteListener zzc;

    public zzj(@kya Executor executor, @kya OnCompleteListener onCompleteListener) {
        this.zza = executor;
        this.zzc = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        synchronized (this.zzb) {
            this.zzc = null;
        }
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@kya Task task) {
        synchronized (this.zzb) {
            try {
                if (this.zzc == null) {
                    return;
                }
                this.zza.execute(new zzi(this, task));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
