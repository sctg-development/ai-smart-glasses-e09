package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class mr9<T> extends AtomicReference<o84> implements yv9<T>, o84, bh8 {
    private static final long serialVersionUID = -6076952298809384986L;
    public final tu2<? super T> a;
    public final tu2<? super Throwable> b;
    public final k8 c;

    public mr9(tu2<? super T> onSuccess, tu2<? super Throwable> onError, k8 onComplete) {
        this.a = onSuccess;
        this.b = onError;
        this.c = onComplete;
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.bh8
    public boolean hasCustomOnError() {
        return this.b != io6.f;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return c94.isDisposed(get());
    }

    @Override // defpackage.yv9
    public void onComplete() {
        lazySet(c94.DISPOSED);
        try {
            this.c.run();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.yv9, defpackage.l1f
    public void onError(Throwable e) {
        lazySet(c94.DISPOSED);
        try {
            this.b.accept(e);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(new an2(e, th));
        }
    }

    @Override // defpackage.yv9
    public void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }

    @Override // defpackage.yv9
    public void onSuccess(T value) {
        lazySet(c94.DISPOSED);
        try {
            this.a.accept(value);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }
}
