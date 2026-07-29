package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b1 extends AtomicReference<Future<?>> implements p84, m6e {
    public static final FutureTask<Void> c;
    public static final FutureTask<Void> d;
    private static final long serialVersionUID = 1811839108042568751L;
    public final Runnable a;
    public Thread b;

    static {
        Runnable runnable = ho6.b;
        c = new FutureTask<>(runnable, null);
        d = new FutureTask<>(runnable, null);
    }

    public b1(Runnable runnable) {
        this.a = runnable;
    }

    @Override // defpackage.p84
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == c || future == (futureTask = d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.b != Thread.currentThread());
    }

    @Override // defpackage.m6e
    public Runnable getWrappedRunnable() {
        return this.a;
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == c || future == d;
    }

    public final void setFuture(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == c) {
                return;
            }
            if (future2 == d) {
                future.cancel(this.b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }
}
