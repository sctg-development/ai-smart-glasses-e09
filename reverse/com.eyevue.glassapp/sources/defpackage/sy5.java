package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class sy5<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final yw4 e;
    public final e6e f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yw4.values().length];
            a = iArr;
            try {
                iArr[yw4.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yw4.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b<T, R> extends AtomicInteger implements u76<T>, hy5.f<R>, vof, Runnable {
        private static final long serialVersionUID = -3511336836796789179L;
        public exe<T> C;
        public volatile boolean F;
        public volatile boolean H;
        public volatile boolean M;
        public int N;
        public final im6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final int d;
        public final e6e.c e;
        public vof f;
        public int m;
        public final hy5.e<R> a = new hy5.e<>(this);
        public final mb0 L = new mb0();

        public b(im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, e6e.c worker) {
            this.b = mapper;
            this.c = prefetch;
            this.d = prefetch - (prefetch >> 2);
            this.e = worker;
        }

        public abstract void a();

        public abstract void b();

        @Override // hy5.f
        public final void innerComplete() {
            this.M = false;
            a();
        }

        @Override // defpackage.oof
        public final void onComplete() {
            this.F = true;
            a();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (this.N == 2 || this.C.offer(t)) {
                a();
            } else {
                this.f.cancel();
                onError(new IllegalStateException("Queue full?!"));
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public final void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.N = iRequestFusion;
                        this.C = r5dVar;
                        this.F = true;
                        b();
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.N = iRequestFusion;
                        this.C = r5dVar;
                        b();
                        s.request(this.c);
                        return;
                    }
                }
                this.C = new rcf(this.c);
                b();
                s.request(this.c);
            }
        }
    }

    public static final class c<T, R> extends b<T, R> {
        private static final long serialVersionUID = -2945777694260521066L;
        public final oof<? super R> Q;
        public final boolean X;

        public c(oof<? super R> actual, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, boolean veryEnd, e6e.c worker) {
            super(mapper, prefetch, worker);
            this.Q = actual;
            this.X = veryEnd;
        }

        @Override // sy5.b
        public void a() {
            if (getAndIncrement() == 0) {
                this.e.schedule(this);
            }
        }

        @Override // sy5.b
        public void b() {
            this.Q.onSubscribe(this);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.a.cancel();
            this.f.cancel();
            this.e.dispose();
            this.L.tryTerminateAndReport();
        }

        @Override // hy5.f
        public void innerError(Throwable e) {
            if (this.L.tryAddThrowableOrReport(e)) {
                if (!this.X) {
                    this.f.cancel();
                    this.F = true;
                }
                this.M = false;
                a();
            }
        }

        @Override // hy5.f
        public void innerNext(R value) {
            this.Q.onNext(value);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.L.tryAddThrowableOrReport(t)) {
                this.F = true;
                a();
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.a.request(n);
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            while (!this.H) {
                if (!this.M) {
                    boolean z = this.F;
                    if (z && !this.X && this.L.get() != null) {
                        this.L.tryTerminateConsumer(this.Q);
                        this.e.dispose();
                        return;
                    }
                    try {
                        T tPoll = this.C.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.L.tryTerminateConsumer(this.Q);
                            this.e.dispose();
                            return;
                        }
                        if (!z2) {
                            try {
                                p1d<? extends R> p1dVarApply = this.b.apply(tPoll);
                                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                                p1d<? extends R> p1dVar = p1dVarApply;
                                if (this.N != 1) {
                                    int i = this.m + 1;
                                    if (i == this.d) {
                                        this.m = 0;
                                        this.f.request(i);
                                    } else {
                                        this.m = i;
                                    }
                                }
                                if (p1dVar instanceof sqf) {
                                    try {
                                        obj = ((sqf) p1dVar).get();
                                    } catch (Throwable th) {
                                        fz4.throwIfFatal(th);
                                        this.L.tryAddThrowableOrReport(th);
                                        if (!this.X) {
                                            this.f.cancel();
                                            this.L.tryTerminateConsumer(this.Q);
                                            this.e.dispose();
                                            return;
                                        }
                                        obj = null;
                                    }
                                    if (obj != null && !this.H) {
                                        if (this.a.isUnbounded()) {
                                            this.Q.onNext(obj);
                                        } else {
                                            this.M = true;
                                            this.a.setSubscription(new hy5.g(obj, this.a));
                                        }
                                    }
                                } else {
                                    this.M = true;
                                    p1dVar.subscribe(this.a);
                                }
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                this.f.cancel();
                                this.L.tryAddThrowableOrReport(th2);
                                this.L.tryTerminateConsumer(this.Q);
                                this.e.dispose();
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        fz4.throwIfFatal(th3);
                        this.f.cancel();
                        this.L.tryAddThrowableOrReport(th3);
                        this.L.tryTerminateConsumer(this.Q);
                        this.e.dispose();
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public static final class d<T, R> extends b<T, R> {
        private static final long serialVersionUID = 7898995095634264146L;
        public final oof<? super R> Q;
        public final AtomicInteger X;

        public d(oof<? super R> actual, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, e6e.c worker) {
            super(mapper, prefetch, worker);
            this.Q = actual;
            this.X = new AtomicInteger();
        }

        @Override // sy5.b
        public void a() {
            if (this.X.getAndIncrement() == 0) {
                this.e.schedule(this);
            }
        }

        @Override // sy5.b
        public void b() {
            this.Q.onSubscribe(this);
        }

        public boolean c() {
            return get() == 0 && compareAndSet(0, 1);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.a.cancel();
            this.f.cancel();
            this.e.dispose();
            this.L.tryTerminateAndReport();
        }

        @Override // hy5.f
        public void innerError(Throwable e) {
            if (this.L.tryAddThrowableOrReport(e)) {
                this.f.cancel();
                if (getAndIncrement() == 0) {
                    this.L.tryTerminateConsumer(this.Q);
                    this.e.dispose();
                }
            }
        }

        @Override // hy5.f
        public void innerNext(R value) {
            if (c()) {
                this.Q.onNext(value);
                if (compareAndSet(1, 0)) {
                    return;
                }
                this.L.tryTerminateConsumer(this.Q);
                this.e.dispose();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.L.tryAddThrowableOrReport(t)) {
                this.a.cancel();
                if (getAndIncrement() == 0) {
                    this.L.tryTerminateConsumer(this.Q);
                    this.e.dispose();
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.a.request(n);
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.H) {
                if (!this.M) {
                    boolean z = this.F;
                    try {
                        T tPoll = this.C.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.Q.onComplete();
                            this.e.dispose();
                            return;
                        }
                        if (!z2) {
                            try {
                                p1d<? extends R> p1dVarApply = this.b.apply(tPoll);
                                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                                p1d<? extends R> p1dVar = p1dVarApply;
                                if (this.N != 1) {
                                    int i = this.m + 1;
                                    if (i == this.d) {
                                        this.m = 0;
                                        this.f.request(i);
                                    } else {
                                        this.m = i;
                                    }
                                }
                                if (p1dVar instanceof sqf) {
                                    try {
                                        Object obj = ((sqf) p1dVar).get();
                                        if (obj != null && !this.H) {
                                            if (!this.a.isUnbounded()) {
                                                this.M = true;
                                                this.a.setSubscription(new hy5.g(obj, this.a));
                                            } else if (c()) {
                                                this.Q.onNext(obj);
                                                if (!compareAndSet(1, 0)) {
                                                    this.L.tryTerminateConsumer(this.Q);
                                                    this.e.dispose();
                                                    return;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        fz4.throwIfFatal(th);
                                        this.f.cancel();
                                        this.L.tryAddThrowableOrReport(th);
                                        this.L.tryTerminateConsumer(this.Q);
                                        this.e.dispose();
                                        return;
                                    }
                                } else {
                                    this.M = true;
                                    p1dVar.subscribe(this.a);
                                }
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                this.f.cancel();
                                this.L.tryAddThrowableOrReport(th2);
                                this.L.tryTerminateConsumer(this.Q);
                                this.e.dispose();
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        fz4.throwIfFatal(th3);
                        this.f.cancel();
                        this.L.tryAddThrowableOrReport(th3);
                        this.L.tryTerminateConsumer(this.Q);
                        this.e.dispose();
                        return;
                    }
                }
                if (this.X.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public sy5(vw5<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, yw4 errorMode, e6e scheduler) {
        super(source);
        this.c = mapper;
        this.d = prefetch;
        this.e = errorMode;
        this.f = scheduler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        int i = a.a[this.e.ordinal()];
        if (i == 1) {
            this.b.subscribe((u76) new c(s, this.c, this.d, false, this.f.createWorker()));
        } else if (i != 2) {
            this.b.subscribe((u76) new d(s, this.c, this.d, this.f.createWorker()));
        } else {
            this.b.subscribe((u76) new c(s, this.c, this.d, true, this.f.createWorker()));
        }
    }
}
