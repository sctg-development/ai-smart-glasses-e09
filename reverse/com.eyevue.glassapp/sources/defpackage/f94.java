package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f94<T> implements vgb<T>, p84 {
    public final vgb<? super T> a;
    public final su2<? super p84> b;
    public final j8 c;
    public p84 d;

    public f94(vgb<? super T> vgbVar, su2<? super p84> su2Var, j8 j8Var) {
        this.a = vgbVar;
        this.b = su2Var;
        this.c = j8Var;
    }

    @Override // defpackage.p84
    public void dispose() {
        p84 p84Var = this.d;
        d94 d94Var = d94.DISPOSED;
        if (p84Var != d94Var) {
            this.d = d94Var;
            try {
                this.c.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
            p84Var.dispose();
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        p84 p84Var = this.d;
        d94 d94Var = d94.DISPOSED;
        if (p84Var != d94Var) {
            this.d = d94Var;
            this.a.onComplete();
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        p84 p84Var = this.d;
        d94 d94Var = d94.DISPOSED;
        if (p84Var == d94Var) {
            exd.onError(th);
        } else {
            this.d = d94Var;
            this.a.onError(th);
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        try {
            this.b.accept(p84Var);
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            p84Var.dispose();
            this.d = d94.DISPOSED;
            vr4.error(th, this.a);
        }
    }
}
