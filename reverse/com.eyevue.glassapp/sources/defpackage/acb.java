package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class acb<T> extends gr9<T> {
    public final eeb<T> a;
    public final fz0<T, T, T> b;

    public static final class a<T> implements vgb<T>, p84 {
        public final zv9<? super T> a;
        public final fz0<T, T, T> b;
        public boolean c;
        public T d;
        public p84 e;

        public a(zv9<? super T> zv9Var, fz0<T, T, T> fz0Var) {
            this.a = zv9Var;
            this.b = fz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            T t = this.d;
            this.d = null;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
                return;
            }
            this.c = true;
            this.d = null;
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.c) {
                return;
            }
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                return;
            }
            try {
                this.d = (T) d3b.requireNonNull(this.b.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.e.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public acb(eeb<T> eebVar, fz0<T, T, T> fz0Var) {
        this.a = eebVar;
        this.b = fz0Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
