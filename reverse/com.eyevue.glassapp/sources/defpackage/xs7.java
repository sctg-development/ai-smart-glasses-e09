package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xs7 implements Callable<Void>, o84 {
    public static final FutureTask<Void> f = new FutureTask<>(io6.b, null);
    public final Runnable a;
    public final ExecutorService d;
    public Thread e;
    public final AtomicReference<Future<?>> c = new AtomicReference<>();
    public final AtomicReference<Future<?>> b = new AtomicReference<>();

    public xs7(Runnable task, ExecutorService executor) {
        this.a = task;
        this.d = executor;
    }

    public void a(Future<?> f2) {
        Future<?> future;
        do {
            future = this.c.get();
            if (future == f) {
                f2.cancel(this.e != Thread.currentThread());
                return;
            }
        } while (!fra.a(this.c, future, f2));
    }

    public void b(Future<?> f2) {
        Future<?> future;
        do {
            future = this.b.get();
            if (future == f) {
                f2.cancel(this.e != Thread.currentThread());
                return;
            }
        } while (!fra.a(this.b, future, f2));
    }

    @Override // defpackage.o84
    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.c;
        FutureTask<Void> futureTask = f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.e != Thread.currentThread());
        }
        Future<?> andSet2 = this.b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.e != Thread.currentThread());
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.c.get() == f;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        this.e = Thread.currentThread();
        try {
            this.a.run();
            this.e = null;
            b(this.d.submit(this));
            return null;
        } catch (Throwable th) {
            this.e = null;
            dxd.onError(th);
            throw th;
        }
    }
}
