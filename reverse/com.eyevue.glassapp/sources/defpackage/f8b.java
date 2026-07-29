package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class f8b<T> extends w3<T, T> {
    public final im6<? super T, ? extends zh2> b;
    public final boolean c;

    public static final class a<T> extends nt0<T> implements wgb<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        public final wgb<? super T> a;
        public final im6<? super T, ? extends zh2> c;
        public final boolean d;
        public o84 f;
        public volatile boolean m;
        public final mb0 b = new mb0();
        public final wm2 e = new wm2();

        /* JADX INFO: renamed from: f8b$a$a, reason: collision with other inner class name */
        public final class C0356a extends AtomicReference<o84> implements mh2, o84 {
            private static final long serialVersionUID = 8606673141535671828L;

            public C0356a() {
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

        public a(wgb<? super T> observer, im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
            this.a = observer;
            this.c = mapper;
            this.d = delayErrors;
            lazySet(1);
        }

        public void a(a<T>.C0356a inner) {
            this.e.delete(inner);
            onComplete();
        }

        public void b(a<T>.C0356a inner, Throwable e) {
            this.e.delete(inner);
            onError(e);
        }

        @Override // defpackage.exe
        public void clear() {
        }

        @Override // defpackage.o84
        public void dispose() {
            this.m = true;
            this.f.dispose();
            this.e.dispose();
            this.b.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return true;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (decrementAndGet() == 0) {
                this.b.tryTerminateConsumer(this.a);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.b.tryAddThrowableOrReport(e)) {
                if (this.d) {
                    if (decrementAndGet() == 0) {
                        this.b.tryTerminateConsumer(this.a);
                    }
                } else {
                    this.m = true;
                    this.f.dispose();
                    this.e.dispose();
                    this.b.tryTerminateConsumer(this.a);
                }
            }
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            try {
                zh2 zh2VarApply = this.c.apply(value);
                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                zh2 zh2Var = zh2VarApply;
                getAndIncrement();
                C0356a c0356a = new C0356a();
                if (this.m || !this.e.add(c0356a)) {
                    return;
                }
                zh2Var.subscribe(c0356a);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            return null;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return mode & 2;
        }
    }

    public f8b(deb<T> source, im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
        super(source);
        this.b = mapper;
        this.c = delayErrors;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
