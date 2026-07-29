package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dz0<T> extends AtomicReference<p84> implements m1f<T>, p84 {
    private static final long serialVersionUID = 4943102778943297569L;
    public final bz0<? super T, ? super Throwable> a;

    public dz0(bz0<? super T, ? super Throwable> bz0Var) {
        this.a = bz0Var;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == d94.DISPOSED;
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        try {
            lazySet(d94.DISPOSED);
            this.a.accept(null, th);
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
        try {
            lazySet(d94.DISPOSED);
            this.a.accept(t, null);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }
}
