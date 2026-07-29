package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ngb<T, U, R> extends x3<T, R> {
    public final fz0<? super T, ? super U, ? extends R> b;
    public final eeb<? extends U> c;

    public static final class a<T, U, R> extends AtomicReference<U> implements vgb<T>, p84 {
        private static final long serialVersionUID = -312246233408980075L;
        public final vgb<? super R> a;
        public final fz0<? super T, ? super U, ? extends R> b;
        public final AtomicReference<p84> c = new AtomicReference<>();
        public final AtomicReference<p84> d = new AtomicReference<>();

        public a(vgb<? super R> vgbVar, fz0<? super T, ? super U, ? extends R> fz0Var) {
            this.a = vgbVar;
            this.b = fz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.c);
            d94.dispose(this.d);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.c.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            d94.dispose(this.d);
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.dispose(this.d);
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            U u = get();
            if (u != null) {
                try {
                    this.a.onNext(d3b.requireNonNull(this.b.apply(t, u), "The combiner returned a null value"));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    dispose();
                    this.a.onError(th);
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.c, p84Var);
        }

        public void otherError(Throwable th) {
            d94.dispose(this.c);
            this.a.onError(th);
        }

        public boolean setOther(p84 p84Var) {
            return d94.setOnce(this.d, p84Var);
        }
    }

    public final class b implements vgb<U> {
        public final a<T, U, R> a;

        public b(a<T, U, R> aVar) {
            this.a = aVar;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.otherError(th);
        }

        @Override // defpackage.vgb
        public void onNext(U u) {
            this.a.lazySet(u);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.setOther(p84Var);
        }
    }

    public ngb(eeb<T> eebVar, fz0<? super T, ? super U, ? extends R> fz0Var, eeb<? extends U> eebVar2) {
        super(eebVar);
        this.b = fz0Var;
        this.c = eebVar2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        pie pieVar = new pie(vgbVar);
        a aVar = new a(pieVar, this.b);
        pieVar.onSubscribe(aVar);
        this.c.subscribe(new b(aVar));
        this.a.subscribe(aVar);
    }
}
