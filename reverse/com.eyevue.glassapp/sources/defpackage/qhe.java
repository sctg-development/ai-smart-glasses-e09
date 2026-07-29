package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qhe implements o84 {
    public final AtomicReference<o84> a;

    public qhe() {
        this.a = new AtomicReference<>();
    }

    @Override // defpackage.o84
    public void dispose() {
        c94.dispose(this.a);
    }

    @h1b
    public o84 get() {
        o84 o84Var = this.a.get();
        return o84Var == c94.DISPOSED ? o84.disposed() : o84Var;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return c94.isDisposed(this.a.get());
    }

    public boolean replace(@h1b o84 next) {
        return c94.replace(this.a, next);
    }

    public boolean set(@h1b o84 next) {
        return c94.set(this.a, next);
    }

    public qhe(@h1b o84 initialDisposable) {
        this.a = new AtomicReference<>(initialDisposable);
    }
}
