package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c16<T> extends n1<T, T> {
    public final fm6<? super T, ? extends ai2> c;
    public final int d;
    public final boolean e;

    public static final class a<T> extends qt0<T> implements v76<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        public volatile boolean C;
        public final oof<? super T> a;
        public final fm6<? super T, ? extends ai2> c;
        public final boolean d;
        public final int f;
        public vof m;
        public final nb0 b = new nb0();
        public final xm2 e = new xm2();

        /* JADX INFO: renamed from: c16$a$a, reason: collision with other inner class name */
        public final class C0215a extends AtomicReference<p84> implements nh2, p84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0215a() {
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

        public a(oof<? super T> oofVar, fm6<? super T, ? extends ai2> fm6Var, boolean z, int i) {
            this.a = oofVar;
            this.c = fm6Var;
            this.d = z;
            this.f = i;
            lazySet(1);
        }

        public void a(a<T>.C0215a c0215a) {
            this.e.delete(c0215a);
            onComplete();
        }

        public void b(a<T>.C0215a c0215a, Throwable th) {
            this.e.delete(c0215a);
            onError(th);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.C = true;
            this.m.cancel();
            this.e.dispose();
        }

        @Override // defpackage.fxe
        public void clear() {
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return true;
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
                cancel();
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
                C0215a c0215a = new C0215a();
                if (this.C || !this.e.add(c0215a)) {
                    return;
                }
                ai2Var.subscribe(c0215a);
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

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            return null;
        }

        @Override // defpackage.vof
        public void request(long j) {
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return i & 2;
        }
    }

    public c16(ww5<T> ww5Var, fm6<? super T, ? extends ai2> fm6Var, boolean z, int i) {
        super(ww5Var);
        this.c = fm6Var;
        this.e = z;
        this.d = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.e, this.d));
    }
}
