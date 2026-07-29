package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class n5b<T, U> extends w3<T, U> {
    public final im6<? super T, ? extends deb<? extends U>> b;
    public final int c;
    public final yw4 d;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = -6951100001833242599L;
        public o84 C;
        public volatile boolean F;
        public volatile boolean H;
        public volatile boolean L;
        public int M;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends deb<? extends R>> b;
        public final int c;
        public final mb0 d = new mb0();
        public final C0554a<R> e;
        public final boolean f;
        public exe<T> m;

        /* JADX INFO: renamed from: n5b$a$a, reason: collision with other inner class name */
        public static final class C0554a<R> extends AtomicReference<o84> implements wgb<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            public final wgb<? super R> a;
            public final a<?, R> b;

            public C0554a(wgb<? super R> actual, a<?, R> parent) {
                this.a = actual;
                this.b = parent;
            }

            public void a() {
                c94.dispose(this);
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                a<?, R> aVar = this.b;
                aVar.F = false;
                aVar.a();
            }

            @Override // defpackage.wgb
            public void onError(Throwable e) {
                a<?, R> aVar = this.b;
                if (aVar.d.tryAddThrowableOrReport(e)) {
                    if (!aVar.f) {
                        aVar.C.dispose();
                    }
                    aVar.F = false;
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

        public a(wgb<? super R> actual, im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize, boolean tillTheEnd) {
            this.a = actual;
            this.b = mapper;
            this.c = bufferSize;
            this.f = tillTheEnd;
            this.e = new C0554a<>(actual, this);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super R> wgbVar = this.a;
            exe<T> exeVar = this.m;
            mb0 mb0Var = this.d;
            while (true) {
                if (!this.F) {
                    if (this.L) {
                        exeVar.clear();
                        return;
                    }
                    if (!this.f && mb0Var.get() != null) {
                        exeVar.clear();
                        this.L = true;
                        mb0Var.tryTerminateConsumer(wgbVar);
                        return;
                    }
                    boolean z = this.H;
                    try {
                        T tPoll = exeVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.L = true;
                            mb0Var.tryTerminateConsumer(wgbVar);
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
                                        if (a05Var != null && !this.L) {
                                            wgbVar.onNext(a05Var);
                                        }
                                    } catch (Throwable th) {
                                        fz4.throwIfFatal(th);
                                        mb0Var.tryAddThrowableOrReport(th);
                                    }
                                } else {
                                    this.F = true;
                                    debVar.subscribe(this.e);
                                }
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                this.L = true;
                                this.C.dispose();
                                exeVar.clear();
                                mb0Var.tryAddThrowableOrReport(th2);
                                mb0Var.tryTerminateConsumer(wgbVar);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        fz4.throwIfFatal(th3);
                        this.L = true;
                        this.C.dispose();
                        mb0Var.tryAddThrowableOrReport(th3);
                        mb0Var.tryTerminateConsumer(wgbVar);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.L = true;
            this.C.dispose();
            this.e.a();
            this.d.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.L;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.d.tryAddThrowableOrReport(e)) {
                this.H = true;
                a();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            if (this.M == 0) {
                this.m.offer(value);
            }
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.C, d)) {
                this.C = d;
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.M = iRequestFusion;
                        this.m = j4dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.M = iRequestFusion;
                        this.m = j4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.m = new tcf(this.c);
                this.a.onSubscribe(this);
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = 8828587559905699186L;
        public volatile boolean C;
        public volatile boolean F;
        public int H;
        public final wgb<? super U> a;
        public final im6<? super T, ? extends deb<? extends U>> b;
        public final a<U> c;
        public final int d;
        public exe<T> e;
        public o84 f;
        public volatile boolean m;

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

        public b(wgb<? super U> actual, im6<? super T, ? extends deb<? extends U>> mapper, int bufferSize) {
            this.a = actual;
            this.b = mapper;
            this.d = bufferSize;
            this.c = new a<>(actual, this);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.C) {
                if (!this.m) {
                    boolean z = this.F;
                    try {
                        T tPoll = this.e.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.C = true;
                            this.a.onComplete();
                            return;
                        }
                        if (!z2) {
                            try {
                                deb<? extends U> debVarApply = this.b.apply(tPoll);
                                Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                                deb<? extends U> debVar = debVarApply;
                                this.m = true;
                                debVar.subscribe(this.c);
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                dispose();
                                this.e.clear();
                                this.a.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        dispose();
                        this.e.clear();
                        this.a.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.e.clear();
        }

        public void b() {
            this.m = false;
            a();
        }

        @Override // defpackage.o84
        public void dispose() {
            this.C = true;
            this.c.a();
            this.f.dispose();
            if (getAndIncrement() == 0) {
                this.e.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.C;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.F) {
                return;
            }
            this.F = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.F) {
                dxd.onError(t);
                return;
            }
            this.F = true;
            dispose();
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.F) {
                return;
            }
            if (this.H == 0) {
                this.e.offer(t);
            }
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.H = iRequestFusion;
                        this.e = j4dVar;
                        this.F = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.H = iRequestFusion;
                        this.e = j4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.e = new tcf(this.d);
                this.a.onSubscribe(this);
            }
        }
    }

    public n5b(deb<T> source, im6<? super T, ? extends deb<? extends U>> mapper, int bufferSize, yw4 delayErrors) {
        super(source);
        this.b = mapper;
        this.d = delayErrors;
        this.c = Math.max(8, bufferSize);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> observer) {
        if (cdb.tryScalarXMapSubscribe(this.a, observer, this.b)) {
            return;
        }
        if (this.d == yw4.IMMEDIATE) {
            this.a.subscribe(new b(new oie(observer), this.b, this.c));
        } else {
            this.a.subscribe(new a(observer, this.b, this.c, this.d == yw4.END));
        }
    }
}
