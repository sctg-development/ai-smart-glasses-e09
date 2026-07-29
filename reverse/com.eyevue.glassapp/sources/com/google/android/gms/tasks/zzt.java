package com.google.android.gms.tasks;

import defpackage.kya;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class zzt implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(@kya Runnable runnable) {
        runnable.run();
    }
}
