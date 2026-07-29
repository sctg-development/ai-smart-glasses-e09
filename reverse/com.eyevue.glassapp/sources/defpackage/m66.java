package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class m66<T> extends n1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final boolean f;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        public final AtomicInteger C;

        public a(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e d6eVar) {
            super(oofVar, j, timeUnit, d6eVar);
            this.C = new AtomicInteger(1);
        }

        @Override // m66.c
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

        public b(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e d6eVar) {
            super(oofVar, j, timeUnit, d6eVar);
        }

        @Override // m66.c
        public void b() {
            this.a.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            c();
        }
    }

    public static abstract class c<T> extends AtomicReference<T> implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public final AtomicLong e = new AtomicLong();
        public final dhe f = new dhe();
        public vof m;

        public c(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = oofVar;
            this.b = j;
            this.c = timeUnit;
            this.d = d6eVar;
        }

        public void a() {
            d94.dispose(this.f);
        }

        public abstract void b();

        public void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.e.get() != 0) {
                    this.a.onNext(andSet);
                    xm0.produced(this.e, 1L);
                } else {
                    cancel();
                    this.a.onError(new rfa("Couldn't emit value due to lack of requests!"));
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
        public void onError(Throwable th) {
            a();
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.m, vofVar)) {
                this.m = vofVar;
                this.a.onSubscribe(this);
                dhe dheVar = this.f;
                d6e d6eVar = this.d;
                long j = this.b;
                dheVar.replace(d6eVar.schedulePeriodicallyDirect(this, j, j, this.c));
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.e, j);
            }
        }
    }

    public m66(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        vie vieVar = new vie(oofVar);
        if (this.f) {
            this.b.subscribe((v76) new a(vieVar, this.c, this.d, this.e));
        } else {
            this.b.subscribe((v76) new b(vieVar, this.c, this.d, this.e));
        }
    }
}
