package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q66<T> extends n1<T, T> {
    public final fz0<T, T, T> c;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public final fz0<T, T, T> b;
        public vof c;
        public T d;
        public boolean e;

        public a(oof<? super T> oofVar, fz0<T, T, T> fz0Var) {
            this.a = oofVar;
            this.b = fz0Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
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

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            oof<? super T> oofVar = this.a;
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                oofVar.onNext(t);
                return;
            }
            try {
                ?? r4 = (T) d3b.requireNonNull(this.b.apply(t2, t), "The value returned by the accumulator is null");
                this.d = r4;
                oofVar.onNext(r4);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }
    }

    public q66(ww5<T> ww5Var, fz0<T, T, T> fz0Var) {
        super(ww5Var);
        this.c = fz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
