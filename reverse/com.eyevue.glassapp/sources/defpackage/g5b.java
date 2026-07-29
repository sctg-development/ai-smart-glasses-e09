package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class g5b<T, U> extends pxe<U> implements qo6<U> {
    public final eeb<T> a;
    public final Callable<? extends U> b;
    public final bz0<? super U, ? super T> c;

    public static final class a<T, U> implements vgb<T>, p84 {
        public final m1f<? super U> a;
        public final bz0<? super U, ? super T> b;
        public final U c;
        public p84 d;
        public boolean e;

        public a(m1f<? super U> m1fVar, U u, bz0<? super U, ? super T> bz0Var) {
            this.a = m1fVar;
            this.b = bz0Var;
            this.c = u;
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
            this.a.onSuccess(this.c);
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
                this.b.accept(this.c, t);
            } catch (Throwable th) {
                this.d.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public g5b(eeb<T> eebVar, Callable<? extends U> callable, bz0<? super U, ? super T> bz0Var) {
        this.a = eebVar;
        this.b = callable;
        this.c = bz0Var;
    }

    @Override // defpackage.qo6
    public Observable<U> fuseToObservable() {
        return exd.onAssembly(new e5b(this.a, this.b, this.c));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super U> m1fVar) {
        try {
            this.a.subscribe(new a(m1fVar, d3b.requireNonNull(this.b.call(), "The initialSupplier returned a null value"), this.c));
        } catch (Throwable th) {
            vr4.error(th, m1fVar);
        }
    }
}
