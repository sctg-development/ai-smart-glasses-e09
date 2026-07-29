package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import defpackage.kya;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzu implements Executor {
    private final Handler zza = new com.google.android.gms.internal.tasks.zza(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@kya Runnable runnable) {
        this.zza.post(runnable);
    }
}
