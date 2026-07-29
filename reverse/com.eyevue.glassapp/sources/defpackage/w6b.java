package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class w6b<T, R> extends x3<T, R> {
    public final fm6<? super T, ? extends pza<R>> b;

    public static final class a<T, R> implements vgb<T>, p84 {
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends pza<R>> b;
        public boolean c;
        public p84 d;

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends pza<R>> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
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
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vgb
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
                    this.d.dispose();
                    onError(pzaVar2.getError());
                } else if (!pzaVar2.isOnComplete()) {
                    this.a.onNext((Object) pzaVar2.getValue());
                } else {
                    this.d.dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.d.dispose();
                onError(th);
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

    public w6b(eeb<T> eebVar, fm6<? super T, ? extends pza<R>> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
