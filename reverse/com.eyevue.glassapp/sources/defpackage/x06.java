package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class x06<T> extends n1<T, T> {
    public final sqc<? super T> c;

    public static final class a<T> extends it0<T, T> {
        public final sqc<? super T> f;

        public a(dq2<? super T> dq2Var, sqc<? super T> sqcVar) {
            super(dq2Var);
            this.f = sqcVar;
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            s5d<T> s5dVar = this.c;
            sqc<? super T> sqcVar = this.f;
            while (true) {
                T tPoll = s5dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (sqcVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.e == 2) {
                    s5dVar.request(1L);
                }
            }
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
            if (this.e != 0) {
                return this.a.tryOnNext(null);
            }
            try {
                return this.f.test(t) && this.a.tryOnNext((Object) t);
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T> extends mt0<T, T> implements dq2<T> {
        public final sqc<? super T> f;

        public b(oof<? super T> oofVar, sqc<? super T> sqcVar) {
            super(oofVar);
            this.f = sqcVar;
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            s5d<T> s5dVar = this.c;
            sqc<? super T> sqcVar = this.f;
            while (true) {
                T tPoll = s5dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (sqcVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.e == 2) {
                    s5dVar.request(1L);
                }
            }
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
            if (this.e != 0) {
                this.a.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.f.test(t);
                if (zTest) {
                    this.a.onNext((Object) t);
                }
                return zTest;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public x06(ww5<T> ww5Var, sqc<? super T> sqcVar) {
        super(ww5Var);
        this.c = sqcVar;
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
