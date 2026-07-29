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
public final class ip6<T> extends CountDownLatch implements v76<T>, Future<T>, vof {
    public T a;
    public Throwable b;
    public final AtomicReference<vof> c;

    public ip6() {
        super(1);
        this.c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        vof vofVar;
        cpf cpfVar;
        do {
            vofVar = this.c.get();
            if (vofVar == this || vofVar == (cpfVar = cpf.CANCELLED)) {
                return false;
            }
        } while (!fra.a(this.c, vofVar, cpfVar));
        if (vofVar != null) {
            vofVar.cancel();
        }
        countDown();
        return true;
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
        return this.c.get() == cpf.CANCELLED;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // defpackage.oof
    public void onComplete() {
        vof vofVar;
        if (this.a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            vofVar = this.c.get();
            if (vofVar == this || vofVar == cpf.CANCELLED) {
                return;
            }
        } while (!fra.a(this.c, vofVar, this));
        countDown();
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        vof vofVar;
        do {
            vofVar = this.c.get();
            if (vofVar == this || vofVar == cpf.CANCELLED) {
                exd.onError(th);
                return;
            }
            this.b = th;
        } while (!fra.a(this.c, vofVar, this));
        countDown();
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

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        cpf.setOnce(this.c, vofVar, Long.MAX_VALUE);
    }

    @Override // defpackage.vof
    public void request(long j) {
    }

    @Override // defpackage.vof
    public void cancel() {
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
