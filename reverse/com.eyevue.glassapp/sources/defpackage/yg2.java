package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yg2 extends ie2 {
    public final p1d<? extends ai2> a;
    public final int b;
    public final boolean c;

    public static final class a extends AtomicInteger implements v76<ai2>, p84 {
        private static final long serialVersionUID = -2108443387387077490L;
        public final nh2 a;
        public final int b;
        public final boolean c;
        public vof f;
        public final xm2 e = new xm2();
        public final nb0 d = new nb0();

        /* JADX INFO: renamed from: yg2$a$a, reason: collision with other inner class name */
        public final class C0800a extends AtomicReference<p84> implements nh2, p84 {
            private static final long serialVersionUID = 251330541679988317L;

            public C0800a() {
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

        public a(nh2 nh2Var, int i, boolean z) {
            this.a = nh2Var;
            this.b = i;
            this.c = z;
            lazySet(1);
        }

        public void a(C0800a c0800a) {
            this.e.delete(c0800a);
            if (decrementAndGet() != 0) {
                if (this.b != Integer.MAX_VALUE) {
                    this.f.request(1L);
                }
            } else {
                Throwable th = this.d.get();
                if (th != null) {
                    this.a.onError(th);
                } else {
                    this.a.onComplete();
                }
            }
        }

        public void b(C0800a c0800a, Throwable th) {
            this.e.delete(c0800a);
            if (!this.c) {
                this.f.cancel();
                this.e.dispose();
                if (!this.d.addThrowable(th)) {
                    exd.onError(th);
                    return;
                } else {
                    if (getAndSet(0) > 0) {
                        this.a.onError(this.d.terminate());
                        return;
                    }
                    return;
                }
            }
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else if (decrementAndGet() == 0) {
                this.a.onError(this.d.terminate());
            } else if (this.b != Integer.MAX_VALUE) {
                this.f.request(1L);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.f.cancel();
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (decrementAndGet() == 0) {
                if (this.d.get() != null) {
                    this.a.onError(this.d.terminate());
                } else {
                    this.a.onComplete();
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                if (!this.d.addThrowable(th)) {
                    exd.onError(th);
                    return;
                } else {
                    if (decrementAndGet() == 0) {
                        this.a.onError(this.d.terminate());
                        return;
                    }
                    return;
                }
            }
            this.e.dispose();
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else if (getAndSet(0) > 0) {
                this.a.onError(this.d.terminate());
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                this.a.onSubscribe(this);
                int i = this.b;
                if (i == Integer.MAX_VALUE) {
                    vofVar.request(Long.MAX_VALUE);
                } else {
                    vofVar.request(i);
                }
            }
        }

        @Override // defpackage.oof
        public void onNext(ai2 ai2Var) {
            getAndIncrement();
            C0800a c0800a = new C0800a();
            this.e.add(c0800a);
            ai2Var.subscribe(c0800a);
        }
    }

    public yg2(p1d<? extends ai2> p1dVar, int i, boolean z) {
        this.a = p1dVar;
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b, this.c));
    }
}
