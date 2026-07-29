package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class e94<T> implements wgb<T>, o84 {
    public final wgb<? super T> a;
    public final tu2<? super o84> b;
    public final k8 c;
    public o84 d;

    public e94(wgb<? super T> actual, tu2<? super o84> onSubscribe, k8 onDispose) {
        this.a = actual;
        this.b = onSubscribe;
        this.c = onDispose;
    }

    @Override // defpackage.o84
    public void dispose() {
        o84 o84Var = this.d;
        c94 c94Var = c94.DISPOSED;
        if (o84Var != c94Var) {
            this.d = c94Var;
            try {
                this.c.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            o84Var.dispose();
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        o84 o84Var = this.d;
        c94 c94Var = c94.DISPOSED;
        if (o84Var != c94Var) {
            this.d = c94Var;
            this.a.onComplete();
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        o84 o84Var = this.d;
        c94 c94Var = c94.DISPOSED;
        if (o84Var == c94Var) {
            dxd.onError(t);
        } else {
            this.d = c94Var;
            this.a.onError(t);
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        try {
            this.b.accept(d);
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            d.dispose();
            this.d = c94.DISPOSED;
            ur4.error(th, this.a);
        }
    }
}
