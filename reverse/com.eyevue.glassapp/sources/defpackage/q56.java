package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q56<T, R> extends pxe<R> {
    public final p1d<T> a;
    public final R b;
    public final fz0<R, ? super T, R> c;

    public static final class a<T, R> implements v76<T>, p84 {
        public final m1f<? super R> a;
        public final fz0<R, ? super T, R> b;
        public R c;
        public vof d;

        public a(m1f<? super R> m1fVar, fz0<R, ? super T, R> fz0Var, R r) {
            this.a = m1fVar;
            this.c = r;
            this.b = fz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.cancel();
            this.d = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            R r = this.c;
            if (r != null) {
                this.c = null;
                this.d = cpf.CANCELLED;
                this.a.onSuccess(r);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c == null) {
                exd.onError(th);
                return;
            }
            this.c = null;
            this.d = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            R r = this.c;
            if (r != null) {
                try {
                    this.c = (R) d3b.requireNonNull(this.b.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.d.cancel();
                    onError(th);
                }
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

    public q56(p1d<T> p1dVar, R r, fz0<R, ? super T, R> fz0Var) {
        this.a = p1dVar;
        this.b = r;
        this.c = fz0Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.c, this.b));
    }
}
