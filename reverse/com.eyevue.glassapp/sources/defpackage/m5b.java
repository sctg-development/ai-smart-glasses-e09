package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class m5b<T, U> extends x3<T, U> {
    public final fm6<? super T, ? extends eeb<? extends U>> b;
    public final int c;
    public final zw4 d;

    public static final class a<T, R> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = -6951100001833242599L;
        public p84 C;
        public volatile boolean F;
        public volatile boolean H;
        public volatile boolean L;
        public int M;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends eeb<? extends R>> b;
        public final int c;
        public final nb0 d = new nb0();
        public final C0531a<R> e;
        public final boolean f;
        public fxe<T> m;

        /* JADX INFO: renamed from: m5b$a$a, reason: collision with other inner class name */
        public static final class C0531a<R> extends AtomicReference<p84> implements vgb<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            public final vgb<? super R> a;
            public final a<?, R> b;

            public C0531a(vgb<? super R> vgbVar, a<?, R> aVar) {
                this.a = vgbVar;
                this.b = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a<?, R> aVar = this.b;
                aVar.F = false;
                aVar.a();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a<?, R> aVar = this.b;
                if (!aVar.d.addThrowable(th)) {
                    exd.onError(th);
                    return;
                }
                if (!aVar.f) {
                    aVar.C.dispose();
                }
                aVar.F = false;
                aVar.a();
            }

            @Override // defpackage.vgb
            public void onNext(R r) {
                this.a.onNext(r);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.replace(this, p84Var);
            }
        }

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, int i, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = i;
            this.f = z;
            this.e = new C0531a<>(vgbVar, this);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super R> vgbVar = this.a;
            fxe<T> fxeVar = this.m;
            nb0 nb0Var = this.d;
            while (true) {
                if (!this.F) {
                    if (this.L) {
                        fxeVar.clear();
                        return;
                    }
                    if (!this.f && nb0Var.get() != null) {
                        fxeVar.clear();
                        this.L = true;
                        vgbVar.onError(nb0Var.terminate());
                        return;
                    }
                    boolean z = this.H;
                    try {
                        T tPoll = fxeVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.L = true;
                            Throwable thTerminate = nb0Var.terminate();
                            if (thTerminate != null) {
                                vgbVar.onError(thTerminate);
                                return;
                            } else {
                                vgbVar.onComplete();
                                return;
                            }
                        }
                        if (!z2) {
                            try {
                                eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null ObservableSource");
                                if (eebVar instanceof Callable) {
                                    try {
                                        a05 a05Var = (Object) ((Callable) eebVar).call();
                                        if (a05Var != null && !this.L) {
                                            vgbVar.onNext(a05Var);
                                        }
                                    } catch (Throwable th) {
                                        ez4.throwIfFatal(th);
                                        nb0Var.addThrowable(th);
                                    }
                                } else {
                                    this.F = true;
                                    eebVar.subscribe(this.e);
                                }
                            } catch (Throwable th2) {
                                ez4.throwIfFatal(th2);
                                this.L = true;
                                this.C.dispose();
                                fxeVar.clear();
                                nb0Var.addThrowable(th2);
                                vgbVar.onError(nb0Var.terminate());
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        ez4.throwIfFatal(th3);
                        this.L = true;
                        this.C.dispose();
                        nb0Var.addThrowable(th3);
                        vgbVar.onError(nb0Var.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.L = true;
            this.C.dispose();
            this.e.a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.L;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.H = true;
                a();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.M == 0) {
                this.m.offer(t);
            }
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                if (p84Var instanceof k4d) {
                    k4d k4dVar = (k4d) p84Var;
                    int iRequestFusion = k4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.M = iRequestFusion;
                        this.m = k4dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.M = iRequestFusion;
                        this.m = k4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.m = new ucf(this.c);
                this.a.onSubscribe(this);
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = 8828587559905699186L;
        public volatile boolean C;
        public volatile boolean F;
        public int H;
        public final vgb<? super U> a;
        public final fm6<? super T, ? extends eeb<? extends U>> b;
        public final a<U> c;
        public final int d;
        public fxe<T> e;
        public p84 f;
        public volatile boolean m;

        public static final class a<U> extends AtomicReference<p84> implements vgb<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            public final vgb<? super U> a;
            public final b<?, ?> b;

            public a(vgb<? super U> vgbVar, b<?, ?> bVar) {
                this.a = vgbVar;
                this.b = bVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
            public void onComplete() {
                this.b.b();
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.b.dispose();
                this.a.onError(th);
            }

            @Override // defpackage.vgb
            public void onNext(U u) {
                this.a.onNext(u);
            }

            @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.replace(this, p84Var);
            }
        }

        public b(vgb<? super U> vgbVar, fm6<? super T, ? extends eeb<? extends U>> fm6Var, int i) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.d = i;
            this.c = new a<>(vgbVar, this);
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
                        } else if (!z2) {
                            try {
                                eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null ObservableSource");
                                this.m = true;
                                eebVar.subscribe(this.c);
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                dispose();
                                this.e.clear();
                                this.a.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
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

        @Override // defpackage.p84
        public void dispose() {
            this.C = true;
            this.c.a();
            this.f.dispose();
            if (getAndIncrement() == 0) {
                this.e.clear();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.C;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.F) {
                return;
            }
            this.F = true;
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.F) {
                exd.onError(th);
                return;
            }
            this.F = true;
            dispose();
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.F) {
                return;
            }
            if (this.H == 0) {
                this.e.offer(t);
            }
            a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                if (p84Var instanceof k4d) {
                    k4d k4dVar = (k4d) p84Var;
                    int iRequestFusion = k4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.H = iRequestFusion;
                        this.e = k4dVar;
                        this.F = true;
                        this.a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.H = iRequestFusion;
                        this.e = k4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.e = new ucf(this.d);
                this.a.onSubscribe(this);
            }
        }
    }

    public m5b(eeb<T> eebVar, fm6<? super T, ? extends eeb<? extends U>> fm6Var, int i, zw4 zw4Var) {
        super(eebVar);
        this.b = fm6Var;
        this.d = zw4Var;
        this.c = Math.max(8, i);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        if (bdb.tryScalarXMapSubscribe(this.a, vgbVar, this.b)) {
            return;
        }
        if (this.d == zw4.IMMEDIATE) {
            this.a.subscribe(new b(new pie(vgbVar), this.b, this.c));
        } else {
            this.a.subscribe(new a(vgbVar, this.b, this.c, this.d == zw4.END));
        }
    }
}
