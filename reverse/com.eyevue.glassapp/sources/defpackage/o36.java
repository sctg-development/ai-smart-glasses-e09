package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class o36<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends R> c;
    public final fm6<? super Throwable, ? extends R> d;
    public final Callable<? extends R> e;

    public static final class a<T, R> extends x1f<T, R> {
        private static final long serialVersionUID = 2757120512858778108L;
        public final fm6<? super Throwable, ? extends R> C;
        public final Callable<? extends R> F;
        public final fm6<? super T, ? extends R> m;

        public a(oof<? super R> oofVar, fm6<? super T, ? extends R> fm6Var, fm6<? super Throwable, ? extends R> fm6Var2, Callable<? extends R> callable) {
            super(oofVar);
            this.m = fm6Var;
            this.C = fm6Var2;
            this.F = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onComplete() {
            try {
                a(d3b.requireNonNull(this.F.call(), "The onComplete publisher returned is null"));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onError(Throwable th) {
            try {
                a(d3b.requireNonNull(this.C.apply(th), "The onError publisher returned is null"));
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                Object objRequireNonNull = d3b.requireNonNull(this.m.apply(t), "The onNext publisher returned is null");
                this.d++;
                this.a.onNext(objRequireNonNull);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public o36(ww5<T> ww5Var, fm6<? super T, ? extends R> fm6Var, fm6<? super Throwable, ? extends R> fm6Var2, Callable<? extends R> callable) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = fm6Var2;
        this.e = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e));
    }
}
