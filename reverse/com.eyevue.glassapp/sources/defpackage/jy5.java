package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class jy5<T> extends he2 {
    public final vw5<T> a;
    public final im6<? super T, ? extends zh2> b;
    public final yw4 c;
    public final int d;

    public static final class a<T> extends dp2<T> implements o84 {
        private static final long serialVersionUID = 3610901111000061034L;
        public final mh2 F;
        public final im6<? super T, ? extends zh2> H;
        public final C0459a L;
        public volatile boolean M;
        public int N;

        /* JADX INFO: renamed from: jy5$a$a, reason: collision with other inner class name */
        public static final class C0459a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = 5638352172918776687L;
            public final a<?> a;

            public C0459a(a<?> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.mh2
            public void onComplete() {
                this.a.f();
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                this.a.g(e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }
        }

        public a(mh2 downstream, im6<? super T, ? extends zh2> mapper, yw4 errorMode, int prefetch) {
            super(prefetch, errorMode);
            this.F = downstream;
            this.H = mapper;
            this.L = new C0459a(this);
        }

        @Override // defpackage.dp2
        public void b() {
            this.L.a();
        }

        @Override // defpackage.dp2
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            yw4 yw4Var = this.c;
            exe<T> exeVar = this.d;
            mb0 mb0Var = this.a;
            boolean z = this.C;
            while (!this.m) {
                if (mb0Var.get() != null && (yw4Var == yw4.IMMEDIATE || (yw4Var == yw4.BOUNDARY && !this.M))) {
                    exeVar.clear();
                    mb0Var.tryTerminateConsumer(this.F);
                    return;
                }
                if (!this.M) {
                    boolean z2 = this.f;
                    try {
                        T tPoll = exeVar.poll();
                        boolean z3 = tPoll == null;
                        if (z2 && z3) {
                            mb0Var.tryTerminateConsumer(this.F);
                            return;
                        }
                        if (!z3) {
                            int i = this.b;
                            int i2 = i - (i >> 1);
                            if (!z) {
                                int i3 = this.N + 1;
                                if (i3 == i2) {
                                    this.N = 0;
                                    this.e.request(i2);
                                } else {
                                    this.N = i3;
                                }
                            }
                            try {
                                zh2 zh2VarApply = this.H.apply(tPoll);
                                Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                                zh2 zh2Var = zh2VarApply;
                                this.M = true;
                                zh2Var.subscribe(this.L);
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                exeVar.clear();
                                this.e.cancel();
                                mb0Var.tryAddThrowableOrReport(th);
                                mb0Var.tryTerminateConsumer(this.F);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        this.e.cancel();
                        mb0Var.tryAddThrowableOrReport(th2);
                        mb0Var.tryTerminateConsumer(this.F);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            exeVar.clear();
        }

        @Override // defpackage.dp2
        public void d() {
            this.F.onSubscribe(this);
        }

        @Override // defpackage.o84
        public void dispose() {
            e();
        }

        public void f() {
            this.M = false;
            c();
        }

        public void g(Throwable ex) {
            if (this.a.tryAddThrowableOrReport(ex)) {
                if (this.c != yw4.IMMEDIATE) {
                    this.M = false;
                    c();
                    return;
                }
                this.e.cancel();
                this.a.tryTerminateConsumer(this.F);
                if (getAndIncrement() == 0) {
                    this.d.clear();
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m;
        }
    }

    public jy5(vw5<T> source, im6<? super T, ? extends zh2> mapper, yw4 errorMode, int prefetch) {
        this.a = source;
        this.b = mapper;
        this.c = errorMode;
        this.d = prefetch;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe((u76) new a(observer, this.b, this.c, this.d));
    }
}
