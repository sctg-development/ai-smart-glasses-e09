package com.google.android.gms.tasks;

import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class TaskCompletionSource<TResult> {
    private final zzw zza = new zzw();

    public TaskCompletionSource() {
    }

    @kya
    public Task<TResult> getTask() {
        return this.zza;
    }

    public void setException(@kya Exception exc) {
        this.zza.zza(exc);
    }

    public void setResult(@l1b TResult tresult) {
        this.zza.zzb(tresult);
    }

    public boolean trySetException(@kya Exception exc) {
        return this.zza.zzd(exc);
    }

    public boolean trySetResult(@l1b TResult tresult) {
        return this.zza.zze(tresult);
    }

    public TaskCompletionSource(@kya CancellationToken cancellationToken) {
        cancellationToken.onCanceledRequested(new zzs(this));
    }
}
