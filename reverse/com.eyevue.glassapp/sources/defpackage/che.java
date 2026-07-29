package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class che extends AtomicReference<o84> implements o84 {
    private static final long serialVersionUID = -754898800686245608L;

    public che() {
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return c94.isDisposed(get());
    }

    public boolean replace(o84 next) {
        return c94.replace(this, next);
    }

    public boolean update(o84 next) {
        return c94.set(this, next);
    }

    public che(o84 initial) {
        lazySet(initial);
    }
}
