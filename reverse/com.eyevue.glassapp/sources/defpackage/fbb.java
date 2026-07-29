package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fbb<T> extends x3<T, T> {
    public final fm6<? super Throwable, ? extends eeb<? extends T>> b;
    public final boolean c;

    public static final class a<T> implements vgb<T> {
        public final vgb<? super T> a;
        public final fm6<? super Throwable, ? extends eeb<? extends T>> b;
        public final boolean c;
        public final dhe d = new dhe();
        public boolean e;
        public boolean f;

        public a(vgb<? super T> vgbVar, fm6<? super Throwable, ? extends eeb<? extends T>> fm6Var, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = z;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.e) {
                if (this.f) {
                    exd.onError(th);
                    return;
                } else {
                    this.a.onError(th);
                    return;
                }
            }
            this.e = true;
            if (this.c && !(th instanceof Exception)) {
                this.a.onError(th);
                return;
            }
            try {
                eeb<? extends T> eebVarApply = this.b.apply(th);
                if (eebVarApply != null) {
                    eebVarApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.a.onError(nullPointerException);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d.replace(p84Var);
        }
    }

    public fbb(eeb<T> eebVar, fm6<? super Throwable, ? extends eeb<? extends T>> fm6Var, boolean z) {
        super(eebVar);
        this.b = fm6Var;
        this.c = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar, this.b, this.c);
        vgbVar.onSubscribe(aVar.d);
        this.a.subscribe(aVar);
    }
}
