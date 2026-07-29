package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dp6<T> extends CountDownLatch implements yv9<T>, l1f<T>, mh2, Future<T>, o84 {
    public T a;
    public Throwable b;
    public final AtomicReference<o84> c;

    public dp6() {
        super(1);
        this.c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        o84 o84Var;
        c94 c94Var;
        do {
            o84Var = this.c.get();
            if (o84Var == this || o84Var == (c94Var = c94.DISPOSED)) {
                return false;
            }
        } while (!fra.a(this.c, o84Var, c94Var));
        if (o84Var != null) {
            o84Var.dispose();
        }
        countDown();
        return true;
    }

    @Override // defpackage.o84
    public void dispose() {
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            w51.verifyNonBlocking();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return c94.isDisposed(this.c.get());
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // defpackage.yv9
    public void onComplete() {
        o84 o84Var = this.c.get();
        if (o84Var == c94.DISPOSED) {
            return;
        }
        fra.a(this.c, o84Var, this);
        countDown();
    }

    @Override // defpackage.yv9, defpackage.l1f
    public void onError(Throwable t) {
        o84 o84Var;
        do {
            o84Var = this.c.get();
            if (o84Var == c94.DISPOSED) {
                dxd.onError(t);
                return;
            }
            this.b = t;
        } while (!fra.a(this.c, o84Var, this));
        countDown();
    }

    @Override // defpackage.yv9
    public void onSubscribe(o84 d) {
        c94.setOnce(this.c, d);
    }

    @Override // defpackage.yv9
    public void onSuccess(T t) {
        o84 o84Var = this.c.get();
        if (o84Var == c94.DISPOSED) {
            return;
        }
        this.a = t;
        fra.a(this.c, o84Var, this);
        countDown();
    }

    @Override // java.util.concurrent.Future
    public T get(long timeout, @iya TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            w51.verifyNonBlocking();
            if (!await(timeout, unit)) {
                throw new TimeoutException(bz4.timeoutMessage(timeout, unit));
            }
        }
        if (!isCancelled()) {
            Throwable th = this.b;
            if (th == null) {
                return this.a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
