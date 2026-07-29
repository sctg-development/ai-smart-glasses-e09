package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class meb<T> extends ie2 {
    public final Observable<T> a;
    public final fm6<? super T, ? extends ai2> b;
    public final boolean c;

    public static final class a<T> implements vgb<T>, p84 {
        public static final C0542a C = new C0542a(null);
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> b;
        public final boolean c;
        public final nb0 d = new nb0();
        public final AtomicReference<C0542a> e = new AtomicReference<>();
        public volatile boolean f;
        public p84 m;

        /* JADX INFO: renamed from: meb$a$a, reason: collision with other inner class name */
        public static final class C0542a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = -8003404460084760287L;
            public final a<?> a;

            public C0542a(a<?> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.nh2
            public void onComplete() {
                this.a.b(this);
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                this.a.c(this, th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(nh2 nh2Var, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
            this.a = nh2Var;
            this.b = fm6Var;
            this.c = z;
        }

        public void a() {
            AtomicReference<C0542a> atomicReference = this.e;
            C0542a c0542a = C;
            C0542a andSet = atomicReference.getAndSet(c0542a);
            if (andSet == null || andSet == c0542a) {
                return;
            }
            andSet.a();
        }

        public void b(C0542a c0542a) {
            if (fra.a(this.e, c0542a, null) && this.f) {
                Throwable thTerminate = this.d.terminate();
                if (thTerminate == null) {
                    this.a.onComplete();
                } else {
                    this.a.onError(thTerminate);
                }
            }
        }

        public void c(C0542a c0542a, Throwable th) {
            if (!fra.a(this.e, c0542a, null) || !this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.c) {
                if (this.f) {
                    this.a.onError(this.d.terminate());
                    return;
                }
                return;
            }
            dispose();
            Throwable thTerminate = this.d.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.m.dispose();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.get() == C;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.f = true;
            if (this.e.get() == null) {
                Throwable thTerminate = this.d.terminate();
                if (thTerminate == null) {
                    this.a.onComplete();
                } else {
                    this.a.onError(thTerminate);
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.c) {
                onComplete();
                return;
            }
            a();
            Throwable thTerminate = this.d.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            C0542a c0542a;
            try {
                ai2 ai2Var = (ai2) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null CompletableSource");
                C0542a c0542a2 = new C0542a(this);
                do {
                    c0542a = this.e.get();
                    if (c0542a == C) {
                        return;
                    }
                } while (!fra.a(this.e, c0542a, c0542a2));
                if (c0542a != null) {
                    c0542a.a();
                }
                ai2Var.subscribe(c0542a2);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.m.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.m, p84Var)) {
                this.m = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public meb(Observable<T> observable, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
        this.a = observable;
        this.b = fm6Var;
        this.c = z;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        if (y3e.a(this.a, this.b, nh2Var)) {
            return;
        }
        this.a.subscribe(new a(nh2Var, this.b, this.c));
    }
}
