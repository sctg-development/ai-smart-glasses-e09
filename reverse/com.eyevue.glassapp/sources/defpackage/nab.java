package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class nab<T, U> extends x3<T, U> {
    public final fm6<? super T, ? extends U> b;

    public static final class a<T, U> extends kt0<T, U> {
        public final fm6<? super T, ? extends U> f;

        public a(vgb<? super U> vgbVar, fm6<? super T, ? extends U> fm6Var) {
            super(vgbVar);
            this.f = fm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                this.a.onNext((Object) d3b.requireNonNull(this.f.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public U poll() throws Exception {
            T tPoll = this.c.poll();
            if (tPoll != null) {
                return (U) d3b.requireNonNull(this.f.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public nab(eeb<T> eebVar, fm6<? super T, ? extends U> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
