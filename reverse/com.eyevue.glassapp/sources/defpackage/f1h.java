package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class f1h<T> extends b56<T> {
    public volatile boolean C;
    public final AtomicBoolean F;
    public final qt0<T> H;
    public final AtomicLong L;
    public boolean M;
    public final ucf<T> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public Throwable f;
    public final AtomicReference<oof<? super T>> m;

    public final class a extends qt0<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        public a() {
        }

        @Override // defpackage.vof
        public void cancel() {
            if (f1h.this.C) {
                return;
            }
            f1h.this.C = true;
            f1h.this.c();
            f1h.this.m.lazySet(null);
            if (f1h.this.H.getAndIncrement() == 0) {
                f1h.this.m.lazySet(null);
                f1h f1hVar = f1h.this;
                if (f1hVar.M) {
                    return;
                }
                f1hVar.b.clear();
            }
        }

        @Override // defpackage.fxe
        public void clear() {
            f1h.this.b.clear();
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return f1h.this.b.isEmpty();
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() {
            return f1h.this.b.poll();
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(f1h.this.L, j);
                f1h.this.d();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            f1h.this.M = true;
            return 2;
        }
    }

    public f1h(int i) {
        this(i, null, true);
    }

    @yv1
    @hya
    public static <T> f1h<T> create() {
        return new f1h<>(ww5.bufferSize());
    }

    public boolean b(boolean z, boolean z2, boolean z3, oof<? super T> oofVar, ucf<T> ucfVar) {
        if (this.C) {
            ucfVar.clear();
            this.m.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.f != null) {
            ucfVar.clear();
            this.m.lazySet(null);
            oofVar.onError(this.f);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.f;
        this.m.lazySet(null);
        if (th != null) {
            oofVar.onError(th);
        } else {
            oofVar.onComplete();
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

    public void e(oof<? super T> oofVar) {
        ucf<T> ucfVar = this.b;
        boolean z = this.d;
        int iAddAndGet = 1;
        while (!this.C) {
            boolean z2 = this.e;
            if (!z && z2 && this.f != null) {
                ucfVar.clear();
                this.m.lazySet(null);
                oofVar.onError(this.f);
                return;
            }
            oofVar.onNext(null);
            if (z2) {
                this.m.lazySet(null);
                Throwable th = this.f;
                if (th != null) {
                    oofVar.onError(th);
                    return;
                } else {
                    oofVar.onComplete();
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

    public void f(oof<? super T> oofVar) {
        long j;
        ucf<T> ucfVar = this.b;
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
                T tPoll = ucfVar.poll();
                boolean z4 = tPoll == null ? z : false;
                j = j3;
                if (b(z2, z3, z4, oofVar, ucfVar)) {
                    return;
                }
                if (z4) {
                    break;
                }
                oofVar.onNext(tPoll);
                j3 = 1 + j;
                z = true;
            }
            if (j2 == j3 && b(z2, this.e, ucfVar.isEmpty(), oofVar, ucfVar)) {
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

    @Override // defpackage.b56
    @g1b
    public Throwable getThrowable() {
        if (this.e) {
            return this.f;
        }
        return null;
    }

    @Override // defpackage.b56
    public boolean hasComplete() {
        return this.e && this.f == null;
    }

    @Override // defpackage.b56
    public boolean hasSubscribers() {
        return this.m.get() != null;
    }

    @Override // defpackage.b56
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
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.e || this.C) {
            exd.onError(th);
            return;
        }
        this.f = th;
        this.e = true;
        c();
        d();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.e || this.C) {
            return;
        }
        this.b.offer(t);
        d();
    }

    @Override // defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (this.e || this.C) {
            vofVar.cancel();
        } else {
            vofVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (this.F.get() || !this.F.compareAndSet(false, true)) {
            ps4.error(new IllegalStateException("This processor allows only a single Subscriber"), oofVar);
            return;
        }
        oofVar.onSubscribe(this.H);
        this.m.set(oofVar);
        if (this.C) {
            this.m.lazySet(null);
        } else {
            d();
        }
    }

    public f1h(int i, Runnable runnable) {
        this(i, runnable, true);
    }

    @yv1
    @hya
    public static <T> f1h<T> create(int i) {
        return new f1h<>(i);
    }

    public f1h(int i, Runnable runnable, boolean z) {
        this.b = new ucf<>(d3b.verifyPositive(i, "capacityHint"));
        this.c = new AtomicReference<>(runnable);
        this.d = z;
        this.m = new AtomicReference<>();
        this.F = new AtomicBoolean();
        this.H = new a();
        this.L = new AtomicLong();
    }

    @yv1
    @hya
    public static <T> f1h<T> create(boolean z) {
        return new f1h<>(ww5.bufferSize(), null, z);
    }

    @yv1
    @hya
    public static <T> f1h<T> create(int i, Runnable runnable) {
        d3b.requireNonNull(runnable, "onTerminate");
        return new f1h<>(i, runnable);
    }

    @yv1
    @hya
    public static <T> f1h<T> create(int i, Runnable runnable, boolean z) {
        d3b.requireNonNull(runnable, "onTerminate");
        return new f1h<>(i, runnable, z);
    }
}
