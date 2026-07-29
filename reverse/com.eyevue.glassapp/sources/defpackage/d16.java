package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d16<T> extends m1<T, T> {
    public final im6<? super T, ? extends zh2> c;
    public final int d;
    public final boolean e;

    public static final class a<T> extends pt0<T> implements u76<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        public volatile boolean C;
        public final oof<? super T> a;
        public final im6<? super T, ? extends zh2> c;
        public final boolean d;
        public final int f;
        public vof m;
        public final mb0 b = new mb0();
        public final wm2 e = new wm2();

        /* JADX INFO: renamed from: d16$a$a, reason: collision with other inner class name */
        public final class C0314a extends AtomicReference<o84> implements mh2, o84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0314a() {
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

        public a(oof<? super T> subscriber, im6<? super T, ? extends zh2> mapper, boolean delayErrors, int maxConcurrency) {
            this.a = subscriber;
            this.c = mapper;
            this.d = delayErrors;
            this.f = maxConcurrency;
            lazySet(1);
        }

        public void a(a<T>.C0314a inner) {
            this.e.delete(inner);
            onComplete();
        }

        public void b(a<T>.C0314a inner, Throwable e) {
            this.e.delete(inner);
            onError(e);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.C = true;
            this.m.cancel();
            this.e.dispose();
            this.b.tryTerminateAndReport();
        }

        @Override // defpackage.exe
        public void clear() {
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return true;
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
                C0314a c0314a = new C0314a();
                if (this.C || !this.e.add(c0314a)) {
                    return;
                }
                zh2Var.subscribe(c0314a);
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

        @Override // defpackage.exe
        @h1b
        public T poll() {
            return null;
        }

        @Override // defpackage.vof
        public void request(long n) {
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return mode & 2;
        }
    }

    public d16(vw5<T> source, im6<? super T, ? extends zh2> mapper, boolean delayErrors, int maxConcurrency) {
        super(source);
        this.c = mapper;
        this.e = delayErrors;
        this.d = maxConcurrency;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> subscriber) {
        this.b.subscribe((u76) new a(subscriber, this.c, this.e, this.d));
    }
}
