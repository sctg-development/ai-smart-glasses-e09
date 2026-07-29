package com.google.android.gms.tasks;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(@kya Task<TResult> task) throws Exception;
}
