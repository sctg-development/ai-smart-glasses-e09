package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class e06<T> extends n1<T, T> {
    public final j8 c;

    public static final class a<T> extends qt0<T> implements dq2<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final dq2<? super T> a;
        public final j8 b;
        public vof c;
        public s5d<T> d;
        public boolean e;

        public a(dq2<? super T> dq2Var, j8 j8Var) {
            this.a = dq2Var;
            this.b = j8Var;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            a();
        }

        @Override // defpackage.fxe
        public void clear() {
            this.d.clear();
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                if (vofVar instanceof s5d) {
                    this.d = (s5d) vofVar;
                }
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll = this.d.poll();
            if (tPoll == null && this.e) {
                a();
            }
            return tPoll;
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            s5d<T> s5dVar = this.d;
            if (s5dVar == null || (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = s5dVar.requestFusion(i);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            return this.a.tryOnNext(t);
        }
    }

    public static final class b<T> extends qt0<T> implements v76<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final oof<? super T> a;
        public final j8 b;
        public vof c;
        public s5d<T> d;
        public boolean e;

        public b(oof<? super T> oofVar, j8 j8Var) {
            this.a = oofVar;
            this.b = j8Var;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            a();
        }

        @Override // defpackage.fxe
        public void clear() {
            this.d.clear();
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                if (vofVar instanceof s5d) {
                    this.d = (s5d) vofVar;
                }
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll = this.d.poll();
            if (tPoll == null && this.e) {
                a();
            }
            return tPoll;
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            s5d<T> s5dVar = this.d;
            if (s5dVar == null || (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = s5dVar.requestFusion(i);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }
    }

    public e06(ww5<T> ww5Var, j8 j8Var) {
        super(ww5Var);
        this.c = j8Var;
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
