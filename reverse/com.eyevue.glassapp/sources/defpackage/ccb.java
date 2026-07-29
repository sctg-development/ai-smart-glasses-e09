package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ccb<T, R> extends pxe<R> {
    public final eeb<T> a;
    public final R b;
    public final fz0<R, ? super T, R> c;

    public static final class a<T, R> implements vgb<T>, p84 {
        public final m1f<? super R> a;
        public final fz0<R, ? super T, R> b;
        public R c;
        public p84 d;

        public a(m1f<? super R> m1fVar, fz0<R, ? super T, R> fz0Var, R r) {
            this.a = m1fVar;
            this.c = r;
            this.b = fz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            R r = this.c;
            if (r != null) {
                this.c = null;
                this.a.onSuccess(r);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c == null) {
                exd.onError(th);
            } else {
                this.c = null;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            R r = this.c;
            if (r != null) {
                try {
                    this.c = (R) d3b.requireNonNull(this.b.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.d.dispose();
                    onError(th);
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ccb(eeb<T> eebVar, R r, fz0<R, ? super T, R> fz0Var) {
        this.a = eebVar;
        this.b = r;
        this.c = fz0Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.c, this.b));
    }
}
