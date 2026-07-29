package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class or4 extends AtomicReference<o84> implements mh2, o84, bh8 {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.bh8
    public boolean hasCustomOnError() {
        return false;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get() == c94.DISPOSED;
    }

    @Override // defpackage.mh2
    public void onComplete() {
        lazySet(c94.DISPOSED);
    }

    @Override // defpackage.mh2
    public void onError(Throwable e) {
        lazySet(c94.DISPOSED);
        dxd.onError(new rlb(e));
    }

    @Override // defpackage.mh2
    public void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }
}
