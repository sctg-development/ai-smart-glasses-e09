package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class p5b<T> extends he2 {
    public final c4b<T> a;
    public final im6<? super T, ? extends zh2> b;
    public final yw4 c;
    public final int d;

    public static final class a<T> extends cp2<T> {
        private static final long serialVersionUID = 3610901111000061034L;
        public final mh2 C;
        public final im6<? super T, ? extends zh2> F;
        public final C0592a H;
        public volatile boolean L;

        /* JADX INFO: renamed from: p5b$a$a, reason: collision with other inner class name */
        public static final class C0592a extends AtomicReference<o84> implements mh2 {
            private static final long serialVersionUID = 5638352172918776687L;
            public final a<?> a;

            public C0592a(a<?> parent) {
                this.a = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.mh2
            public void onComplete() {
                this.a.e();
            }

            @Override // defpackage.mh2
            public void onError(Throwable e) {
                this.a.f(e);
            }

            @Override // defpackage.mh2
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }
        }

        public a(mh2 downstream, im6<? super T, ? extends zh2> mapper, yw4 errorMode, int prefetch) {
            super(prefetch, errorMode);
            this.C = downstream;
            this.F = mapper;
            this.H = new C0592a(this);
        }

        @Override // defpackage.cp2
        public void b() {
            this.H.a();
        }

        @Override // defpackage.cp2
        public void c() {
            zh2 zh2Var;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            mb0 mb0Var = this.a;
            yw4 yw4Var = this.c;
            exe<T> exeVar = this.d;
            while (!this.m) {
                if (mb0Var.get() != null && (yw4Var == yw4.IMMEDIATE || (yw4Var == yw4.BOUNDARY && !this.L))) {
                    this.m = true;
                    exeVar.clear();
                    mb0Var.tryTerminateConsumer(this.C);
                    return;
                }
                if (!this.L) {
                    boolean z2 = this.f;
                    try {
                        T tPoll = exeVar.poll();
                        if (tPoll != null) {
                            zh2 zh2VarApply = this.F.apply(tPoll);
                            Objects.requireNonNull(zh2VarApply, "The mapper returned a null CompletableSource");
                            zh2Var = zh2VarApply;
                            z = false;
                        } else {
                            zh2Var = null;
                            z = true;
                        }
                        if (z2 && z) {
                            this.m = true;
                            mb0Var.tryTerminateConsumer(this.C);
                            return;
                        } else if (!z) {
                            this.L = true;
                            zh2Var.subscribe(this.H);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.m = true;
                        exeVar.clear();
                        this.e.dispose();
                        mb0Var.tryAddThrowableOrReport(th);
                        mb0Var.tryTerminateConsumer(this.C);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            exeVar.clear();
        }

        @Override // defpackage.cp2
        public void d() {
            this.C.onSubscribe(this);
        }

        public void e() {
            this.L = false;
            c();
        }

        public void f(Throwable ex) {
            if (this.a.tryAddThrowableOrReport(ex)) {
                if (this.c != yw4.END) {
                    this.e.dispose();
                }
                this.L = false;
                c();
            }
        }
    }

    public p5b(c4b<T> source, im6<? super T, ? extends zh2> mapper, yw4 errorMode, int prefetch) {
        this.a = source;
        this.b = mapper;
        this.c = errorMode;
        this.d = prefetch;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        if (x3e.a(this.a, this.b, observer)) {
            return;
        }
        this.a.subscribe(new a(observer, this.b, this.c, this.d));
    }
}
