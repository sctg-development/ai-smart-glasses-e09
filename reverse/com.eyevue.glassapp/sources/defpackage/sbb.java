package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sbb<T, R> extends x3<T, R> {
    public final fm6<? super Observable<T>, ? extends eeb<R>> b;

    public static final class a<T, R> implements vgb<T> {
        public final n1d<T> a;
        public final AtomicReference<p84> b;

        public a(n1d<T> n1dVar, AtomicReference<p84> atomicReference) {
            this.a = n1dVar;
            this.b = atomicReference;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.b, p84Var);
        }
    }

    public static final class b<T, R> extends AtomicReference<p84> implements vgb<R>, p84 {
        private static final long serialVersionUID = 854110278590336484L;
        public final vgb<? super R> a;
        public p84 b;

        public b(vgb<? super R> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            d94.dispose(this);
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.dispose(this);
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(R r) {
            this.a.onNext(r);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public sbb(eeb<T> eebVar, fm6<? super Observable<T>, ? extends eeb<R>> fm6Var) {
        super(eebVar);
        this.b = fm6Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        n1d n1dVarCreate = n1d.create();
        try {
            eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(n1dVarCreate), "The selector returned a null ObservableSource");
            b bVar = new b(vgbVar);
            eebVar.subscribe(bVar);
            this.a.subscribe(new a(n1dVarCreate, bVar));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }
}
