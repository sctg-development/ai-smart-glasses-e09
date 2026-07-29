package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class jfb<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final boolean e;

    public static final class a<T> extends AtomicInteger implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;
        public volatile boolean C;
        public Throwable F;
        public volatile boolean H;
        public volatile boolean L;
        public boolean M;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final boolean e;
        public final AtomicReference<T> f = new AtomicReference<>();
        public o84 m;

        public a(wgb<? super T> downstream, long timeout, TimeUnit unit, e6e.c worker, boolean emitLast) {
            this.a = downstream;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
            this.e = emitLast;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f;
            wgb<? super T> wgbVar = this.a;
            int iAddAndGet = 1;
            while (!this.H) {
                boolean z = this.C;
                if (z && this.F != null) {
                    atomicReference.lazySet(null);
                    wgbVar.onError(this.F);
                    this.d.dispose();
                    return;
                }
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    T andSet = atomicReference.getAndSet(null);
                    if (!z2 && this.e) {
                        wgbVar.onNext(andSet);
                    }
                    wgbVar.onComplete();
                    this.d.dispose();
                    return;
                }
                if (z2) {
                    if (this.L) {
                        this.M = false;
                        this.L = false;
                    }
                } else if (!this.M || this.L) {
                    wgbVar.onNext(atomicReference.getAndSet(null));
                    this.L = false;
                    this.M = true;
                    this.d.schedule(this, this.b, this.c);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.H = true;
            this.m.dispose();
            this.d.dispose();
            if (getAndIncrement() == 0) {
                this.f.lazySet(null);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.H;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.C = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.F = t;
            this.C = true;
            a();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.f.set(t);
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.m, d)) {
                this.m = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.L = true;
            a();
        }
    }

    public jfb(c4b<T> source, long timeout, TimeUnit unit, e6e scheduler, boolean emitLast) {
        super(source);
        this.b = timeout;
        this.c = unit;
        this.d = scheduler;
        this.e = emitLast;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b, this.c, this.d.createWorker(), this.e));
    }
}
