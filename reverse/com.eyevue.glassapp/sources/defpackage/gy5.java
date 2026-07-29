package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class gy5<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final zw4 e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zw4.values().length];
            a = iArr;
            try {
                iArr[zw4.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[zw4.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b<T, R> extends AtomicInteger implements v76<T>, f<R>, vof {
        private static final long serialVersionUID = -3511336836796789179L;
        public volatile boolean C;
        public volatile boolean F;
        public volatile boolean L;
        public int M;
        public final fm6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final int d;
        public vof e;
        public int f;
        public fxe<T> m;
        public final e<R> a = new e<>(this);
        public final nb0 H = new nb0();

        public b(fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
            this.b = fm6Var;
            this.c = i;
            this.d = i - (i >> 2);
        }

        public abstract void a();

        public abstract void b();

        @Override // gy5.f
        public final void innerComplete() {
            this.L = false;
            a();
        }

        @Override // defpackage.oof
        public final void onComplete() {
            this.C = true;
            a();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (this.M == 2 || this.m.offer(t)) {
                a();
            } else {
                this.e.cancel();
                onError(new IllegalStateException("Queue full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public final void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.M = iRequestFusion;
                        this.m = s5dVar;
                        this.C = true;
                        b();
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.M = iRequestFusion;
                        this.m = s5dVar;
                        b();
                        vofVar.request(this.c);
                        return;
                    }
                }
                this.m = new scf(this.c);
                b();
                vofVar.request(this.c);
            }
        }
    }

    public static final class c<T, R> extends b<T, R> {
        private static final long serialVersionUID = -2945777694260521066L;
        public final oof<? super R> N;
        public final boolean Q;

        public c(oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, boolean z) {
            super(fm6Var, i);
            this.N = oofVar;
            this.Q = z;
        }

        @Override // gy5.b
        public void a() {
            Object objCall;
            if (getAndIncrement() == 0) {
                while (!this.F) {
                    if (!this.L) {
                        boolean z = this.C;
                        if (z && !this.Q && this.H.get() != null) {
                            this.N.onError(this.H.terminate());
                            return;
                        }
                        try {
                            T tPoll = this.m.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                Throwable thTerminate = this.H.terminate();
                                if (thTerminate != null) {
                                    this.N.onError(thTerminate);
                                    return;
                                } else {
                                    this.N.onComplete();
                                    return;
                                }
                            }
                            if (!z2) {
                                try {
                                    p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null Publisher");
                                    if (this.M != 1) {
                                        int i = this.f + 1;
                                        if (i == this.d) {
                                            this.f = 0;
                                            this.e.request(i);
                                        } else {
                                            this.f = i;
                                        }
                                    }
                                    if (p1dVar instanceof Callable) {
                                        try {
                                            objCall = ((Callable) p1dVar).call();
                                        } catch (Throwable th) {
                                            ez4.throwIfFatal(th);
                                            this.H.addThrowable(th);
                                            if (!this.Q) {
                                                this.e.cancel();
                                                this.N.onError(this.H.terminate());
                                                return;
                                            }
                                            objCall = null;
                                        }
                                        if (objCall == null) {
                                            continue;
                                        } else if (this.a.isUnbounded()) {
                                            this.N.onNext(objCall);
                                        } else {
                                            this.L = true;
                                            this.a.setSubscription(new g(objCall, this.a));
                                        }
                                    } else {
                                        this.L = true;
                                        p1dVar.subscribe(this.a);
                                    }
                                } catch (Throwable th2) {
                                    ez4.throwIfFatal(th2);
                                    this.e.cancel();
                                    this.H.addThrowable(th2);
                                    this.N.onError(this.H.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            ez4.throwIfFatal(th3);
                            this.e.cancel();
                            this.H.addThrowable(th3);
                            this.N.onError(this.H.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // gy5.b
        public void b() {
            this.N.onSubscribe(this);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.a.cancel();
            this.e.cancel();
        }

        @Override // gy5.f
        public void innerError(Throwable th) {
            if (!this.H.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.Q) {
                this.e.cancel();
                this.C = true;
            }
            this.L = false;
            a();
        }

        @Override // gy5.f
        public void innerNext(R r) {
            this.N.onNext(r);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.H.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.C = true;
                a();
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.a.request(j);
        }
    }

    public static final class d<T, R> extends b<T, R> {
        private static final long serialVersionUID = 7898995095634264146L;
        public final oof<? super R> N;
        public final AtomicInteger Q;

        public d(oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i) {
            super(fm6Var, i);
            this.N = oofVar;
            this.Q = new AtomicInteger();
        }

        @Override // gy5.b
        public void a() {
            if (this.Q.getAndIncrement() == 0) {
                while (!this.F) {
                    if (!this.L) {
                        boolean z = this.C;
                        try {
                            T tPoll = this.m.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                this.N.onComplete();
                                return;
                            }
                            if (!z2) {
                                try {
                                    p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null Publisher");
                                    if (this.M != 1) {
                                        int i = this.f + 1;
                                        if (i == this.d) {
                                            this.f = 0;
                                            this.e.request(i);
                                        } else {
                                            this.f = i;
                                        }
                                    }
                                    if (p1dVar instanceof Callable) {
                                        try {
                                            Object objCall = ((Callable) p1dVar).call();
                                            if (objCall == null) {
                                                continue;
                                            } else if (!this.a.isUnbounded()) {
                                                this.L = true;
                                                this.a.setSubscription(new g(objCall, this.a));
                                            } else if (get() == 0 && compareAndSet(0, 1)) {
                                                this.N.onNext(objCall);
                                                if (!compareAndSet(1, 0)) {
                                                    this.N.onError(this.H.terminate());
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            ez4.throwIfFatal(th);
                                            this.e.cancel();
                                            this.H.addThrowable(th);
                                            this.N.onError(this.H.terminate());
                                            return;
                                        }
                                    } else {
                                        this.L = true;
                                        p1dVar.subscribe(this.a);
                                    }
                                } catch (Throwable th2) {
                                    ez4.throwIfFatal(th2);
                                    this.e.cancel();
                                    this.H.addThrowable(th2);
                                    this.N.onError(this.H.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            ez4.throwIfFatal(th3);
                            this.e.cancel();
                            this.H.addThrowable(th3);
                            this.N.onError(this.H.terminate());
                            return;
                        }
                    }
                    if (this.Q.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // gy5.b
        public void b() {
            this.N.onSubscribe(this);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.a.cancel();
            this.e.cancel();
        }

        @Override // gy5.f
        public void innerError(Throwable th) {
            if (!this.H.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            this.e.cancel();
            if (getAndIncrement() == 0) {
                this.N.onError(this.H.terminate());
            }
        }

        @Override // gy5.f
        public void innerNext(R r) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.N.onNext(r);
                if (compareAndSet(1, 0)) {
                    return;
                }
                this.N.onError(this.H.terminate());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.H.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            this.a.cancel();
            if (getAndIncrement() == 0) {
                this.N.onError(this.H.terminate());
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.a.request(j);
        }
    }

    public static final class e<R> extends xof implements v76<R> {
        private static final long serialVersionUID = 897683679971470653L;
        public final f<R> F;
        public long H;

        public e(f<R> fVar) {
            super(false);
            this.F = fVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            long j = this.H;
            if (j != 0) {
                this.H = 0L;
                produced(j);
            }
            this.F.innerComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            long j = this.H;
            if (j != 0) {
                this.H = 0L;
                produced(j);
            }
            this.F.innerError(th);
        }

        @Override // defpackage.oof
        public void onNext(R r) {
            this.H++;
            this.F.innerNext(r);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            setSubscription(vofVar);
        }
    }

    public interface f<T> {
        void innerComplete();

        void innerError(Throwable th);

        void innerNext(T t);
    }

    public static final class g<T> extends AtomicBoolean implements vof {
        public final oof<? super T> a;
        public final T b;

        public g(T t, oof<? super T> oofVar) {
            this.b = t;
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (j <= 0 || !compareAndSet(false, true)) {
                return;
            }
            oof<? super T> oofVar = this.a;
            oofVar.onNext(this.b);
            oofVar.onComplete();
        }
    }

    public gy5(ww5<T> ww5Var, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, zw4 zw4Var) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = i;
        this.e = zw4Var;
    }

    public static <T, R> oof<T> subscribe(oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, zw4 zw4Var) {
        int i2 = a.a[zw4Var.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? new d(oofVar, fm6Var, i) : new c(oofVar, fm6Var, i, true);
        }
        return new c(oofVar, fm6Var, i, false);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        if (o66.tryScalarXMapSubscribe(this.b, oofVar, this.c)) {
            return;
        }
        this.b.subscribe(subscribe(oofVar, this.c, this.d, this.e));
    }
}
