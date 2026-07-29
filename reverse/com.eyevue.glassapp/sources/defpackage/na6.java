package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
@ma4("Use FluentFuture.from(Futures.immediate*Future) or SettableFuture")
public abstract class na6<V> extends e17<V> {

    public static abstract class a<V> extends na6<V> implements q1.i<V> {
        @Override // defpackage.q1, defpackage.lx8
        public final void addListener(Runnable listener, Executor executor) {
            super.addListener(listener, executor);
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        @vn1
        public final boolean cancel(boolean mayInterruptIfRunning) {
            return super.cancel(mayInterruptIfRunning);
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        @vn1
        @hzb
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // defpackage.q1, java.util.concurrent.Future
        @vn1
        @hzb
        public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j, timeUnit);
        }
    }

    public static <V> na6<V> from(lx8<V> future) {
        return future instanceof na6 ? (na6) future : new zf6(future);
    }

    public final void addCallback(to6<? super V> callback, Executor executor) {
        np6.addCallback(this, callback, executor);
    }

    @n1c.a("AVAILABLE but requires exceptionType to be Throwable.class")
    @i48
    public final <X extends Throwable> na6<V> catching(Class<X> exceptionType, bn6<? super X, ? extends V> fallback, Executor executor) {
        return (na6) np6.catching(this, exceptionType, fallback, executor);
    }

    @n1c.a("AVAILABLE but requires exceptionType to be Throwable.class")
    @i48
    public final <X extends Throwable> na6<V> catchingAsync(Class<X> exceptionType, q90<? super X, ? extends V> fallback, Executor executor) {
        return (na6) np6.catchingAsync(this, exceptionType, fallback, executor);
    }

    public final <T> na6<T> transform(bn6<? super V, T> function, Executor executor) {
        return (na6) np6.transform(this, function, executor);
    }

    public final <T> na6<T> transformAsync(q90<? super V, T> function, Executor executor) {
        return (na6) np6.transformAsync(this, function, executor);
    }

    @g17
    @i48
    public final na6<V> withTimeout(long timeout, TimeUnit unit, ScheduledExecutorService scheduledExecutor) {
        return (na6) np6.withTimeout(this, timeout, unit, scheduledExecutor);
    }

    @Deprecated
    public static <V> na6<V> from(na6<V> future) {
        return (na6) bqc.checkNotNull(future);
    }
}
