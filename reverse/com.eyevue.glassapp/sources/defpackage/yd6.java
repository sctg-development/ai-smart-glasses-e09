package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yd6<T> extends AtomicReference<o84> implements wgb<T>, o84 {
    private static final long serialVersionUID = -4403180040475402120L;
    public final tqc<? super T> a;
    public final tu2<? super Throwable> b;
    public final k8 c;
    public boolean d;

    public yd6(tqc<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete) {
        this.a = onNext;
        this.b = onError;
        this.c = onComplete;
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return c94.isDisposed(get());
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        try {
            this.c.run();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        if (this.d) {
            dxd.onError(t);
            return;
        }
        this.d = true;
        try {
            this.b.accept(t);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(new an2(t, th));
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        if (this.d) {
            return;
        }
        try {
            if (this.a.test(t)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dispose();
            onError(th);
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }
}
