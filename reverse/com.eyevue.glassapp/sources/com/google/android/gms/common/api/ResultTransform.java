package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.zacp;
import defpackage.ayh;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ResultTransform<R extends Result, S extends Result> {
    @kya
    public final PendingResult<S> createFailedResult(@kya Status status) {
        return new zacp(status);
    }

    @kya
    public Status onFailure(@kya Status status) {
        return status;
    }

    @l1b
    @ayh
    public abstract PendingResult<S> onSuccess(@kya R r);
}
