package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ddb<T> extends x3<T, T> {
    public final fz0<T, T, T> b;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public final fz0<T, T, T> b;
        public p84 c;
        public T d;
        public boolean e;

        public a(vgb<? super T> vgbVar, fz0<T, T, T> fz0Var) {
            this.a = vgbVar;
            this.b = fz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            vgb<? super T> vgbVar = this.a;
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                vgbVar.onNext(t);
                return;
            }
            try {
                ?? r4 = (T) d3b.requireNonNull(this.b.apply(t2, t), "The value returned by the accumulator is null");
                this.d = r4;
                vgbVar.onNext(r4);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ddb(eeb<T> eebVar, fz0<T, T, T> fz0Var) {
        super(eebVar);
        this.b = fz0Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
