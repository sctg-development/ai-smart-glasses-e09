package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d51<T> extends CountDownLatch implements vgb<T>, p84 {
    public T a;
    public Throwable b;
    public p84 c;
    public volatile boolean d;

    public d51() {
        super(1);
    }

    public final T blockingGet() {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                dispose();
                throw az4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw az4.wrapOrThrow(th);
    }

    @Override // defpackage.p84
    public final void dispose() {
        this.d = true;
        p84 p84Var = this.c;
        if (p84Var != null) {
            p84Var.dispose();
        }
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public final void onComplete() {
        countDown();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public final void onSubscribe(p84 p84Var) {
        this.c = p84Var;
        if (this.d) {
            p84Var.dispose();
        }
    }
}
