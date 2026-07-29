package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class om1 extends AtomicReference<o84> implements mh2, o84, bh8 {
    private static final long serialVersionUID = -4361286194466301354L;
    public final tu2<? super Throwable> a;
    public final k8 b;

    public om1(tu2<? super Throwable> onError, k8 onComplete) {
        this.a = onError;
        this.b = onComplete;
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.bh8
    public boolean hasCustomOnError() {
        return this.a != io6.f;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get() == c94.DISPOSED;
    }

    @Override // defpackage.mh2
    public void onComplete() {
        try {
            this.b.run();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
        lazySet(c94.DISPOSED);
    }

    @Override // defpackage.mh2
    public void onError(Throwable e) {
        try {
            this.a.accept(e);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
        lazySet(c94.DISPOSED);
    }

    @Override // defpackage.mh2
    public void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }
}
