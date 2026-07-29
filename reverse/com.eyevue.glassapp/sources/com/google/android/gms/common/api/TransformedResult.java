package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TransformedResult<R extends Result> {
    public abstract void andFinally(@kya ResultCallbacks<? super R> resultCallbacks);

    @ResultIgnorabilityUnspecified
    @kya
    public abstract <S extends Result> TransformedResult<S> then(@kya ResultTransform<? super R, ? extends S> resultTransform);
}
