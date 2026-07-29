package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a1 extends AtomicReference<Future<?>> implements o84, n6e {
    public static final FutureTask<Void> d;
    public static final FutureTask<Void> e;
    private static final long serialVersionUID = 1811839108042568751L;
    public final Runnable a;
    public final boolean b;
    public Thread c;

    static {
        Runnable runnable = io6.b;
        d = new FutureTask<>(runnable, null);
        e = new FutureTask<>(runnable, null);
    }

    public a1(Runnable runnable, boolean interruptOnCancel) {
        this.a = runnable;
        this.b = interruptOnCancel;
    }

    private void cancelFuture(Future<?> future) {
        if (this.c == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.b);
        }
    }

    @Override // defpackage.o84
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == d || future == (futureTask = e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        cancelFuture(future);
    }

    @Override // defpackage.n6e
    public Runnable getWrappedRunnable() {
        return this.a;
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == d || future == e;
    }

    public final void setFuture(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == d) {
                return;
            }
            if (future2 == e) {
                cancelFuture(future);
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        String str;
        Future<?> future = get();
        if (future == d) {
            str = "Finished";
        } else if (future == e) {
            str = "Disposed";
        } else if (this.c != null) {
            str = "Running on " + this.c;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
