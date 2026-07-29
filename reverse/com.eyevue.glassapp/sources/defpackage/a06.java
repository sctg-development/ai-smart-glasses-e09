package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class a06<T, K> extends n1<T, T> {
    public final fm6<? super T, K> c;
    public final iz0<? super K, ? super K> d;

    public static final class a<T, K> extends it0<T, T> {
        public K C;
        public boolean F;
        public final fm6<? super T, K> f;
        public final iz0<? super K, ? super K> m;

        public a(dq2<? super T> dq2Var, fm6<? super T, K> fm6Var, iz0<? super K, ? super K> iz0Var) {
            super(dq2Var);
            this.f = fm6Var;
            this.m = iz0Var;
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
                if (this.e != 1) {
                    this.b.request(1L);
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
                return this.a.tryOnNext((Object) t);
            }
            try {
                K kApply = this.f.apply(t);
                if (this.F) {
                    boolean zTest = this.m.test(this.C, kApply);
                    this.C = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.F = true;
                    this.C = kApply;
                }
                this.a.onNext((Object) t);
                return true;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T, K> extends mt0<T, T> implements dq2<T> {
        public K C;
        public boolean F;
        public final fm6<? super T, K> f;
        public final iz0<? super K, ? super K> m;

        public b(oof<? super T> oofVar, fm6<? super T, K> fm6Var, iz0<? super K, ? super K> iz0Var) {
            super(oofVar);
            this.f = fm6Var;
            this.m = iz0Var;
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
                if (this.e != 1) {
                    this.b.request(1L);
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
                this.a.onNext((Object) t);
                return true;
            }
            try {
                K kApply = this.f.apply(t);
                if (this.F) {
                    boolean zTest = this.m.test(this.C, kApply);
                    this.C = kApply;
                    if (zTest) {
                        return false;
                    }
                } else {
                    this.F = true;
                    this.C = kApply;
                }
                this.a.onNext((Object) t);
                return true;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public a06(ww5<T> ww5Var, fm6<? super T, K> fm6Var, iz0<? super K, ? super K> iz0Var) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = iz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (oofVar instanceof dq2) {
            this.b.subscribe((v76) new a((dq2) oofVar, this.c, this.d));
        } else {
            this.b.subscribe((v76) new b(oofVar, this.c, this.d));
        }
    }
}
