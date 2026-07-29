package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class geb<T> extends x3<T, T> {
    public final d6e b;

    public static final class a<T> extends AtomicReference<p84> implements vgb<T>, p84 {
        private static final long serialVersionUID = 8094547886072529208L;
        public final vgb<? super T> a;
        public final AtomicReference<p84> b = new AtomicReference<>();

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        public void a(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.b);
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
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

    public final class b implements Runnable {
        public final a<T> a;

        public b(a<T> aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            geb.this.a.subscribe(this.a);
        }
    }

    public geb(eeb<T> eebVar, d6e d6eVar) {
        super(eebVar);
        this.b = d6eVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        aVar.a(this.b.scheduleDirect(new b(aVar)));
    }
}
