package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class e7b<T> extends x3<T, T> {
    public final su2<? super T> b;

    public static final class a<T> extends kt0<T, T> {
        public final su2<? super T> f;

        public a(vgb<? super T> vgbVar, su2<? super T> su2Var) {
            super(vgbVar);
            this.f = su2Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext((Object) t);
            if (this.e == 0) {
                try {
                    this.f.accept(t);
                } catch (Throwable th) {
                    c(th);
                }
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll = this.c.poll();
            if (tPoll != null) {
                this.f.accept(tPoll);
            }
            return tPoll;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public e7b(eeb<T> eebVar, su2<? super T> su2Var) {
        super(eebVar);
        this.b = su2Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
