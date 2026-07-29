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
public final class fp6<T> extends CountDownLatch implements vgb<T>, Future<T>, p84 {
    public T a;
    public Throwable b;
    public final AtomicReference<p84> c;

    public fp6() {
        super(1);
        this.c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        p84 p84Var;
        d94 d94Var;
        do {
            p84Var = this.c.get();
            if (p84Var == this || p84Var == (d94Var = d94.DISPOSED)) {
                return false;
            }
        } while (!fra.a(this.c, p84Var, d94Var));
        if (p84Var != null) {
            p84Var.dispose();
        }
        countDown();
        return true;
    }

    @Override // defpackage.p84
    public void dispose() {
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            x51.verifyNonBlocking();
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
        return d94.isDisposed(this.c.get());
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        p84 p84Var;
        if (this.a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            p84Var = this.c.get();
            if (p84Var == this || p84Var == d94.DISPOSED) {
                return;
            }
        } while (!fra.a(this.c, p84Var, this));
        countDown();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        p84 p84Var;
        if (this.b != null) {
            exd.onError(th);
            return;
        }
        this.b = th;
        do {
            p84Var = this.c.get();
            if (p84Var == this || p84Var == d94.DISPOSED) {
                exd.onError(th);
                return;
            }
        } while (!fra.a(this.c, p84Var, this));
        countDown();
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
        } else {
            this.c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this.c, p84Var);
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            x51.verifyNonBlocking();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(az4.timeoutMessage(j, timeUnit));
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
