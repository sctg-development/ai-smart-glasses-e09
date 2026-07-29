package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class nr9<T> extends AtomicReference<p84> implements zv9<T>, p84, ch8 {
    private static final long serialVersionUID = -6076952298809384986L;
    public final su2<? super T> a;
    public final su2<? super Throwable> b;
    public final j8 c;

    public nr9(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var) {
        this.a = su2Var;
        this.b = su2Var2;
        this.c = j8Var;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.ch8
    public boolean hasCustomOnError() {
        return this.b != ho6.f;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return d94.isDisposed(get());
    }

    @Override // defpackage.zv9, defpackage.nh2
    public void onComplete() {
        lazySet(d94.DISPOSED);
        try {
            this.c.run();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }

    @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        lazySet(d94.DISPOSED);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(th, th2));
        }
    }

    @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this, p84Var);
    }

    @Override // defpackage.zv9, defpackage.m1f
    public void onSuccess(T t) {
        lazySet(d94.DISPOSED);
        try {
            this.a.accept(t);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }
}
