package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class hbb<T> extends x3<T, T> {
    public final fm6<? super Throwable, ? extends T> b;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public final fm6<? super Throwable, ? extends T> b;
        public p84 c;

        public a(vgb<? super T> vgbVar, fm6<? super Throwable, ? extends T> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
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
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                T tApply = this.b.apply(th);
                if (tApply != null) {
                    this.a.onNext(tApply);
                    this.a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.a.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public hbb(eeb<T> eebVar, fm6<? super Throwable, ? extends T> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
