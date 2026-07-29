package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class pab<T, R> extends x3<T, eeb<? extends R>> {
    public final fm6<? super T, ? extends eeb<? extends R>> b;
    public final fm6<? super Throwable, ? extends eeb<? extends R>> c;
    public final Callable<? extends eeb<? extends R>> d;

    public static final class a<T, R> implements vgb<T>, p84 {
        public final vgb<? super eeb<? extends R>> a;
        public final fm6<? super T, ? extends eeb<? extends R>> b;
        public final fm6<? super Throwable, ? extends eeb<? extends R>> c;
        public final Callable<? extends eeb<? extends R>> d;
        public p84 e;

        public a(vgb<? super eeb<? extends R>> vgbVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, fm6<? super Throwable, ? extends eeb<? extends R>> fm6Var2, Callable<? extends eeb<? extends R>> callable) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = fm6Var2;
            this.d = callable;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            try {
                this.a.onNext((eeb) d3b.requireNonNull(this.d.call(), "The onComplete ObservableSource returned is null"));
                this.a.onComplete();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                this.a.onNext((eeb) d3b.requireNonNull(this.c.apply(th), "The onError ObservableSource returned is null"));
                this.a.onComplete();
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            try {
                this.a.onNext((eeb) d3b.requireNonNull(this.b.apply(t), "The onNext ObservableSource returned is null"));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public pab(eeb<T> eebVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, fm6<? super Throwable, ? extends eeb<? extends R>> fm6Var2, Callable<? extends eeb<? extends R>> callable) {
        super(eebVar);
        this.b = fm6Var;
        this.c = fm6Var2;
        this.d = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super eeb<? extends R>> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d));
    }
}
