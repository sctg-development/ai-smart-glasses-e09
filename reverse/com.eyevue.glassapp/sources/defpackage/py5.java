package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class py5<T, R> extends vw5<R> {
    public final vw5<T> b;
    public final im6<? super T, ? extends nw9<? extends R>> c;
    public final yw4 d;
    public final int e;

    public static final class a<T, R> extends dp2<T> implements vof {
        public static final int Z = 0;
        public static final int g1 = 1;
        public static final int h1 = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        public final oof<? super R> F;
        public final im6<? super T, ? extends nw9<? extends R>> H;
        public final AtomicLong L;
        public final C0608a<R> M;
        public long N;
        public int Q;
        public R X;
        public volatile int Y;

        /* JADX INFO: renamed from: py5$a$a, reason: collision with other inner class name */
        public static final class C0608a<R> extends AtomicReference<o84> implements yv9<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            public final a<?, R> a;

            public C0608a(a<?, R> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.f();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.g(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(R t) {
                this.a.h(t);
            }
        }

        public a(oof<? super R> downstream, im6<? super T, ? extends nw9<? extends R>> mapper, int prefetch, yw4 errorMode) {
            super(prefetch, errorMode);
            this.F = downstream;
            this.H = mapper;
            this.L = new AtomicLong();
            this.M = new C0608a<>(this);
        }

        @Override // defpackage.dp2
        public void a() {
            this.X = null;
        }

        @Override // defpackage.dp2
        public void b() {
            this.M.a();
        }

        @Override // defpackage.dp2
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.F;
            yw4 yw4Var = this.c;
            exe<T> exeVar = this.d;
            mb0 mb0Var = this.a;
            AtomicLong atomicLong = this.L;
            int i = this.b;
            int i2 = i - (i >> 1);
            boolean z = this.C;
            int iAddAndGet = 1;
            while (true) {
                if (!this.m) {
                    int i3 = this.Y;
                    if (mb0Var.get() != null && (yw4Var == yw4.IMMEDIATE || (yw4Var == yw4.BOUNDARY && i3 == 0))) {
                        break;
                    }
                    if (i3 == 0) {
                        boolean z2 = this.f;
                        try {
                            T tPoll = exeVar.poll();
                            boolean z3 = tPoll == null;
                            if (z2 && z3) {
                                mb0Var.tryTerminateConsumer(oofVar);
                                return;
                            }
                            if (!z3) {
                                if (!z) {
                                    int i4 = this.Q + 1;
                                    if (i4 == i2) {
                                        this.Q = 0;
                                        this.e.request(i2);
                                    } else {
                                        this.Q = i4;
                                    }
                                }
                                try {
                                    nw9<? extends R> nw9VarApply = this.H.apply(tPoll);
                                    Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                                    nw9<? extends R> nw9Var = nw9VarApply;
                                    this.Y = 1;
                                    nw9Var.subscribe(this.M);
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    this.e.cancel();
                                    exeVar.clear();
                                    mb0Var.tryAddThrowableOrReport(th);
                                    mb0Var.tryTerminateConsumer(oofVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            this.e.cancel();
                            mb0Var.tryAddThrowableOrReport(th2);
                            mb0Var.tryTerminateConsumer(oofVar);
                            return;
                        }
                    } else if (i3 == 2) {
                        long j = this.N;
                        if (j != atomicLong.get()) {
                            R r = this.X;
                            this.X = null;
                            oofVar.onNext(r);
                            this.N = j + 1;
                            this.Y = 0;
                        }
                    }
                } else {
                    exeVar.clear();
                    this.X = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            exeVar.clear();
            this.X = null;
            mb0Var.tryTerminateConsumer(oofVar);
        }

        @Override // defpackage.vof
        public void cancel() {
            e();
        }

        @Override // defpackage.dp2
        public void d() {
            this.F.onSubscribe(this);
        }

        public void f() {
            this.Y = 0;
            c();
        }

        public void g(Throwable ex) {
            if (this.a.tryAddThrowableOrReport(ex)) {
                if (this.c != yw4.END) {
                    this.e.cancel();
                }
                this.Y = 0;
                c();
            }
        }

        public void h(R item) {
            this.X = item;
            this.Y = 2;
            c();
        }

        @Override // defpackage.vof
        public void request(long n) {
            wm0.add(this.L, n);
            c();
        }
    }

    public py5(vw5<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, yw4 errorMode, int prefetch) {
        this.b = source;
        this.c = mapper;
        this.d = errorMode;
        this.e = prefetch;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.c, this.e, this.d));
    }
}
