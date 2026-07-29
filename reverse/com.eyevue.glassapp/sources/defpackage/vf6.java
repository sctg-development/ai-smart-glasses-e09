package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class vf6 extends ch6 implements ExecutorService {
    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract ExecutorService p();

    @Override // java.util.concurrent.ExecutorService
    @wv1
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return p().awaitTermination(timeout, unit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        p().execute(command);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return p().invokeAll(tasks);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) p().invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return p().isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return p().isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        p().shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @vn1
    public List<Runnable> shutdownNow() {
        return p().shutdownNow();
    }

    public <T> Future<T> submit(Callable<T> task) {
        return p().submit(task);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        return p().invokeAll(tasks, timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) p().invokeAny(collection, j, timeUnit);
    }

    public Future<?> submit(Runnable task) {
        return p().submit(task);
    }

    public <T> Future<T> submit(Runnable task, @hzb T result) {
        return p().submit(task, result);
    }
}
