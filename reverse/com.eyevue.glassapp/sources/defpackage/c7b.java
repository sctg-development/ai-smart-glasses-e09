package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c7b<T, K> extends x3<T, T> {
    public final fm6<? super T, K> b;
    public final iz0<? super K, ? super K> c;

    public static final class a<T, K> extends kt0<T, T> {
        public K C;
        public boolean F;
        public final fm6<? super T, K> f;
        public final iz0<? super K, ? super K> m;

        public a(vgb<? super T> vgbVar, fm6<? super T, K> fm6Var, iz0<? super K, ? super K> iz0Var) {
            super(vgbVar);
            this.f = fm6Var;
            this.m = iz0Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext((Object) t);
                return;
            }
            try {
                K kApply = this.f.apply(t);
                if (this.F) {
                    boolean zTest = this.m.test(this.C, kApply);
                    this.C = kApply;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.F = true;
                    this.C = kApply;
                }
                this.a.onNext((Object) t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f.apply(tPoll);
                if (!this.F) {
                    this.F = true;
                    this.C = kApply;
                    return tPoll;
                }
                if (!this.m.test(this.C, kApply)) {
                    this.C = kApply;
                    return tPoll;
                }
                this.C = kApply;
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public c7b(eeb<T> eebVar, fm6<? super T, K> fm6Var, iz0<? super K, ? super K> iz0Var) {
        super(eebVar);
        this.b = fm6Var;
        this.c = iz0Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c));
    }
}
