package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o56<T> extends gr9<T> implements w47<T>, mo6<T> {
    public final ww5<T> a;
    public final fz0<T, T, T> b;

    public static final class a<T> implements v76<T>, p84 {
        public final zv9<? super T> a;
        public final fz0<T, T, T> b;
        public T c;
        public vof d;
        public boolean e;

        public a(zv9<? super T> zv9Var, fz0<T, T, T> fz0Var) {
            this.a = zv9Var;
            this.b = fz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.cancel();
            this.e = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            T t2 = this.c;
            if (t2 == null) {
                this.c = t;
                return;
            }
            try {
                this.c = (T) d3b.requireNonNull(this.b.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.d.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public o56(ww5<T> ww5Var, fz0<T, T, T> fz0Var) {
        this.a = ww5Var;
        this.b = fz0Var;
    }

    @Override // defpackage.mo6
    public ww5<T> fuseToFlowable() {
        return exd.onAssembly(new m56(this.a, this.b));
    }

    @Override // defpackage.w47
    public p1d<T> source() {
        return this.a;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe((v76) new a(zv9Var, this.b));
    }
}
