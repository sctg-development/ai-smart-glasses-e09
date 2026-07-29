package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OptionalPendingResult<R extends Result> extends PendingResult<R> {
    @kya
    public abstract R get();

    public abstract boolean isDone();
}
