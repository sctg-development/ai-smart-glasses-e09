package com.google.android.gms.tasks;

import defpackage.kya;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzd implements zzq {
    private final Executor zza;
    private final Continuation zzb;
    private final zzw zzc;

    public zzd(@kya Executor executor, @kya Continuation continuation, @kya zzw zzwVar) {
        this.zza = executor;
        this.zzb = continuation;
        this.zzc = zzwVar;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@kya Task task) {
        this.zza.execute(new zzc(this, task));
    }
}
