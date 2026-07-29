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
public final class hp6<T> extends CountDownLatch implements u76<T>, Future<T>, vof {
    public T a;
    public Throwable b;
    public final AtomicReference<vof> c;

    public hp6() {
        super(1);
        this.c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        vof vofVar;
        bpf bpfVar;
        do {
            vofVar = this.c.get();
            if (vofVar == this || vofVar == (bpfVar = bpf.CANCELLED)) {
                return false;
            }
        } while (!fra.a(this.c, vofVar, bpfVar));
        if (vofVar != null) {
            vofVar.cancel();
        }
        countDown();
        return true;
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
        return this.c.get() == bpf.CANCELLED;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (this.a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        vof vofVar = this.c.get();
        if (vofVar == this || vofVar == bpf.CANCELLED || !fra.a(this.c, vofVar, this)) {
            return;
        }
        countDown();
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        vof vofVar;
        if (this.b != null || (vofVar = this.c.get()) == this || vofVar == bpf.CANCELLED || !fra.a(this.c, vofVar, this)) {
            dxd.onError(t);
        } else {
            this.b = t;
            countDown();
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
        } else {
            this.c.get().cancel();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        bpf.setOnce(this.c, s, Long.MAX_VALUE);
    }

    @Override // defpackage.vof
    public void request(long n) {
    }

    @Override // defpackage.vof
    public void cancel() {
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
