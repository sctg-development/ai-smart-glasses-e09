package defpackage;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class f61<T> extends CountDownLatch implements m1f<T>, nh2, zv9<T> {
    public T a;
    public Throwable b;
    public p84 c;
    public volatile boolean d;

    public f61() {
        super(1);
    }

    public void a() {
        this.d = true;
        p84 p84Var = this.c;
        if (p84Var != null) {
            p84Var.dispose();
        }
    }

    public boolean blockingAwait(long j, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                if (!await(j, timeUnit)) {
                    a();
                    return false;
                }
            } catch (InterruptedException e) {
                a();
                throw az4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return true;
        }
        throw az4.wrapOrThrow(th);
    }

    public T blockingGet() {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                a();
                throw az4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw az4.wrapOrThrow(th);
    }

    public Throwable blockingGetError() {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                a();
                return e;
            }
        }
        return this.b;
    }

    @Override // defpackage.nh2
    public void onComplete() {
        countDown();
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.b = th;
        countDown();
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        this.c = p84Var;
        if (this.d) {
            p84Var.dispose();
        }
    }

    @Override // defpackage.m1f
    public void onSuccess(T t) {
        this.a = t;
        countDown();
    }

    public Throwable blockingGetError(long j, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                if (!await(j, timeUnit)) {
                    a();
                    throw az4.wrapOrThrow(new TimeoutException(az4.timeoutMessage(j, timeUnit)));
                }
            } catch (InterruptedException e) {
                a();
                throw az4.wrapOrThrow(e);
            }
        }
        return this.b;
    }

    public T blockingGet(T t) {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                a();
                throw az4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            T t2 = this.a;
            return t2 != null ? t2 : t;
        }
        throw az4.wrapOrThrow(th);
    }
}
