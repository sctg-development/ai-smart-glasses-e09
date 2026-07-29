package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xcb<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final boolean e;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        public final AtomicInteger m;

        public a(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e d6eVar) {
            super(vgbVar, j, timeUnit, d6eVar);
            this.m = new AtomicInteger(1);
        }

        @Override // xcb.c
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

        public b(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e d6eVar) {
            super(vgbVar, j, timeUnit, d6eVar);
        }

        @Override // xcb.c
        public void b() {
            this.a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements vgb<T>, p84, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public final AtomicReference<p84> e = new AtomicReference<>();
        public p84 f;

        public c(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        public void a() {
            d94.dispose(this.e);
        }

        public abstract void b();

        public void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.a.onNext(andSet);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            a();
            this.f.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            a();
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            a();
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                this.a.onSubscribe(this);
                d6e d6eVar = this.d;
                long j = this.b;
                d94.replace(this.e, d6eVar.schedulePeriodicallyDirect(this, j, j, this.c));
            }
        }
    }

    public xcb(eeb<T> eebVar, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        pie pieVar = new pie(vgbVar);
        if (this.e) {
            this.a.subscribe(new a(pieVar, this.b, this.c, this.d));
        } else {
            this.a.subscribe(new b(pieVar, this.b, this.c, this.d));
        }
    }
}
