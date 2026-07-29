package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i06<T> extends n1<T, T> {
    public final su2<? super vof> c;
    public final p79 d;
    public final j8 e;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public final su2<? super vof> b;
        public final p79 c;
        public final j8 d;
        public vof e;

        public a(oof<? super T> oofVar, su2<? super vof> su2Var, p79 p79Var, j8 j8Var) {
            this.a = oofVar;
            this.b = su2Var;
            this.d = j8Var;
            this.c = p79Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            vof vofVar = this.e;
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                this.e = cpfVar;
                try {
                    this.d.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
                vofVar.cancel();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e != cpf.CANCELLED) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.e != cpf.CANCELLED) {
                this.a.onError(th);
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            try {
                this.b.accept(vofVar);
                if (cpf.validate(this.e, vofVar)) {
                    this.e = vofVar;
                    this.a.onSubscribe(this);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vofVar.cancel();
                this.e = cpf.CANCELLED;
                ps4.error(th, this.a);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            try {
                this.c.accept(j);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
            this.e.request(j);
        }
    }

    public i06(ww5<T> ww5Var, su2<? super vof> su2Var, p79 p79Var, j8 j8Var) {
        super(ww5Var);
        this.c = su2Var;
        this.d = p79Var;
        this.e = j8Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e));
    }
}
