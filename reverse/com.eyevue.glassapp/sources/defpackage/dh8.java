package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dh8<T> extends AtomicReference<o84> implements wgb<T>, o84, bh8 {
    private static final long serialVersionUID = -7251123623727029452L;
    public final tu2<? super T> a;
    public final tu2<? super Throwable> b;
    public final k8 c;
    public final tu2<? super o84> d;

    public dh8(tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, tu2<? super o84> onSubscribe) {
        this.a = onNext;
        this.b = onError;
        this.c = onComplete;
        this.d = onSubscribe;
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

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(c94.DISPOSED);
        try {
            this.c.run();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        if (isDisposed()) {
            dxd.onError(t);
            return;
        }
        lazySet(c94.DISPOSED);
        try {
            this.b.accept(t);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(new an2(t, th));
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.a.accept(t);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        if (c94.setOnce(this, d)) {
            try {
                this.d.accept(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                d.dispose();
                onError(th);
            }
        }
    }
}
