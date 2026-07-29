package com.google.android.gms.tasks;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CancellationToken {
    public abstract boolean isCancellationRequested();

    @kya
    public abstract CancellationToken onCanceledRequested(@kya OnTokenCanceledListener onTokenCanceledListener);
}
