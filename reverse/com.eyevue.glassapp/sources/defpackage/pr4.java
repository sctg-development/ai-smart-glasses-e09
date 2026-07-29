package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pr4 extends AtomicReference<p84> implements nh2, p84, ch8 {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.ch8
    public boolean hasCustomOnError() {
        return false;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == d94.DISPOSED;
    }

    @Override // defpackage.nh2
    public void onComplete() {
        lazySet(d94.DISPOSED);
    }

    @Override // defpackage.nh2
    public void onError(Throwable th) {
        lazySet(d94.DISPOSED);
        exd.onError(new slb(th));
    }

    @Override // defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this, p84Var);
    }
}
