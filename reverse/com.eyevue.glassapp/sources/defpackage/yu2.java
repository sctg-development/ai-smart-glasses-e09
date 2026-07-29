package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yu2<T> extends AtomicReference<p84> implements m1f<T>, p84, ch8 {
    private static final long serialVersionUID = -7012088219455310787L;
    public final su2<? super T> a;
    public final su2<? super Throwable> b;

    public yu2(su2<? super T> su2Var, su2<? super Throwable> su2Var2) {
        this.a = su2Var;
        this.b = su2Var2;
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
        return get() == d94.DISPOSED;
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        lazySet(d94.DISPOSED);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(th, th2));
        }
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this, p84Var);
    }

    @Override // defpackage.m1f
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
