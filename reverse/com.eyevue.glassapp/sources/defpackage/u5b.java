package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class u5b<T, U> extends w3<T, U> {
    public final im6<? super T, ? extends deb<? extends U>> b;
    public final int c;
    public final yw4 d;
    public final e6e e;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = -6951100001833242599L;
        public exe<T> C;
        public o84 F;
        public volatile boolean H;
        public volatile boolean L;
        public volatile boolean M;
        public int N;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends deb<? extends R>> b;
        public final int c;
        public final mb0 d = new mb0();
        public final C0705a<R> e;
        public final boolean f;
        public final e6e.c m;

        /* JADX INFO: renamed from: u5b$a$a, reason: collision with other inner class name */
        public static final class C0705a<R> extends AtomicReference<o84> implements wgb<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            public final wgb<? super R> a;
            public final a<?, R> b;

            public C0705a(wgb<? super R> actual, a<?, R> parent) {
                this.a = actual;
                this.b = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                a<?, R> aVar = this.b;
                aVar.H = false;
                aVar.a();
            }

            @Override // defpackage.wgb
            public void onError(Throwable e) {
                a<?, R> aVar = this.b;
                if (aVar.d.tryAddThrowableOrReport(e)) {
                    if (!aVar.f) {
                        aVar.F.dispose();
                    }
                    aVar.H = false;
                    aVar.a();
                }
            }

            @Override // defpackage.wgb
            public void onNext(R value) {
                this.a.onNext(value);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }
        }

        public a(wgb<? super R> actual, im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize, boolean tillTheEnd, e6e.c worker) {
            this.a = actual;
            this.b = mapper;
            this.c = bufferSize;
            this.f = tillTheEnd;
            this.e = new C0705a<>(actual, this);
            this.m = worker;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.m.schedule(this);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.M = true;
            this.F.dispose();
            this.e.a();
            this.m.dispose();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.M;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.L = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.d.tryAddThrowableOrReport(e)) {
                this.L = true;
                a();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            if (this.N == 0) {
                this.C.offer(value);
            }
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.F, d)) {
                this.F = d;
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.N = iRequestFusion;
                        this.C = j4dVar;
                        this.L = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.N = iRequestFusion;
                        this.C = j4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.C = new tcf(this.c);
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            wgb<? super R> wgbVar = this.a;
            exe<T> exeVar = this.C;
            mb0 mb0Var = this.d;
            while (true) {
                if (!this.H) {
                    if (this.M) {
                        exeVar.clear();
                        return;
                    }
                    if (!this.f && mb0Var.get() != null) {
                        exeVar.clear();
                        this.M = true;
                        mb0Var.tryTerminateConsumer(wgbVar);
                        this.m.dispose();
                        return;
                    }
                    boolean z = this.L;
                    try {
                        T tPoll = exeVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.M = true;
                            mb0Var.tryTerminateConsumer(wgbVar);
                            this.m.dispose();
                            return;
                        }
                        if (!z2) {
                            try {
                                deb<? extends R> debVarApply = this.b.apply(tPoll);
                                Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                                deb<? extends R> debVar = debVarApply;
                                if (debVar instanceof sqf) {
                                    try {
                                        a05 a05Var = (Object) ((sqf) debVar).get();
                                        if (a05Var != null && !this.M) {
                                            wgbVar.onNext(a05Var);
                                        }
                                    } catch (Throwable th) {
                                        fz4.throwIfFatal(th);
                                        mb0Var.tryAddThrowableOrReport(th);
                                    }
                                } else {
                                    this.H = true;
                                    debVar.subscribe(this.e);
                                }
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                this.M = true;
                                this.F.dispose();
                                exeVar.clear();
                                mb0Var.tryAddThrowableOrReport(th2);
                                mb0Var.tryTerminateConsumer(wgbVar);
                                this.m.dispose();
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        fz4.throwIfFatal(th3);
                        this.M = true;
                        this.F.dispose();
                        mb0Var.tryAddThrowableOrReport(th3);
                        mb0Var.tryTerminateConsumer(wgbVar);
                        this.m.dispose();
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = 8828587559905699186L;
        public volatile boolean C;
        public volatile boolean F;
        public volatile boolean H;
        public int L;
        public final wgb<? super U> a;
        public final im6<? super T, ? extends deb<? extends U>> b;
        public final a<U> c;
        public final int d;
        public final e6e.c e;
        public exe<T> f;
        public o84 m;

        public static final class a<U> extends AtomicReference<o84> implements wgb<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            public final wgb<? super U> a;
            public final b<?, ?> b;

            public a(wgb<? super U> actual, b<?, ?> parent) {
                this.a = actual;
                this.b = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                this.b.b();
            }

            @Override // defpackage.wgb
            public void onError(Throwable t) {
                this.b.dispose();
                this.a.onError(t);
            }

            @Override // defpackage.wgb
            public void onNext(U t) {
                this.a.onNext(t);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.replace(this, d);
            }
        }

        public b(wgb<? super U> actual, im6<? super T, ? extends deb<? extends U>> mapper, int bufferSize, e6e.c worker) {
            this.a = actual;
            this.b = mapper;
            this.d = bufferSize;
            this.c = new a<>(actual, this);
            this.e = worker;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.e.schedule(this);
        }

        public void b() {
            this.C = false;
            a();
        }

        @Override // defpackage.o84
        public void dispose() {
            this.F = true;
            this.c.a();
            this.m.dispose();
            this.e.dispose();
            if (getAndIncrement() == 0) {
                this.f.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.H) {
                return;
            }
            this.H = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.H) {
                dxd.onError(t);
                return;
            }
            this.H = true;
            dispose();
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.H) {
                return;
            }
            if (this.L == 0) {
                this.f.offer(t);
            }
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.m, d)) {
                this.m = d;
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.L = iRequestFusion;
                        this.f = j4dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = iRequestFusion;
                        this.f = j4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.f = new tcf(this.d);
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.F) {
                if (!this.C) {
                    boolean z = this.H;
                    try {
                        T tPoll = this.f.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.F = true;
                            this.a.onComplete();
                            this.e.dispose();
                            return;
                        } else if (!z2) {
                            try {
                                deb<? extends U> debVarApply = this.b.apply(tPoll);
                                Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                                deb<? extends U> debVar = debVarApply;
                                this.C = true;
                                debVar.subscribe(this.c);
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                dispose();
                                this.f.clear();
                                this.a.onError(th);
                                this.e.dispose();
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        dispose();
                        this.f.clear();
                        this.a.onError(th2);
                        this.e.dispose();
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f.clear();
        }
    }

    public u5b(deb<T> source, im6<? super T, ? extends deb<? extends U>> mapper, int bufferSize, yw4 delayErrors, e6e scheduler) {
        super(source);
        this.b = mapper;
        this.d = delayErrors;
        this.c = Math.max(8, bufferSize);
        this.e = scheduler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> observer) {
        if (this.d == yw4.IMMEDIATE) {
            this.a.subscribe(new b(new oie(observer), this.b, this.c, this.e.createWorker()));
        } else {
            this.a.subscribe(new a(observer, this.b, this.c, this.d == yw4.END, this.e.createWorker()));
        }
    }
}
