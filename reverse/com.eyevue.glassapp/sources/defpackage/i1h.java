package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class i1h<T> extends eof<T> {
    public final AtomicBoolean C;
    public final ot0<T> F;
    public boolean H;
    public final ucf<T> a;
    public final AtomicReference<vgb<? super T>> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable m;

    public final class a extends ot0<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        public a() {
        }

        @Override // defpackage.fxe
        public void clear() {
            i1h.this.a.clear();
        }

        @Override // defpackage.p84
        public void dispose() {
            if (i1h.this.e) {
                return;
            }
            i1h.this.e = true;
            i1h.this.a();
            i1h.this.b.lazySet(null);
            if (i1h.this.F.getAndIncrement() == 0) {
                i1h.this.b.lazySet(null);
                i1h i1hVar = i1h.this;
                if (i1hVar.H) {
                    return;
                }
                i1hVar.a.clear();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return i1h.this.e;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return i1h.this.a.isEmpty();
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            return i1h.this.a.poll();
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            i1h.this.H = true;
            return 2;
        }
    }

    public i1h(int i, boolean z) {
        this.a = new ucf<>(d3b.verifyPositive(i, "capacityHint"));
        this.c = new AtomicReference<>();
        this.d = z;
        this.b = new AtomicReference<>();
        this.C = new AtomicBoolean();
        this.F = new a();
    }

    @yv1
    @hya
    public static <T> i1h<T> create() {
        return new i1h<>(Observable.bufferSize(), true);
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
        vgb<? super T> vgbVar = this.b.get();
        int iAddAndGet = 1;
        while (vgbVar == null) {
            iAddAndGet = this.F.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                vgbVar = this.b.get();
            }
        }
        if (this.H) {
            c(vgbVar);
        } else {
            d(vgbVar);
        }
    }

    public void c(vgb<? super T> vgbVar) {
        ucf<T> ucfVar = this.a;
        boolean z = this.d;
        int iAddAndGet = 1;
        while (!this.e) {
            boolean z2 = this.f;
            if (!z && z2 && f(ucfVar, vgbVar)) {
                return;
            }
            vgbVar.onNext(null);
            if (z2) {
                e(vgbVar);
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

    public void d(vgb<? super T> vgbVar) {
        ucf<T> ucfVar = this.a;
        boolean z = this.d;
        boolean z2 = true;
        int iAddAndGet = 1;
        while (!this.e) {
            boolean z3 = this.f;
            T tPoll = this.a.poll();
            boolean z4 = tPoll == null;
            if (z3) {
                if (!z && z2) {
                    if (f(ucfVar, vgbVar)) {
                        return;
                    } else {
                        z2 = false;
                    }
                }
                if (z4) {
                    e(vgbVar);
                    return;
                }
            }
            if (z4) {
                iAddAndGet = this.F.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                vgbVar.onNext(tPoll);
            }
        }
        this.b.lazySet(null);
        ucfVar.clear();
    }

    public void e(vgb<? super T> vgbVar) {
        this.b.lazySet(null);
        Throwable th = this.m;
        if (th != null) {
            vgbVar.onError(th);
        } else {
            vgbVar.onComplete();
        }
    }

    public boolean f(fxe<T> fxeVar, vgb<? super T> vgbVar) {
        Throwable th = this.m;
        if (th == null) {
            return false;
        }
        this.b.lazySet(null);
        fxeVar.clear();
        vgbVar.onError(th);
        return true;
    }

    @Override // defpackage.eof
    @g1b
    public Throwable getThrowable() {
        if (this.f) {
            return this.m;
        }
        return null;
    }

    @Override // defpackage.eof
    public boolean hasComplete() {
        return this.f && this.m == null;
    }

    @Override // defpackage.eof
    public boolean hasObservers() {
        return this.b.get() != null;
    }

    @Override // defpackage.eof
    public boolean hasThrowable() {
        return this.f && this.m != null;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (this.f || this.e) {
            return;
        }
        this.f = true;
        a();
        b();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f || this.e) {
            exd.onError(th);
            return;
        }
        this.m = th;
        this.f = true;
        a();
        b();
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f || this.e) {
            return;
        }
        this.a.offer(t);
        b();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (this.f || this.e) {
            p84Var.dispose();
        }
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        if (this.C.get() || !this.C.compareAndSet(false, true)) {
            vr4.error(new IllegalStateException("Only a single observer allowed."), vgbVar);
            return;
        }
        vgbVar.onSubscribe(this.F);
        this.b.lazySet(vgbVar);
        if (this.e) {
            this.b.lazySet(null);
        } else {
            b();
        }
    }

    @yv1
    @hya
    public static <T> i1h<T> create(int i) {
        return new i1h<>(i, true);
    }

    @yv1
    @hya
    public static <T> i1h<T> create(int i, Runnable runnable) {
        return new i1h<>(i, runnable, true);
    }

    @yv1
    @hya
    public static <T> i1h<T> create(int i, Runnable runnable, boolean z) {
        return new i1h<>(i, runnable, z);
    }

    @yv1
    @hya
    public static <T> i1h<T> create(boolean z) {
        return new i1h<>(Observable.bufferSize(), z);
    }

    public i1h(int i, Runnable runnable) {
        this(i, runnable, true);
    }

    public i1h(int i, Runnable runnable, boolean z) {
        this.a = new ucf<>(d3b.verifyPositive(i, "capacityHint"));
        this.c = new AtomicReference<>(d3b.requireNonNull(runnable, "onTerminate"));
        this.d = z;
        this.b = new AtomicReference<>();
        this.C = new AtomicBoolean();
        this.F = new a();
    }
}
