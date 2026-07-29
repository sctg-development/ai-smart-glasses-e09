package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class hy5<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final yw4 e;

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

    public static abstract class b<T, R> extends AtomicInteger implements u76<T>, f<R>, vof {
        private static final long serialVersionUID = -3511336836796789179L;
        public volatile boolean C;
        public volatile boolean F;
        public volatile boolean L;
        public int M;
        public final im6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final int d;
        public vof e;
        public int f;
        public exe<T> m;
        public final e<R> a = new e<>(this);
        public final mb0 H = new mb0();

        public b(im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch) {
            this.b = mapper;
            this.c = prefetch;
            this.d = prefetch - (prefetch >> 2);
        }

        public abstract void a();

        public abstract void b();

        @Override // hy5.f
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

        @Override // defpackage.u76, defpackage.oof
        public final void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.M = iRequestFusion;
                        this.m = r5dVar;
                        this.C = true;
                        b();
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.M = iRequestFusion;
                        this.m = r5dVar;
                        b();
                        s.request(this.c);
                        return;
                    }
                }
                this.m = new rcf(this.c);
                b();
                s.request(this.c);
            }
        }
    }

    public static final class c<T, R> extends b<T, R> {
        private static final long serialVersionUID = -2945777694260521066L;
        public final oof<? super R> N;
        public final boolean Q;

        public c(oof<? super R> actual, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, boolean veryEnd) {
            super(mapper, prefetch);
            this.N = actual;
            this.Q = veryEnd;
        }

        @Override // hy5.b
        public void a() {
            Object obj;
            if (getAndIncrement() == 0) {
                while (!this.F) {
                    if (!this.L) {
                        boolean z = this.C;
                        if (z && !this.Q && this.H.get() != null) {
                            this.H.tryTerminateConsumer(this.N);
                            return;
                        }
                        try {
                            T tPoll = this.m.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                this.H.tryTerminateConsumer(this.N);
                                return;
                            }
                            if (!z2) {
                                try {
                                    p1d<? extends R> p1dVarApply = this.b.apply(tPoll);
                                    Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                                    p1d<? extends R> p1dVar = p1dVarApply;
                                    if (this.M != 1) {
                                        int i = this.f + 1;
                                        if (i == this.d) {
                                            this.f = 0;
                                            this.e.request(i);
                                        } else {
                                            this.f = i;
                                        }
                                    }
                                    if (p1dVar instanceof sqf) {
                                        try {
                                            obj = ((sqf) p1dVar).get();
                                        } catch (Throwable th) {
                                            fz4.throwIfFatal(th);
                                            this.H.tryAddThrowableOrReport(th);
                                            if (!this.Q) {
                                                this.e.cancel();
                                                this.H.tryTerminateConsumer(this.N);
                                                return;
                                            }
                                            obj = null;
                                        }
                                        if (obj == null) {
                                            continue;
                                        } else if (this.a.isUnbounded()) {
                                            this.N.onNext(obj);
                                        } else {
                                            this.L = true;
                                            this.a.setSubscription(new g(obj, this.a));
                                        }
                                    } else {
                                        this.L = true;
                                        p1dVar.subscribe(this.a);
                                    }
                                } catch (Throwable th2) {
                                    fz4.throwIfFatal(th2);
                                    this.e.cancel();
                                    this.H.tryAddThrowableOrReport(th2);
                                    this.H.tryTerminateConsumer(this.N);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            fz4.throwIfFatal(th3);
                            this.e.cancel();
                            this.H.tryAddThrowableOrReport(th3);
                            this.H.tryTerminateConsumer(this.N);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // hy5.b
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
            this.H.tryTerminateAndReport();
        }

        @Override // hy5.f
        public void innerError(Throwable e) {
            if (this.H.tryAddThrowableOrReport(e)) {
                if (!this.Q) {
                    this.e.cancel();
                    this.C = true;
                }
                this.L = false;
                a();
            }
        }

        @Override // hy5.f
        public void innerNext(R value) {
            this.N.onNext(value);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.H.tryAddThrowableOrReport(t)) {
                this.C = true;
                a();
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.a.request(n);
        }
    }

    public static final class d<T, R> extends b<T, R> {
        private static final long serialVersionUID = 7898995095634264146L;
        public final oof<? super R> N;
        public final AtomicInteger Q;

        public d(oof<? super R> actual, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch) {
            super(mapper, prefetch);
            this.N = actual;
            this.Q = new AtomicInteger();
        }

        @Override // hy5.b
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
                                    p1d<? extends R> p1dVarApply = this.b.apply(tPoll);
                                    Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                                    p1d<? extends R> p1dVar = p1dVarApply;
                                    if (this.M != 1) {
                                        int i = this.f + 1;
                                        if (i == this.d) {
                                            this.f = 0;
                                            this.e.request(i);
                                        } else {
                                            this.f = i;
                                        }
                                    }
                                    if (p1dVar instanceof sqf) {
                                        try {
                                            Object obj = ((sqf) p1dVar).get();
                                            if (obj == null) {
                                                continue;
                                            } else if (!this.a.isUnbounded()) {
                                                this.L = true;
                                                this.a.setSubscription(new g(obj, this.a));
                                            } else if (!q17.onNext(this.N, obj, this, this.H)) {
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            fz4.throwIfFatal(th);
                                            this.e.cancel();
                                            this.H.tryAddThrowableOrReport(th);
                                            this.H.tryTerminateConsumer(this.N);
                                            return;
                                        }
                                    } else {
                                        this.L = true;
                                        p1dVar.subscribe(this.a);
                                    }
                                } catch (Throwable th2) {
                                    fz4.throwIfFatal(th2);
                                    this.e.cancel();
                                    this.H.tryAddThrowableOrReport(th2);
                                    this.H.tryTerminateConsumer(this.N);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            fz4.throwIfFatal(th3);
                            this.e.cancel();
                            this.H.tryAddThrowableOrReport(th3);
                            this.H.tryTerminateConsumer(this.N);
                            return;
                        }
                    }
                    if (this.Q.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // hy5.b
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
            this.H.tryTerminateAndReport();
        }

        @Override // hy5.f
        public void innerError(Throwable e) {
            this.e.cancel();
            q17.onError(this.N, e, this, this.H);
        }

        @Override // hy5.f
        public void innerNext(R value) {
            q17.onNext(this.N, value, this, this.H);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.cancel();
            q17.onError(this.N, t, this, this.H);
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.a.request(n);
        }
    }

    public static final class e<R> extends wof implements u76<R> {
        private static final long serialVersionUID = 897683679971470653L;
        public final f<R> F;
        public long H;

        public e(f<R> parent) {
            super(false);
            this.F = parent;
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
        public void onError(Throwable t) {
            long j = this.H;
            if (j != 0) {
                this.H = 0L;
                produced(j);
            }
            this.F.innerError(t);
        }

        @Override // defpackage.oof
        public void onNext(R t) {
            this.H++;
            this.F.innerNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            setSubscription(s);
        }
    }

    public interface f<T> {
        void innerComplete();

        void innerError(Throwable e);

        void innerNext(T value);
    }

    public static final class g<T> extends AtomicBoolean implements vof {
        private static final long serialVersionUID = -7606889335172043256L;
        public final oof<? super T> a;
        public final T b;

        public g(T value, oof<? super T> downstream) {
            this.b = value;
            this.a = downstream;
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

    public hy5(vw5<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, yw4 errorMode) {
        super(source);
        this.c = mapper;
        this.d = prefetch;
        this.e = errorMode;
    }

    public static <T, R> oof<T> subscribe(oof<? super R> s, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, yw4 errorMode) {
        int i = a.a[errorMode.ordinal()];
        if (i != 1) {
            return i != 2 ? new d(s, mapper, prefetch) : new c(s, mapper, prefetch, true);
        }
        return new c(s, mapper, prefetch, false);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        if (p66.tryScalarXMapSubscribe(this.b, s, this.c)) {
            return;
        }
        this.b.subscribe(subscribe(s, this.c, this.d, this.e));
    }
}
