package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zg2 extends he2 {
    public final p1d<? extends zh2> a;
    public final int b;
    public final boolean c;

    public static final class a extends AtomicInteger implements u76<zh2>, o84 {
        private static final long serialVersionUID = -2108443387387077490L;
        public final mh2 a;
        public final int b;
        public final boolean c;
        public vof f;
        public final wm2 e = new wm2();
        public final mb0 d = new mb0();

        /* JADX INFO: renamed from: zg2$a$a, reason: collision with other inner class name */
        public final class C0818a extends AtomicReference<o84> implements mh2, o84 {
            private static final long serialVersionUID = 251330541679988317L;

            public C0818a() {
            }

            @Override // defpackage.o84
            public void dispose() {
                c94.dispose(this);
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return c94.isDisposed(get());
            }

            @Override // defpackage.mh2
            public void onComplete() {
                a.this.a(this);
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                a.this.b(this, e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }
        }

        public a(mh2 actual, int maxConcurrency, boolean delayErrors) {
            this.a = actual;
            this.b = maxConcurrency;
            this.c = delayErrors;
            lazySet(1);
        }

        public void a(C0818a inner) {
            this.e.delete(inner);
            if (decrementAndGet() == 0) {
                this.d.tryTerminateConsumer(this.a);
            } else if (this.b != Integer.MAX_VALUE) {
                this.f.request(1L);
            }
        }

        public void b(C0818a inner, Throwable t) {
            this.e.delete(inner);
            if (!this.c) {
                this.f.cancel();
                this.e.dispose();
                if (!this.d.tryAddThrowableOrReport(t) || getAndSet(0) <= 0) {
                    return;
                }
                this.d.tryTerminateConsumer(this.a);
                return;
            }
            if (this.d.tryAddThrowableOrReport(t)) {
                if (decrementAndGet() == 0) {
                    this.d.tryTerminateConsumer(this.a);
                } else if (this.b != Integer.MAX_VALUE) {
                    this.f.request(1L);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.f.cancel();
            this.e.dispose();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (decrementAndGet() == 0) {
                this.d.tryTerminateConsumer(this.a);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                if (this.d.tryAddThrowableOrReport(t) && decrementAndGet() == 0) {
                    this.d.tryTerminateConsumer(this.a);
                    return;
                }
                return;
            }
            this.e.dispose();
            if (!this.d.tryAddThrowableOrReport(t) || getAndSet(0) <= 0) {
                return;
            }
            this.d.tryTerminateConsumer(this.a);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                this.a.onSubscribe(this);
                int i = this.b;
                if (i == Integer.MAX_VALUE) {
                    s.request(Long.MAX_VALUE);
                } else {
                    s.request(i);
                }
            }
        }

        @Override // defpackage.oof
        public void onNext(zh2 t) {
            getAndIncrement();
            C0818a c0818a = new C0818a();
            this.e.add(c0818a);
            t.subscribe(c0818a);
        }
    }

    public zg2(p1d<? extends zh2> source, int maxConcurrency, boolean delayErrors) {
        this.a = source;
        this.b = maxConcurrency;
        this.c = delayErrors;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
