package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pm1 extends AtomicReference<p84> implements nh2, p84, su2<Throwable>, ch8 {
    private static final long serialVersionUID = -4361286194466301354L;
    public final su2<? super Throwable> a;
    public final j8 b;

    public pm1(j8 j8Var) {
        this.a = this;
        this.b = j8Var;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.ch8
    public boolean hasCustomOnError() {
        return this.a != this;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == d94.DISPOSED;
    }

    @Override // defpackage.nh2
    public void onComplete() {
        try {
            this.b.run();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
        lazySet(d94.DISPOSED);
    }

    @Override // defpackage.nh2
    public void onError(Throwable th) {
        try {
            this.a.accept(th);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(th2);
        }
        lazySet(d94.DISPOSED);
    }

    @Override // defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this, p84Var);
    }

    @Override // defpackage.su2
    public void accept(Throwable th) {
        exd.onError(new slb(th));
    }

    public pm1(su2<? super Throwable> su2Var, j8 j8Var) {
        this.a = su2Var;
        this.b = j8Var;
    }
}
