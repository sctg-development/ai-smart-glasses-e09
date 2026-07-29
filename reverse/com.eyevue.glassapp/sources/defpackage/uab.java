package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class uab<T> extends x3<T, T> {
    public final ai2 b;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = -4592979584110982903L;
        public final vgb<? super T> a;
        public final AtomicReference<p84> b = new AtomicReference<>();
        public final C0708a c = new C0708a(this);
        public final nb0 d = new nb0();
        public volatile boolean e;
        public volatile boolean f;

        /* JADX INFO: renamed from: uab$a$a, reason: collision with other inner class name */
        public static final class C0708a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<?> a;

            public C0708a(a<?> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.nh2
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                this.a.b(th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        public void a() {
            this.f = true;
            if (this.e) {
                r17.onComplete(this.a, this, this.d);
            }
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
            this.e = true;
            if (this.f) {
                r17.onComplete(this.a, this, this.d);
            }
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

    public uab(Observable<T> observable, ai2 ai2Var) {
        super(observable);
        this.b = ai2Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        this.a.subscribe(aVar);
        this.b.subscribe(aVar.c);
    }
}
