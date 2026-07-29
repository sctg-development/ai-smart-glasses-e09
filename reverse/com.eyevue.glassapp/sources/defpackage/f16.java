package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class f16<T> extends he2 implements lo6<T> {
    public final vw5<T> a;
    public final im6<? super T, ? extends zh2> b;
    public final int c;
    public final boolean d;

    public static final class a<T> extends AtomicInteger implements u76<T>, o84 {
        private static final long serialVersionUID = 8443155186132538303L;
        public volatile boolean C;
        public final mh2 a;
        public final im6<? super T, ? extends zh2> c;
        public final boolean d;
        public final int f;
        public vof m;
        public final mb0 b = new mb0();
        public final wm2 e = new wm2();

        /* JADX INFO: renamed from: f16$a$a, reason: collision with other inner class name */
        public final class C0351a extends AtomicReference<o84> implements mh2, o84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0351a() {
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

        public a(mh2 observer, im6<? super T, ? extends zh2> mapper, boolean delayErrors, int maxConcurrency) {
            this.a = observer;
            this.c = mapper;
            this.d = delayErrors;
            this.f = maxConcurrency;
            lazySet(1);
        }

        public void a(a<T>.C0351a inner) {
            this.e.delete(inner);
            onComplete();
        }

        public void b(a<T>.C0351a inner, Throwable e) {
            this.e.delete(inner);
            onError(e);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.C = true;
            this.m.cancel();
            this.e.dispose();
            this.b.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (decrementAndGet() == 0) {
                this.b.tryTerminateConsumer(this.a);
            } else if (this.f != Integer.MAX_VALUE) {
                this.m.request(1L);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            if (this.b.tryAddThrowableOrReport(e)) {
                if (!this.d) {
                    this.C = true;
                    this.m.cancel();
                    this.e.dispose();
                    this.b.tryTerminateConsumer(this.a);
                    return;
                }
                if (decrementAndGet() == 0) {
                    this.b.tryTerminateConsumer(this.a);
                } else if (this.f != Integer.MAX_VALUE) {
                    this.m.request(1L);
                }
            }
        }

        @Override // defpackage.oof
        public void onNext(T value) {
            try {
                zh2 zh2VarApply = this.c.apply(value);
                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                zh2 zh2Var = zh2VarApply;
                getAndIncrement();
                C0351a c0351a = new C0351a();
                if (this.C || !this.e.add(c0351a)) {
                    return;
                }
                zh2Var.subscribe(c0351a);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.m.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.m, s)) {
                this.m = s;
                this.a.onSubscribe(this);
                int i = this.f;
                if (i == Integer.MAX_VALUE) {
                    s.request(Long.MAX_VALUE);
                } else {
                    s.request(i);
                }
            }
        }
    }

    public f16(vw5<T> source, im6<? super T, ? extends zh2> mapper, boolean delayErrors, int maxConcurrency) {
        this.a = source;
        this.b = mapper;
        this.d = delayErrors;
        this.c = maxConcurrency;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new d16(this.a, this.b, this.d, this.c));
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe((u76) new a(observer, this.b, this.d, this.c));
    }
}
