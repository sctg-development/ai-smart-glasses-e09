package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public final class h51<T> extends CountDownLatch implements yv9<T>, l1f<T>, mh2, o84 {
    public T a;
    public Throwable b;
    public final che c;

    public h51() {
        super(1);
        this.c = new che();
    }

    public void blockingConsume(mh2 observer) {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                dispose();
                observer.onError(e);
                return;
            }
        }
        if (isDisposed()) {
            return;
        }
        Throwable th = this.b;
        if (th != null) {
            observer.onError(th);
        } else {
            observer.onComplete();
        }
    }

    @Override // defpackage.o84
    public void dispose() {
        this.c.dispose();
        countDown();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // defpackage.yv9
    public void onComplete() {
        this.c.lazySet(o84.disposed());
        countDown();
    }

    @Override // defpackage.yv9, defpackage.l1f
    public void onError(@iya Throwable e) {
        this.b = e;
        this.c.lazySet(o84.disposed());
        countDown();
    }

    @Override // defpackage.yv9
    public void onSubscribe(@iya o84 d) {
        c94.setOnce(this.c, d);
    }

    @Override // defpackage.yv9
    public void onSuccess(@iya T t) {
        this.a = t;
        this.c.lazySet(o84.disposed());
        countDown();
    }

    public void blockingConsume(l1f<? super T> l1fVar) {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                dispose();
                l1fVar.onError(e);
                return;
            }
        }
        if (isDisposed()) {
            return;
        }
        Throwable th = this.b;
        if (th != null) {
            l1fVar.onError(th);
        } else {
            l1fVar.onSuccess(this.a);
        }
    }

    public void blockingConsume(yv9<? super T> yv9Var) {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                dispose();
                yv9Var.onError(e);
                return;
            }
        }
        if (isDisposed()) {
            return;
        }
        Throwable th = this.b;
        if (th != null) {
            yv9Var.onError(th);
            return;
        }
        T t = this.a;
        if (t == null) {
            yv9Var.onComplete();
        } else {
            yv9Var.onSuccess(t);
        }
    }
}
