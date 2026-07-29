package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c06<T> extends n1<T, T> {
    public final su2<? super T> c;

    public static final class a<T> extends it0<T, T> {
        public final su2<? super T> f;

        public a(dq2<? super T> dq2Var, su2<? super T> su2Var) {
            super(dq2Var);
            this.f = su2Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            boolean zTryOnNext = this.a.tryOnNext((Object) t);
            try {
                this.f.accept(t);
            } catch (Throwable th) {
                c(th);
            }
            return zTryOnNext;
        }
    }

    public static final class b<T> extends mt0<T, T> {
        public final su2<? super T> f;

        public b(oof<? super T> oofVar, su2<? super T> su2Var) {
            super(oofVar);
            this.f = su2Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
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

    public c06(ww5<T> ww5Var, su2<? super T> su2Var) {
        super(ww5Var);
        this.c = su2Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (oofVar instanceof dq2) {
            this.b.subscribe((v76) new a((dq2) oofVar, this.c));
        } else {
            this.b.subscribe((v76) new b(oofVar, this.c));
        }
    }
}
