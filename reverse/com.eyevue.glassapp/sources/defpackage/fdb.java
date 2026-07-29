package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class fdb<T, R> extends x3<T, R> {
    public final fz0<R, ? super T, R> b;
    public final Callable<R> c;

    public static final class a<T, R> implements vgb<T>, p84 {
        public final vgb<? super R> a;
        public final fz0<R, ? super T, R> b;
        public R c;
        public p84 d;
        public boolean e;

        public a(vgb<? super R> vgbVar, fz0<R, ? super T, R> fz0Var, R r) {
            this.a = vgbVar;
            this.b = fz0Var;
            this.c = r;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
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

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                R r = (R) d3b.requireNonNull(this.b.apply(this.c, t), "The accumulator returned a null value");
                this.c = r;
                this.a.onNext(r);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.d.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
                this.a.onNext(this.c);
            }
        }
    }

    public fdb(eeb<T> eebVar, Callable<R> callable, fz0<R, ? super T, R> fz0Var) {
        super(eebVar);
        this.b = fz0Var;
        this.c = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        try {
            this.a.subscribe(new a(vgbVar, this.b, d3b.requireNonNull(this.c.call(), "The seed supplied is null")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }
}
