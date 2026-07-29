package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class uz5<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends pza<R>> c;

    public static final class a<T, R> implements v76<T>, vof {
        public final oof<? super R> a;
        public final fm6<? super T, ? extends pza<R>> b;
        public boolean c;
        public vof d;

        public a(oof<? super R> oofVar, fm6<? super T, ? extends pza<R>> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.c) {
                if (t instanceof pza) {
                    pza pzaVar = (pza) t;
                    if (pzaVar.isOnError()) {
                        exd.onError(pzaVar.getError());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                pza pzaVar2 = (pza) d3b.requireNonNull(this.b.apply(t), "The selector returned a null Notification");
                if (pzaVar2.isOnError()) {
                    this.d.cancel();
                    onError(pzaVar2.getError());
                } else if (!pzaVar2.isOnComplete()) {
                    this.a.onNext((Object) pzaVar2.getValue());
                } else {
                    this.d.cancel();
                    onComplete();
                }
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
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.d.request(j);
        }
    }

    public uz5(ww5<T> ww5Var, fm6<? super T, ? extends pza<R>> fm6Var) {
        super(ww5Var);
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
