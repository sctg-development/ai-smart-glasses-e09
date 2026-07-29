package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ycb<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final boolean e;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        public final AtomicInteger m;

        public a(wgb<? super T> actual, long period, TimeUnit unit, e6e scheduler) {
            super(actual, period, unit, scheduler);
            this.m = new AtomicInteger(1);
        }

        @Override // ycb.c
        public void b() {
            c();
            if (this.m.decrementAndGet() == 0) {
                this.a.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.m.incrementAndGet() == 2) {
                c();
                if (this.m.decrementAndGet() == 0) {
                    this.a.onComplete();
                }
            }
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        public b(wgb<? super T> actual, long period, TimeUnit unit, e6e scheduler) {
            super(actual, period, unit, scheduler);
        }

        @Override // ycb.c
        public void b() {
            this.a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final AtomicReference<o84> e = new AtomicReference<>();
        public o84 f;

        public c(wgb<? super T> actual, long period, TimeUnit unit, e6e scheduler) {
            this.a = actual;
            this.b = period;
            this.c = unit;
            this.d = scheduler;
        }

        public void a() {
            c94.dispose(this.e);
        }

        public abstract void b();

        public void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.a.onNext(andSet);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            a();
            this.f.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            a();
            b();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            a();
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
                e6e e6eVar = this.d;
                long j = this.b;
                c94.replace(this.e, e6eVar.schedulePeriodicallyDirect(this, j, j, this.c));
            }
        }
    }

    public ycb(deb<T> source, long period, TimeUnit unit, e6e scheduler, boolean emitLast) {
        super(source);
        this.b = period;
        this.c = unit;
        this.d = scheduler;
        this.e = emitLast;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        oie oieVar = new oie(t);
        if (this.e) {
            this.a.subscribe(new a(oieVar, this.b, this.c, this.d));
        } else {
            this.a.subscribe(new b(oieVar, this.b, this.c, this.d));
        }
    }
}
