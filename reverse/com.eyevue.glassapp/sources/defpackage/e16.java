package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class e16<T> extends ie2 implements mo6<T> {
    public final ww5<T> a;
    public final fm6<? super T, ? extends ai2> b;
    public final int c;
    public final boolean d;

    public static final class a<T> extends AtomicInteger implements v76<T>, p84 {
        private static final long serialVersionUID = 8443155186132538303L;
        public volatile boolean C;
        public final nh2 a;
        public final fm6<? super T, ? extends ai2> c;
        public final boolean d;
        public final int f;
        public vof m;
        public final nb0 b = new nb0();
        public final xm2 e = new xm2();

        /* JADX INFO: renamed from: e16$a$a, reason: collision with other inner class name */
        public final class C0329a extends AtomicReference<p84> implements nh2, p84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0329a() {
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

        public a(nh2 nh2Var, fm6<? super T, ? extends ai2> fm6Var, boolean z, int i) {
            this.a = nh2Var;
            this.c = fm6Var;
            this.d = z;
            this.f = i;
            lazySet(1);
        }

        public void a(a<T>.C0329a c0329a) {
            this.e.delete(c0329a);
            onComplete();
        }

        public void b(a<T>.C0329a c0329a, Throwable th) {
            this.e.delete(c0329a);
            onError(th);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.C = true;
            this.m.cancel();
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (decrementAndGet() != 0) {
                if (this.f != Integer.MAX_VALUE) {
                    this.m.request(1L);
                }
            } else {
                Throwable thTerminate = this.b.terminate();
                if (thTerminate != null) {
                    this.a.onError(thTerminate);
                } else {
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.b.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.d) {
                dispose();
                if (getAndSet(0) > 0) {
                    this.a.onError(this.b.terminate());
                    return;
                }
                return;
            }
            if (decrementAndGet() == 0) {
                this.a.onError(this.b.terminate());
            } else if (this.f != Integer.MAX_VALUE) {
                this.m.request(1L);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                ai2 ai2Var = (ai2) d3b.requireNonNull(this.c.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                C0329a c0329a = new C0329a();
                if (this.C || !this.e.add(c0329a)) {
                    return;
                }
                ai2Var.subscribe(c0329a);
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
                int i = this.f;
                if (i == Integer.MAX_VALUE) {
                    vofVar.request(Long.MAX_VALUE);
                } else {
                    vofVar.request(i);
                }
            }
        }
    }

    public e16(ww5<T> ww5Var, fm6<? super T, ? extends ai2> fm6Var, boolean z, int i) {
        this.a = ww5Var;
        this.b = fm6Var;
        this.d = z;
        this.c = i;
    }

    @Override // defpackage.mo6
    public ww5<T> fuseToFlowable() {
        return exd.onAssembly(new c16(this.a, this.b, this.d, this.c));
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe((v76) new a(nh2Var, this.b, this.d, this.c));
    }
}
