package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c51<T> extends CountDownLatch implements wgb<T>, o84 {
    public T a;
    public Throwable b;
    public o84 c;
    public volatile boolean d;

    public c51() {
        super(1);
    }

    public final T blockingGet() {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                dispose();
                throw bz4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw bz4.wrapOrThrow(th);
    }

    @Override // defpackage.o84
    public final void dispose() {
        this.d = true;
        o84 o84Var = this.c;
        if (o84Var != null) {
            o84Var.dispose();
        }
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onComplete() {
        countDown();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(o84 d) {
        this.c = d;
        if (this.d) {
            d.dispose();
        }
    }
}
