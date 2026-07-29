package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class e8b<T> extends x3<T, T> {
    public final fm6<? super T, ? extends ai2> b;
    public final boolean c;

    public static final class a<T> extends ot0<T> implements vgb<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        public final vgb<? super T> a;
        public final fm6<? super T, ? extends ai2> c;
        public final boolean d;
        public p84 f;
        public volatile boolean m;
        public final nb0 b = new nb0();
        public final xm2 e = new xm2();

        /* JADX INFO: renamed from: e8b$a$a, reason: collision with other inner class name */
        public final class C0333a extends AtomicReference<p84> implements nh2, p84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0333a() {
            }

            @Override // defpackage.p84
            public void dispose() {
                d94.dispose(this);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return d94.isDisposed(get());
            }

            @Override // defpackage.nh2
            public void onComplete() {
                a.this.a(this);
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                a.this.b(this, th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }
        }

        public a(vgb<? super T> vgbVar, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
            this.a = vgbVar;
            this.c = fm6Var;
            this.d = z;
            lazySet(1);
        }

        public void a(a<T>.C0333a c0333a) {
            this.e.delete(c0333a);
            onComplete();
        }

        public void b(a<T>.C0333a c0333a, Throwable th) {
            this.e.delete(c0333a);
            onError(th);
        }

        @Override // defpackage.fxe
        public void clear() {
        }

        @Override // defpackage.p84
        public void dispose() {
            this.m = true;
            this.f.dispose();
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return true;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thTerminate = this.b.terminate();
                if (thTerminate != null) {
                    this.a.onError(thTerminate);
                } else {
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.b.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.d) {
                if (decrementAndGet() == 0) {
                    this.a.onError(this.b.terminate());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.a.onError(this.b.terminate());
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            try {
                ai2 ai2Var = (ai2) d3b.requireNonNull(this.c.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                C0333a c0333a = new C0333a();
                if (this.m || !this.e.add(c0333a)) {
                    return;
                }
                ai2Var.subscribe(c0333a);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            return null;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return i & 2;
        }
    }

    public e8b(eeb<T> eebVar, fm6<? super T, ? extends ai2> fm6Var, boolean z) {
        super(eebVar);
        this.b = fm6Var;
        this.c = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c));
    }
}
