package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class g1h<T> extends a56<T> {
    public volatile boolean C;
    public boolean M;
    public final tcf<T> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public Throwable f;
    public final AtomicReference<oof<? super T>> m = new AtomicReference<>();
    public final AtomicBoolean F = new AtomicBoolean();
    public final pt0<T> H = new a();
    public final AtomicLong L = new AtomicLong();

    public final class a extends pt0<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        public a() {
        }

        @Override // defpackage.vof
        public void cancel() {
            if (g1h.this.C) {
                return;
            }
            g1h.this.C = true;
            g1h.this.c();
            g1h.this.m.lazySet(null);
            if (g1h.this.H.getAndIncrement() == 0) {
                g1h.this.m.lazySet(null);
                g1h g1hVar = g1h.this;
                if (g1hVar.M) {
                    return;
                }
                g1hVar.b.clear();
            }
        }

        @Override // defpackage.exe
        public void clear() {
            g1h.this.b.clear();
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return g1h.this.b.isEmpty();
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            return g1h.this.b.poll();
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(g1h.this.L, n);
                g1h.this.d();
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int requestedMode) {
            if ((requestedMode & 2) == 0) {
                return 0;
            }
            g1h.this.M = true;
            return 2;
        }
    }

    public g1h(int capacityHint, Runnable onTerminate, boolean delayError) {
        this.b = new tcf<>(capacityHint);
        this.c = new AtomicReference<>(onTerminate);
        this.d = delayError;
    }

    @iya
    @zv1
    public static <T> g1h<T> create() {
        return new g1h<>(vw5.bufferSize(), null, true);
    }

    public boolean b(boolean failFast, boolean d, boolean empty, oof<? super T> a2, tcf<T> q) {
        if (this.C) {
            q.clear();
            this.m.lazySet(null);
            return true;
        }
        if (!d) {
            return false;
        }
        if (failFast && this.f != null) {
            q.clear();
            this.m.lazySet(null);
            a2.onError(this.f);
            return true;
        }
        if (!empty) {
            return false;
        }
        Throwable th = this.f;
        this.m.lazySet(null);
        if (th != null) {
            a2.onError(th);
        } else {
            a2.onComplete();
        }
        return true;
    }

    public void c() {
        Runnable andSet = this.c.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    public void d() {
        if (this.H.getAndIncrement() != 0) {
            return;
        }
        oof<? super T> oofVar = this.m.get();
        int iAddAndGet = 1;
        while (oofVar == null) {
            iAddAndGet = this.H.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                oofVar = this.m.get();
            }
        }
        if (this.M) {
            e(oofVar);
        } else {
            f(oofVar);
        }
    }

    public void e(oof<? super T> a2) {
        tcf<T> tcfVar = this.b;
        boolean z = this.d;
        int iAddAndGet = 1;
        while (!this.C) {
            boolean z2 = this.e;
            if (!z && z2 && this.f != null) {
                tcfVar.clear();
                this.m.lazySet(null);
                a2.onError(this.f);
                return;
            }
            a2.onNext(null);
            if (z2) {
                this.m.lazySet(null);
                Throwable th = this.f;
                if (th != null) {
                    a2.onError(th);
                    return;
                } else {
                    a2.onComplete();
                    return;
                }
            }
            iAddAndGet = this.H.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.m.lazySet(null);
    }

    public void f(oof<? super T> a2) {
        long j;
        tcf<T> tcfVar = this.b;
        boolean z = true;
        boolean z2 = !this.d;
        int iAddAndGet = 1;
        while (true) {
            long j2 = this.L.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = j3;
                    break;
                }
                boolean z3 = this.e;
                T tPoll = tcfVar.poll();
                boolean z4 = tPoll == null ? z : false;
                j = j3;
                if (b(z2, z3, z4, a2, tcfVar)) {
                    return;
                }
                if (z4) {
                    break;
                }
                a2.onNext(tPoll);
                j3 = 1 + j;
                z = true;
            }
            if (j2 == j3 && b(z2, this.e, tcfVar.isEmpty(), a2, tcfVar)) {
                return;
            }
            if (j != 0 && j2 != Long.MAX_VALUE) {
                this.L.addAndGet(-j);
            }
            iAddAndGet = this.H.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                z = true;
            }
        }
    }

    @Override // defpackage.a56
    @h1b
    @zv1
    public Throwable getThrowable() {
        if (this.e) {
            return this.f;
        }
        return null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasComplete() {
        return this.e && this.f == null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasSubscribers() {
        return this.m.get() != null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasThrowable() {
        return this.e && this.f != null;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (this.e || this.C) {
            return;
        }
        this.e = true;
        c();
        d();
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (this.e || this.C) {
            dxd.onError(t);
            return;
        }
        this.f = t;
        this.e = true;
        c();
        d();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.e || this.C) {
            return;
        }
        this.b.offer(t);
        d();
    }

    @Override // defpackage.oof
    public void onSubscribe(vof s) {
        if (this.e || this.C) {
            s.cancel();
        } else {
            s.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (this.F.get() || !this.F.compareAndSet(false, true)) {
            os4.error(new IllegalStateException("This processor allows only a single Subscriber"), s);
            return;
        }
        s.onSubscribe(this.H);
        this.m.set(s);
        if (this.C) {
            this.m.lazySet(null);
        } else {
            d();
        }
    }

    @iya
    @zv1
    public static <T> g1h<T> create(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return new g1h<>(capacityHint, null, true);
    }

    @iya
    @zv1
    public static <T> g1h<T> create(boolean delayError) {
        return new g1h<>(vw5.bufferSize(), null, delayError);
    }

    @iya
    @zv1
    public static <T> g1h<T> create(int capacityHint, @iya Runnable onTerminate) {
        return create(capacityHint, onTerminate, true);
    }

    @iya
    @zv1
    public static <T> g1h<T> create(int capacityHint, @iya Runnable onTerminate, boolean delayError) {
        Objects.requireNonNull(onTerminate, "onTerminate");
        e3b.verifyPositive(capacityHint, "capacityHint");
        return new g1h<>(capacityHint, onTerminate, delayError);
    }
}
