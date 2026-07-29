package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d1 extends AtomicReference<o84> implements o84, bh8 {
    private static final long serialVersionUID = 8924480688481408726L;
    public final AtomicReference<v84> a;
    public final tu2<? super Throwable> b;
    public final k8 c;

    public d1(v84 composite, tu2<? super Throwable> onError, k8 onComplete) {
        this.b = onError;
        this.c = onComplete;
        this.a = new AtomicReference<>(composite);
    }

    public final void a() {
        v84 andSet = this.a.getAndSet(null);
        if (andSet != null) {
            andSet.delete(this);
        }
    }

    @Override // defpackage.o84
    public final void dispose() {
        c94.dispose(this);
        a();
    }

    @Override // defpackage.bh8
    public final boolean hasCustomOnError() {
        return this.b != io6.f;
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return c94.isDisposed(get());
    }

    public final void onComplete() {
        o84 o84Var = get();
        c94 c94Var = c94.DISPOSED;
        if (o84Var != c94Var) {
            lazySet(c94Var);
            try {
                this.c.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }
        a();
    }

    public final void onError(Throwable t) {
        o84 o84Var = get();
        c94 c94Var = c94.DISPOSED;
        if (o84Var != c94Var) {
            lazySet(c94Var);
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(new an2(t, th));
            }
        } else {
            dxd.onError(t);
        }
        a();
    }

    public final void onSubscribe(o84 d) {
        c94.setOnce(this, d);
    }
}
