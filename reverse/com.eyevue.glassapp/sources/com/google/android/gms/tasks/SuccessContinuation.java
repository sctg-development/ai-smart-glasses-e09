package com.google.android.gms.tasks;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface SuccessContinuation<TResult, TContinuationResult> {
    @kya
    Task<TContinuationResult> then(TResult tresult) throws Exception;
}
