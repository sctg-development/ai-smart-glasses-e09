package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class a86<T> extends ie2 {
    public final ww5<T> a;
    public final fm6<? super T, ? extends ai2> b;
    public final boolean c;

    public static final class a<T> implements v76<T>, p84 {
        public static final C0004a C = new C0004a(null);
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> b;
        public final boolean c;
        public final nb0 d = new nb0();
        public final AtomicReference<C0004a> e = new AtomicReference<>();
        public volatile boolean f;
        public vof m;

        /* JADX INFO: renamed from: a86$a$a, reason: collision with other inner class name */
        public static final class C0004a extends AtomicReference<p84> implements nh2 {
            private static final long serialVersionUID = -8003404460084760287L;
            public final a<?> a;

            public C0004a(a<?> aVar) {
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
            AtomicReference<C0004a> atomicReference = this.e;
            C0004a c0004a = C;
            C0004a andSet = atomicReference.getAndSet(c0004a);
            if (andSet == null || andSet == c0004a) {
                return;
            }
            andSet.a();
        }

        public void b(C0004a c0004a) {
            if (fra.a(this.e, c0004a, null) && this.f) {
                Throwable thTerminate = this.d.terminate();
                if (thTerminate == null) {
                    this.a.onComplete();
                } else {
                    this.a.onError(thTerminate);
                }
            }
        }

        public void c(C0004a c0004a, Throwable th) {
            if (!fra.a(this.e, c0004a, null) || !this.d.addThrowable(th)) {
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
            this.m.cancel();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.get() == C;
        }

        @Override // defpackage.oof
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

        @Override // defpackage.oof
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

        @Override // defpackage.oof
        public void onNext(T t) {
            C0004a c0004a;
            try {
                ai2 ai2Var = (ai2) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null CompletableSource");
                C0004a c0004a2 = new C0004a(this);
                do {
                    c0004a = this.e.get();
                    if (c0004a == C) {
                        return;
                    }
                } while (!fra.a(this.e, c0004a, c0004a2));
                if (c0004a != null) {
                    c0004a.a();
                }
                ai2Var.subscribe(c0004a2);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.m.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.m, vofVar)) {
                this.m = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public a86(ww5<T> ww5Var, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
        this.a = ww5Var;
        this.b = fm6Var;
        this.c = z;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe((v76) new a(nh2Var, this.b, this.c));
    }
}
