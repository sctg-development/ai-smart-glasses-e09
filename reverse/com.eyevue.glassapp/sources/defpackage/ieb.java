package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ieb<T> extends x3<T, T> {
    public final eeb<? extends T> b;

    public static final class a<T> implements vgb<T> {
        public final vgb<? super T> a;
        public final eeb<? extends T> b;
        public boolean d = true;
        public final dhe c = new dhe();

        public a(vgb<? super T> vgbVar, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = eebVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
            } else {
                this.d = false;
                this.b.subscribe(this);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.d) {
                this.d = false;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.c.update(p84Var);
        }
    }

    public ieb(eeb<T> eebVar, eeb<? extends T> eebVar2) {
        super(eebVar);
        this.b = eebVar2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar, this.b);
        vgbVar.onSubscribe(aVar.c);
        this.a.subscribe(aVar);
    }
}
