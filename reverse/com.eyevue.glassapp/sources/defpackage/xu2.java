package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xu2<T> extends AtomicReference<o84> implements l1f<T>, o84, bh8 {
    private static final long serialVersionUID = -7012088219455310787L;
    public final tu2<? super T> a;
    public final tu2<? super Throwable> b;

    public xu2(tu2<? super T> onSuccess, tu2<? super Throwable> onError) {
        this.a = onSuccess;
        this.b = onError;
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
        return get() == c94.DISPOSED;
    }

    @Override // defpackage.l1f
    public void onError(Throwable e) {
        lazySet(c94.DISPOSED);
        try {
            this.b.accept(e);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(new an2(e, th));
        }
    }

    @Override // defpackage.l1f
    public void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }

    @Override // defpackage.l1f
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
