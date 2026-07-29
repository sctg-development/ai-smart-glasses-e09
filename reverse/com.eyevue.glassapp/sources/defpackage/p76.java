package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class p76<T> extends n1<T, T> {
    public final sqc<? super T> c;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public final sqc<? super T> b;
        public vof c;
        public boolean d;

        public a(oof<? super T> oofVar, sqc<? super T> sqcVar) {
            this.a = oofVar;
            this.b = sqcVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                this.a.onNext(t);
                return;
            }
            try {
                if (this.b.test(t)) {
                    this.c.request(1L);
                } else {
                    this.d = true;
                    this.a.onNext(t);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c.cancel();
                this.a.onError(th);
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

    public p76(ww5<T> ww5Var, sqc<? super T> sqcVar) {
        super(ww5Var);
        this.c = sqcVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
