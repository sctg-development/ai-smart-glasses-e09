package com.google.android.gms.tasks;

import android.app.Activity;
import defpackage.kya;
import defpackage.l1b;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Task<TResult> {
    @kya
    public Task<TResult> addOnCanceledListener(@kya Activity activity, @kya OnCanceledListener onCanceledListener) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @kya
    public Task<TResult> addOnCompleteListener(@kya Activity activity, @kya OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @kya
    public abstract Task<TResult> addOnFailureListener(@kya Activity activity, @kya OnFailureListener onFailureListener);

    @kya
    public abstract Task<TResult> addOnFailureListener(@kya OnFailureListener onFailureListener);

    @kya
    public abstract Task<TResult> addOnFailureListener(@kya Executor executor, @kya OnFailureListener onFailureListener);

    @kya
    public abstract Task<TResult> addOnSuccessListener(@kya Activity activity, @kya OnSuccessListener<? super TResult> onSuccessListener);

    @kya
    public abstract Task<TResult> addOnSuccessListener(@kya OnSuccessListener<? super TResult> onSuccessListener);

    @kya
    public abstract Task<TResult> addOnSuccessListener(@kya Executor executor, @kya OnSuccessListener<? super TResult> onSuccessListener);

    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWith(@kya Continuation<TResult, TContinuationResult> continuation) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@kya Continuation<TResult, Task<TContinuationResult>> continuation) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @l1b
    public abstract Exception getException();

    public abstract TResult getResult();

    public abstract <X extends Throwable> TResult getResult(@kya Class<X> cls) throws Throwable;

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    @kya
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@kya SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @kya
    public Task<TResult> addOnCanceledListener(@kya OnCanceledListener onCanceledListener) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @kya
    public Task<TResult> addOnCompleteListener(@kya OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWith(@kya Executor executor, @kya Continuation<TResult, TContinuationResult> continuation) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@kya Executor executor, @kya Continuation<TResult, Task<TContinuationResult>> continuation) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @kya
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@kya Executor executor, @kya SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @kya
    public Task<TResult> addOnCanceledListener(@kya Executor executor, @kya OnCanceledListener onCanceledListener) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @kya
    public Task<TResult> addOnCompleteListener(@kya Executor executor, @kya OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }
}
