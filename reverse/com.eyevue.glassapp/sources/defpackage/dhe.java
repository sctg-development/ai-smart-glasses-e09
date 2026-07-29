package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dhe extends AtomicReference<p84> implements p84 {
    private static final long serialVersionUID = -754898800686245608L;

    public dhe() {
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return d94.isDisposed(get());
    }

    public boolean replace(p84 p84Var) {
        return d94.replace(this, p84Var);
    }

    public boolean update(p84 p84Var) {
        return d94.set(this, p84Var);
    }

    public dhe(p84 p84Var) {
        lazySet(p84Var);
    }
}
