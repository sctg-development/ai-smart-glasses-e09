package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ep6<T> extends CountDownLatch implements wgb<T>, Future<T>, o84 {
    public T a;
    public Throwable b;
    public final AtomicReference<o84> c;

    public ep6() {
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

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        o84 o84Var = this.c.get();
        if (o84Var == this || o84Var == c94.DISPOSED || !fra.a(this.c, o84Var, this)) {
            return;
        }
        countDown();
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        o84 o84Var;
        if (this.b != null || (o84Var = this.c.get()) == this || o84Var == c94.DISPOSED || !fra.a(this.c, o84Var, this)) {
            dxd.onError(t);
        } else {
            this.b = t;
            countDown();
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
        } else {
            this.c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        c94.setOnce(this.c, d);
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
