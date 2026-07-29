package com.google.android.recaptcha.internal;

import defpackage.dza;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzbv implements Executor {

    @dza
    public static final zzbv zza = new zzbv();

    private zzbv() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@dza Runnable runnable) {
        runnable.run();
    }
}
