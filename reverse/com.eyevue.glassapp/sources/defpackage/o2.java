package defpackage;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@wv1
@g17
@i48
public abstract class o2 extends AbstractExecutorService implements ay8 {
    @Override // java.util.concurrent.AbstractExecutorService
    @vn1
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, @hzb T value) {
        return rsg.q(runnable, value);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    @vn1
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return rsg.r(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, defpackage.ay8
    @vn1
    public lx8<?> submit(Runnable task) {
        return (lx8) super.submit(task);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, defpackage.ay8
    @vn1
    public <T> lx8<T> submit(Runnable task, @hzb T result) {
        return (lx8) super.submit(task, (Object) result);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, defpackage.ay8
    @vn1
    public <T> lx8<T> submit(Callable<T> task) {
        return (lx8) super.submit((Callable) task);
    }
}
