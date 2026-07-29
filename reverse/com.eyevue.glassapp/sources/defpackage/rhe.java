package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rhe implements p84 {
    public final AtomicReference<p84> a;

    public rhe() {
        this.a = new AtomicReference<>();
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this.a);
    }

    @g1b
    public p84 get() {
        p84 p84Var = this.a.get();
        return p84Var == d94.DISPOSED ? s94.disposed() : p84Var;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return d94.isDisposed(this.a.get());
    }

    public boolean replace(@g1b p84 p84Var) {
        return d94.replace(this.a, p84Var);
    }

    public boolean set(@g1b p84 p84Var) {
        return d94.set(this.a, p84Var);
    }

    public rhe(@g1b p84 p84Var) {
        this.a = new AtomicReference<>(p84Var);
    }
}
