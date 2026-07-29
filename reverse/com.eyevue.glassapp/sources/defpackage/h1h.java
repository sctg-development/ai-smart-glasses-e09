package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h1h<T> extends fof<T> {
    public boolean H;
    public final tcf<T> a;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable m;
    public final AtomicReference<wgb<? super T>> b = new AtomicReference<>();
    public final AtomicBoolean C = new AtomicBoolean();
    public final nt0<T> F = new a();

    public final class a extends nt0<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        public a() {
        }

        @Override // defpackage.exe
        public void clear() {
            h1h.this.a.clear();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (h1h.this.e) {
                return;
            }
            h1h.this.e = true;
            h1h.this.a();
            h1h.this.b.lazySet(null);
            if (h1h.this.F.getAndIncrement() == 0) {
                h1h.this.b.lazySet(null);
                h1h h1hVar = h1h.this;
                if (h1hVar.H) {
                    return;
                }
                h1hVar.a.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return h1h.this.e;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return h1h.this.a.isEmpty();
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            return h1h.this.a.poll();
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
                return 0;
            }
            h1h.this.H = true;
            return 2;
        }
    }

    public h1h(int capacityHint, Runnable onTerminate, boolean delayError) {
        this.a = new tcf<>(capacityHint);
        this.c = new AtomicReference<>(onTerminate);
        this.d = delayError;
    }

    @iya
    @zv1
    public static <T> h1h<T> create() {
        return new h1h<>(c4b.bufferSize(), null, true);
    }

    public void a() {
        Runnable runnable = this.c.get();
        if (runnable == null || !fra.a(this.c, runnable, null)) {
            return;
        }
        runnable.run();
    }

    public void b() {
        if (this.F.getAndIncrement() != 0) {
            return;
        }
        wgb<? super T> wgbVar = this.b.get();
        int iAddAndGet = 1;
        while (wgbVar == null) {
            iAddAndGet = this.F.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                wgbVar = this.b.get();
            }
        }
        if (this.H) {
            c(wgbVar);
        } else {
            d(wgbVar);
        }
    }

    public void c(wgb<? super T> a2) {
        tcf<T> tcfVar = this.a;
        boolean z = this.d;
        int iAddAndGet = 1;
        while (!this.e) {
            boolean z2 = this.f;
            if (!z && z2 && f(tcfVar, a2)) {
                return;
            }
            a2.onNext(null);
            if (z2) {
                e(a2);
                return;
            } else {
                iAddAndGet = this.F.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.b.lazySet(null);
    }

    public void d(wgb<? super T> wgbVar) {
        tcf<T> tcfVar = this.a;
        boolean z = this.d;
        boolean z2 = true;
        int iAddAndGet = 1;
        while (!this.e) {
            boolean z3 = this.f;
            T tPoll = this.a.poll();
            boolean z4 = tPoll == null;
            if (z3) {
                if (!z && z2) {
                    if (f(tcfVar, wgbVar)) {
                        return;
                    } else {
                        z2 = false;
                    }
                }
                if (z4) {
                    e(wgbVar);
                    return;
                }
            }
            if (z4) {
                iAddAndGet = this.F.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                wgbVar.onNext(tPoll);
            }
        }
        this.b.lazySet(null);
        tcfVar.clear();
    }

    public void e(wgb<? super T> a2) {
        this.b.lazySet(null);
        Throwable th = this.m;
        if (th != null) {
            a2.onError(th);
        } else {
            a2.onComplete();
        }
    }

    public boolean f(final exe<T> q, wgb<? super T> a2) {
        Throwable th = this.m;
        if (th == null) {
            return false;
        }
        this.b.lazySet(null);
        q.clear();
        a2.onError(th);
        return true;
    }

    @Override // defpackage.fof
    @h1b
    @zv1
    public Throwable getThrowable() {
        if (this.f) {
            return this.m;
        }
        return null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasComplete() {
        return this.f && this.m == null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasObservers() {
        return this.b.get() != null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasThrowable() {
        return this.f && this.m != null;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        a();
        b();
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (this.f || this.e) {
            dxd.onError(t);
            return;
        }
        this.m = t;
        this.f = true;
        a();
        b();
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.f || this.e) {
            return;
        }
        this.a.offer(t);
        b();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        if (this.f || this.e) {
            d.dispose();
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        if (this.C.get() || !this.C.compareAndSet(false, true)) {
            ur4.error(new IllegalStateException("Only a single observer allowed."), observer);
            return;
        }
        observer.onSubscribe(this.F);
        this.b.lazySet(observer);
        if (this.e) {
            this.b.lazySet(null);
        } else {
            b();
        }
    }

    @iya
    @zv1
    public static <T> h1h<T> create(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return new h1h<>(capacityHint, null, true);
    }

    @iya
    @zv1
    public static <T> h1h<T> create(int capacityHint, @iya Runnable onTerminate) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        Objects.requireNonNull(onTerminate, "onTerminate");
        return new h1h<>(capacityHint, onTerminate, true);
    }

    @iya
    @zv1
    public static <T> h1h<T> create(int capacityHint, @iya Runnable onTerminate, boolean delayError) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        Objects.requireNonNull(onTerminate, "onTerminate");
        return new h1h<>(capacityHint, onTerminate, delayError);
    }

    @iya
    @zv1
    public static <T> h1h<T> create(boolean delayError) {
        return new h1h<>(c4b.bufferSize(), null, delayError);
    }
}
