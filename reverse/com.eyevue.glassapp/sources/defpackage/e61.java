package defpackage;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class e61<T> extends CountDownLatch implements l1f<T>, mh2, yv9<T> {
    public T a;
    public Throwable b;
    public o84 c;
    public volatile boolean d;

    public e61() {
        super(1);
    }

    public void a() {
        this.d = true;
        o84 o84Var = this.c;
        if (o84Var != null) {
            o84Var.dispose();
        }
    }

    public boolean blockingAwait(long timeout, TimeUnit unit) {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                if (!await(timeout, unit)) {
                    a();
                    return false;
                }
            } catch (InterruptedException e) {
                a();
                throw bz4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return true;
        }
        throw bz4.wrapOrThrow(th);
    }

    public void blockingConsume(tu2<? super T> tu2Var, tu2<? super Throwable> tu2Var2, k8 k8Var) {
        try {
            if (getCount() != 0) {
                try {
                    w51.verifyNonBlocking();
                    await();
                } catch (InterruptedException e) {
                    a();
                    tu2Var2.accept(e);
                    return;
                }
            }
            Throwable th = this.b;
            if (th != null) {
                tu2Var2.accept(th);
                return;
            }
            T t = this.a;
            if (t != null) {
                tu2Var.accept(t);
            } else {
                k8Var.run();
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            dxd.onError(th2);
        }
    }

    public T blockingGet() {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                a();
                throw bz4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw bz4.wrapOrThrow(th);
    }

    @Override // defpackage.mh2
    public void onComplete() {
        countDown();
    }

    @Override // defpackage.l1f
    public void onError(Throwable e) {
        this.b = e;
        countDown();
    }

    @Override // defpackage.l1f
    public void onSubscribe(o84 d) {
        this.c = d;
        if (this.d) {
            d.dispose();
        }
    }

    @Override // defpackage.l1f
    public void onSuccess(T value) {
        this.a = value;
        countDown();
    }

    public T blockingGet(T defaultValue) {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                a();
                throw bz4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            T t = this.a;
            return t != null ? t : defaultValue;
        }
        throw bz4.wrapOrThrow(th);
    }
}
