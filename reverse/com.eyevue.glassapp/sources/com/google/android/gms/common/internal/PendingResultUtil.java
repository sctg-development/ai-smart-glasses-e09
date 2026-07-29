package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class PendingResultUtil {
    private static final zas zaa = new zao();

    @KeepForSdk
    public interface ResultConverter<R extends Result, T> {
        @KeepForSdk
        @l1b
        T convert(@kya R r);
    }

    @kya
    @KeepForSdk
    public static <R extends Result, T extends Response<R>> Task<T> toResponseTask(@kya PendingResult<R> pendingResult, @kya T t) {
        return toTask(pendingResult, new zaq(t));
    }

    @kya
    @KeepForSdk
    public static <R extends Result, T> Task<T> toTask(@kya PendingResult<R> pendingResult, @kya ResultConverter<R, T> resultConverter) {
        zas zasVar = zaa;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pendingResult.addStatusListener(new zap(pendingResult, taskCompletionSource, resultConverter, zasVar));
        return taskCompletionSource.getTask();
    }

    @kya
    @KeepForSdk
    public static <R extends Result> Task<Void> toVoidTask(@kya PendingResult<R> pendingResult) {
        return toTask(pendingResult, new zar());
    }
}
