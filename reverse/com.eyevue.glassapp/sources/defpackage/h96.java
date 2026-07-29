package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h96<T> extends n1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final p1d<? extends T> f;

    public static final class a<T> implements v76<T> {
        public final oof<? super T> a;
        public final xof b;

        public a(oof<? super T> oofVar, xof xofVar) {
            this.a = oofVar;
            this.b = xofVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.b.setSubscription(vofVar);
        }
    }

    public static final class b<T> extends xof implements v76<T>, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> F;
        public final long H;
        public final TimeUnit L;
        public final d6e.c M;
        public final dhe N;
        public final AtomicReference<vof> Q;
        public final AtomicLong X;
        public long Y;
        public p1d<? extends T> Z;

        public b(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e.c cVar, p1d<? extends T> p1dVar) {
            super(true);
            this.F = oofVar;
            this.H = j;
            this.L = timeUnit;
            this.M = cVar;
            this.Z = p1dVar;
            this.N = new dhe();
            this.Q = new AtomicReference<>();
            this.X = new AtomicLong();
        }

        public void c(long j) {
            this.N.replace(this.M.schedule(new e(j, this), this.H, this.L));
        }

        @Override // defpackage.xof, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.X.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.N.dispose();
                this.F.onComplete();
                this.M.dispose();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.X.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
                return;
            }
            this.N.dispose();
            this.F.onError(th);
            this.M.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.X.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.X.compareAndSet(j, j2)) {
                    this.N.get().dispose();
                    this.Y++;
                    this.F.onNext(t);
                    c(j2);
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this.Q, vofVar)) {
                setSubscription(vofVar);
            }
        }

        @Override // h96.d
        public void onTimeout(long j) {
            if (this.X.compareAndSet(j, Long.MAX_VALUE)) {
                cpf.cancel(this.Q);
                long j2 = this.Y;
                if (j2 != 0) {
                    produced(j2);
                }
                p1d<? extends T> p1dVar = this.Z;
                this.Z = null;
                p1dVar.subscribe(new a(this.F, this));
                this.M.dispose();
            }
        }
    }

    public static final class c<T> extends AtomicLong implements v76<T>, vof, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public final dhe e = new dhe();
        public final AtomicReference<vof> f = new AtomicReference<>();
        public final AtomicLong m = new AtomicLong();

        public c(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e.c cVar) {
            this.a = oofVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        public void a(long j) {
            this.e.replace(this.d.schedule(new e(j, this), this.b, this.c));
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.f);
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.e.dispose();
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
                return;
            }
            this.e.dispose();
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.e.get().dispose();
                    this.a.onNext(t);
                    a(j2);
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.f, this.m, vofVar);
        }

        @Override // h96.d
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                cpf.cancel(this.f);
                this.a.onError(new TimeoutException(az4.timeoutMessage(this.b, this.c)));
                this.d.dispose();
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.f, this.m, j);
        }
    }

    public interface d {
        void onTimeout(long j);
    }

    public static final class e implements Runnable {
        public final d a;
        public final long b;

        public e(long j, d dVar) {
            this.b = j;
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onTimeout(this.b);
        }
    }

    public h96(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar, p1d<? extends T> p1dVar) {
        super(ww5Var);
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (this.f == null) {
            c cVar = new c(oofVar, this.c, this.d, this.e.createWorker());
            oofVar.onSubscribe(cVar);
            cVar.a(0L);
            this.b.subscribe((v76) cVar);
            return;
        }
        b bVar = new b(oofVar, this.c, this.d, this.e.createWorker(), this.f);
        oofVar.onSubscribe(bVar);
        bVar.c(0L);
        this.b.subscribe((v76) bVar);
    }
}
