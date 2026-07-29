package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class w76<T> extends n1<T, T> {
    public final p1d<? extends T> c;

    public static final class a<T> implements v76<T> {
        public final oof<? super T> a;
        public final p1d<? extends T> b;
        public boolean d = true;
        public final xof c = new xof(false);

        public a(oof<? super T> oofVar, p1d<? extends T> p1dVar) {
            this.a = oofVar;
            this.b = p1dVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
            } else {
                this.d = false;
                this.b.subscribe(this);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                this.d = false;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.c.setSubscription(vofVar);
        }
    }

    public w76(ww5<T> ww5Var, p1d<? extends T> p1dVar) {
        super(ww5Var);
        this.c = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar, this.c);
        oofVar.onSubscribe(aVar.c);
        this.b.subscribe((v76) aVar);
    }
}
