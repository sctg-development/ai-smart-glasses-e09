package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class m36<T, U> extends n1<T, U> {
    public final fm6<? super T, ? extends U> c;

    public static final class a<T, U> extends it0<T, U> {
        public final fm6<? super T, ? extends U> f;

        public a(dq2<? super U> dq2Var, fm6<? super T, ? extends U> fm6Var) {
            super(dq2Var);
            this.f = fm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            try {
                return this.a.tryOnNext((Object) d3b.requireNonNull(this.f.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T, U> extends mt0<T, U> {
        public final fm6<? super T, ? extends U> f;

        public b(oof<? super U> oofVar, fm6<? super T, ? extends U> fm6Var) {
            super(oofVar);
            this.f = fm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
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

    public m36(ww5<T> ww5Var, fm6<? super T, ? extends U> fm6Var) {
        super(ww5Var);
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        if (oofVar instanceof dq2) {
            this.b.subscribe((v76) new a((dq2) oofVar, this.c));
        } else {
            this.b.subscribe((v76) new b(oofVar, this.c));
        }
    }
}
