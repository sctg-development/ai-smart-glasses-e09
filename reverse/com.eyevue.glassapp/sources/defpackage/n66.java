package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class n66<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final boolean f;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        public final AtomicInteger C;

        public a(oof<? super T> actual, long period, TimeUnit unit, e6e scheduler) {
            super(actual, period, unit, scheduler);
            this.C = new AtomicInteger(1);
        }

        @Override // n66.c
        public void b() {
            c();
            if (this.C.decrementAndGet() == 0) {
                this.a.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.C.incrementAndGet() == 2) {
                c();
                if (this.C.decrementAndGet() == 0) {
                    this.a.onComplete();
                }
            }
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        public b(oof<? super T> actual, long period, TimeUnit unit, e6e scheduler) {
            super(actual, period, unit, scheduler);
        }

        @Override // n66.c
        public void b() {
            this.a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final AtomicLong e = new AtomicLong();
        public final che f = new che();
        public vof m;

        public c(oof<? super T> actual, long period, TimeUnit unit, e6e scheduler) {
            this.a = actual;
            this.b = period;
            this.c = unit;
            this.d = scheduler;
        }

        public void a() {
            c94.dispose(this.f);
        }

        public abstract void b();

        public void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.e.get() != 0) {
                    this.a.onNext(andSet);
                    wm0.produced(this.e, 1L);
                } else {
                    cancel();
                    this.a.onError(new qfa("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            a();
            this.m.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            a();
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            a();
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.m, s)) {
                this.m = s;
                this.a.onSubscribe(this);
                che cheVar = this.f;
                e6e e6eVar = this.d;
                long j = this.b;
                cheVar.replace(e6eVar.schedulePeriodicallyDirect(this, j, j, this.c));
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.e, n);
            }
        }
    }

    public n66(vw5<T> source, long period, TimeUnit unit, e6e scheduler, boolean emitLast) {
        super(source);
        this.c = period;
        this.d = unit;
        this.e = scheduler;
        this.f = emitLast;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wie wieVar = new wie(s);
        if (this.f) {
            this.b.subscribe((u76) new a(wieVar, this.c, this.d, this.e));
        } else {
            this.b.subscribe((u76) new b(wieVar, this.c, this.d, this.e));
        }
    }
}
