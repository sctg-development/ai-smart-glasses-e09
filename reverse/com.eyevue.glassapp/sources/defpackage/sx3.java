package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class sx3 implements ScheduledExecutorService {
    public final ExecutorService a;
    public final ScheduledExecutorService b;

    public sx3(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.a = executorService;
        this.b = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$schedule$0(Runnable runnable, tx3.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e) {
            bVar.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedule$1(final Runnable runnable, final tx3.b bVar) {
        this.a.execute(new Runnable() { // from class: mx3
            @Override // java.lang.Runnable
            public final void run() {
                sx3.lambda$schedule$0(runnable, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ScheduledFuture lambda$schedule$2(final Runnable runnable, long j, TimeUnit timeUnit, final tx3.b bVar) {
        return this.b.schedule(new Runnable() { // from class: kx3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$schedule$1(runnable, bVar);
            }
        }, j, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$schedule$3(Callable callable, tx3.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e) {
            bVar.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Future lambda$schedule$4(final Callable callable, final tx3.b bVar) throws Exception {
        return this.a.submit(new Runnable() { // from class: px3
            @Override // java.lang.Runnable
            public final void run() {
                sx3.lambda$schedule$3(callable, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ScheduledFuture lambda$schedule$5(final Callable callable, long j, TimeUnit timeUnit, final tx3.b bVar) {
        return this.b.schedule(new Callable() { // from class: qx3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$schedule$4(callable, bVar);
            }
        }, j, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scheduleAtFixedRate$6(Runnable runnable, tx3.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e) {
            bVar.setException(e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleAtFixedRate$7(final Runnable runnable, final tx3.b bVar) {
        this.a.execute(new Runnable() { // from class: rx3
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                sx3.lambda$scheduleAtFixedRate$6(runnable, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ScheduledFuture lambda$scheduleAtFixedRate$8(final Runnable runnable, long j, long j2, TimeUnit timeUnit, final tx3.b bVar) {
        return this.b.scheduleAtFixedRate(new Runnable() { // from class: jx3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$scheduleAtFixedRate$7(runnable, bVar);
            }
        }, j, j2, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleWithFixedDelay$10(final Runnable runnable, final tx3.b bVar) {
        this.a.execute(new Runnable() { // from class: hx3
            @Override // java.lang.Runnable
            public final void run() {
                sx3.lambda$scheduleWithFixedDelay$9(runnable, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ScheduledFuture lambda$scheduleWithFixedDelay$11(final Runnable runnable, long j, long j2, TimeUnit timeUnit, final tx3.b bVar) {
        return this.b.scheduleWithFixedDelay(new Runnable() { // from class: ix3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$scheduleWithFixedDelay$10(runnable, bVar);
            }
        }, j, j2, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scheduleWithFixedDelay$9(Runnable runnable, tx3.b bVar) {
        try {
            runnable.run();
        } catch (Exception e) {
            bVar.setException(e);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        return new tx3(new tx3.c() { // from class: gx3
            @Override // tx3.c
            public final ScheduledFuture addCompleter(tx3.b bVar) {
                return this.a.lambda$schedule$2(runnable, j, timeUnit, bVar);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new tx3(new tx3.c() { // from class: lx3
            @Override // tx3.c
            public final ScheduledFuture addCompleter(tx3.b bVar) {
                return this.a.lambda$scheduleAtFixedRate$8(runnable, j, j2, timeUnit, bVar);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        return new tx3(new tx3.c() { // from class: nx3
            @Override // tx3.c
            public final ScheduledFuture addCompleter(tx3.b bVar) {
                return this.a.lambda$scheduleWithFixedDelay$11(runnable, j, j2, timeUnit, bVar);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j, final TimeUnit timeUnit) {
        return new tx3(new tx3.c() { // from class: ox3
            @Override // tx3.c
            public final ScheduledFuture addCompleter(tx3.b bVar) {
                return this.a.lambda$schedule$5(callable, j, timeUnit, bVar);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.a.submit(runnable);
    }
}
