package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class zdb<T, U> extends x3<T, T> {
    public final eeb<U> b;

    public final class a implements vgb<U> {
        public final t50 a;
        public final b<T> b;
        public final pie<T> c;
        public p84 d;

        public a(t50 t50Var, b<T> bVar, pie<T> pieVar) {
            this.a = t50Var;
            this.b = bVar;
            this.c = pieVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b.d = true;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.dispose();
            this.c.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(U u) {
            this.d.dispose();
            this.b.d = true;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.setResource(1, p84Var);
            }
        }
    }

    public static final class b<T> implements vgb<T> {
        public final vgb<? super T> a;
        public final t50 b;
        public p84 c;
        public volatile boolean d;
        public boolean e;

        public b(vgb<? super T> vgbVar, t50 t50Var) {
            this.a = vgbVar;
            this.b = t50Var;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b.dispose();
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.dispose();
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.e) {
                this.a.onNext(t);
            } else if (this.d) {
                this.e = true;
                this.a.onNext(t);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.b.setResource(0, p84Var);
            }
        }
    }

    public zdb(eeb<T> eebVar, eeb<U> eebVar2) {
        super(eebVar);
        this.b = eebVar2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        pie pieVar = new pie(vgbVar);
        t50 t50Var = new t50(2);
        pieVar.onSubscribe(t50Var);
        b bVar = new b(pieVar, t50Var);
        this.b.subscribe(new a(t50Var, bVar, pieVar));
        this.a.subscribe(bVar);
    }
}
