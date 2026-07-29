package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class g7b<T> extends x3<T, T> {
    public final j8 b;

    public static final class a<T> extends ot0<T> implements vgb<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final vgb<? super T> a;
        public final j8 b;
        public p84 c;
        public k4d<T> d;
        public boolean e;

        public a(vgb<? super T> vgbVar, j8 j8Var) {
            this.a = vgbVar;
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

        @Override // defpackage.fxe
        public void clear() {
            this.d.clear();
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
            a();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                if (p84Var instanceof k4d) {
                    this.d = (k4d) p84Var;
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

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            k4d<T> k4dVar = this.d;
            if (k4dVar == null || (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = k4dVar.requestFusion(i);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }
    }

    public g7b(eeb<T> eebVar, j8 j8Var) {
        super(eebVar);
        this.b = j8Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
