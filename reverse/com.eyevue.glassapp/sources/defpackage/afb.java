package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class afb<T, U> extends x3<T, T> {
    public final eeb<? extends U> b;

    public static final class a<T, U> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = 1418547743690811973L;
        public final vgb<? super T> a;
        public final AtomicReference<p84> b = new AtomicReference<>();
        public final a<T, U>.C0010a c = new C0010a();
        public final nb0 d = new nb0();

        /* JADX INFO: renamed from: afb$a$a, reason: collision with other inner class name */
        public final class C0010a extends AtomicReference<p84> implements vgb<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            public C0010a() {
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a.this.a();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.b(th);
            }

            @Override // defpackage.vgb
            public void onNext(U u) {
                d94.dispose(this);
                a.this.a();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        public void a() {
            d94.dispose(this.b);
            r17.onComplete(this.a, this, this.d);
        }

        public void b(Throwable th) {
            d94.dispose(this.b);
            r17.onError(this.a, th, this, this.d);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.b);
            d94.dispose(this.c);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.b.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            d94.dispose(this.c);
            r17.onComplete(this.a, this, this.d);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.dispose(this.c);
            r17.onError(this.a, th, this, this.d);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            r17.onNext(this.a, t, this, this.d);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.b, p84Var);
        }
    }

    public afb(eeb<T> eebVar, eeb<? extends U> eebVar2) {
        super(eebVar);
        this.b = eebVar2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        this.b.subscribe(aVar.c);
        this.a.subscribe(aVar);
    }
}
