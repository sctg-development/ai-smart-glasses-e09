package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.kya;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PendingResult<R extends Result> {

    @KeepForSdk
    public interface StatusListener {
        @KeepForSdk
        void onComplete(@kya Status status);
    }

    @KeepForSdk
    public void addStatusListener(@kya StatusListener statusListener) {
        throw new UnsupportedOperationException();
    }

    @ResultIgnorabilityUnspecified
    @kya
    public abstract R await();

    @ResultIgnorabilityUnspecified
    @kya
    public abstract R await(long j, @kya TimeUnit timeUnit);

    public abstract void cancel();

    public abstract boolean isCanceled();

    public abstract void setResultCallback(@kya ResultCallback<? super R> resultCallback);

    public abstract void setResultCallback(@kya ResultCallback<? super R> resultCallback, long j, @kya TimeUnit timeUnit);

    @kya
    public <S extends Result> TransformedResult<S> then(@kya ResultTransform<? super R, ? extends S> resultTransform) {
        throw new UnsupportedOperationException();
    }
}
