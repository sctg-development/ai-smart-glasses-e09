package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cz0<T> extends AtomicReference<o84> implements l1f<T>, o84 {
    private static final long serialVersionUID = 4943102778943297569L;
    public final az0<? super T, ? super Throwable> a;

    public cz0(az0<? super T, ? super Throwable> onCallback) {
        this.a = onCallback;
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get() == c94.DISPOSED;
    }

    @Override // defpackage.l1f
    public void onError(Throwable e) {
        try {
            lazySet(c94.DISPOSED);
            this.a.accept(null, e);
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
        try {
            lazySet(c94.DISPOSED);
            this.a.accept(value, null);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }
}
