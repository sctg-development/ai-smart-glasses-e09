package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class t5b<T, R> extends c4b<R> {
    public final c4b<T> a;
    public final im6<? super T, ? extends nw9<? extends R>> b;
    public final yw4 c;
    public final int d;

    public static final class a<T, R> extends cp2<T> {
        public static final int N = 0;
        public static final int Q = 1;
        public static final int X = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        public final wgb<? super R> C;
        public final im6<? super T, ? extends nw9<? extends R>> F;
        public final C0684a<R> H;
        public R L;
        public volatile int M;

        /* JADX INFO: renamed from: t5b$a$a, reason: collision with other inner class name */
        public static final class C0684a<R> extends AtomicReference<o84> implements yv9<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            public final a<?, R> a;

            public C0684a(a<?, R> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.e();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.f(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(R t) {
                this.a.g(t);
            }
        }

        public a(wgb<? super R> downstream, im6<? super T, ? extends nw9<? extends R>> mapper, int prefetch, yw4 errorMode) {
            super(prefetch, errorMode);
            this.C = downstream;
            this.F = mapper;
            this.H = new C0684a<>(this);
        }

        @Override // defpackage.cp2
        public void a() {
            this.L = null;
        }

        @Override // defpackage.cp2
        public void b() {
            this.H.a();
        }

        @Override // defpackage.cp2
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super R> wgbVar = this.C;
            yw4 yw4Var = this.c;
            exe<T> exeVar = this.d;
            mb0 mb0Var = this.a;
            int iAddAndGet = 1;
            while (true) {
                if (!this.m) {
                    int i = this.M;
                    if (mb0Var.get() != null && (yw4Var == yw4.IMMEDIATE || (yw4Var == yw4.BOUNDARY && i == 0))) {
                        break;
                    }
                    if (i == 0) {
                        boolean z = this.f;
                        try {
                            T tPoll = exeVar.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                mb0Var.tryTerminateConsumer(wgbVar);
                                return;
                            }
                            if (!z2) {
                                try {
                                    nw9<? extends R> nw9VarApply = this.F.apply(tPoll);
                                    Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                                    nw9<? extends R> nw9Var = nw9VarApply;
                                    this.M = 1;
                                    nw9Var.subscribe(this.H);
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    this.e.dispose();
                                    exeVar.clear();
                                    mb0Var.tryAddThrowableOrReport(th);
                                    mb0Var.tryTerminateConsumer(wgbVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            this.m = true;
                            this.e.dispose();
                            mb0Var.tryAddThrowableOrReport(th2);
                            mb0Var.tryTerminateConsumer(wgbVar);
                            return;
                        }
                    } else if (i == 2) {
                        R r = this.L;
                        this.L = null;
                        wgbVar.onNext(r);
                        this.M = 0;
                    }
                } else {
                    exeVar.clear();
                    this.L = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            exeVar.clear();
            this.L = null;
            mb0Var.tryTerminateConsumer(wgbVar);
        }

        @Override // defpackage.cp2
        public void d() {
            this.C.onSubscribe(this);
        }

        public void e() {
            this.M = 0;
            c();
        }

        public void f(Throwable ex) {
            if (this.a.tryAddThrowableOrReport(ex)) {
                if (this.c != yw4.END) {
                    this.e.dispose();
                }
                this.M = 0;
                c();
            }
        }

        public void g(R item) {
            this.L = item;
            this.M = 2;
            c();
        }
    }

    public t5b(c4b<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, yw4 errorMode, int prefetch) {
        this.a = source;
        this.b = mapper;
        this.c = errorMode;
        this.d = prefetch;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        if (x3e.b(this.a, this.b, observer)) {
            return;
        }
        this.a.subscribe(new a(observer, this.b, this.d, this.c));
    }
}
