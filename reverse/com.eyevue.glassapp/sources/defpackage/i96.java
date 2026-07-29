package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class i96<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final p1d<? extends T> f;

    public static final class a<T> implements u76<T> {
        public final oof<? super T> a;
        public final wof b;

        public a(oof<? super T> actual, wof arbiter) {
            this.a = actual;
            this.b = arbiter;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            this.b.setSubscription(s);
        }
    }

    public static final class b<T> extends wof implements u76<T>, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> F;
        public final long H;
        public final TimeUnit L;
        public final e6e.c M;
        public final che N;
        public final AtomicReference<vof> Q;
        public final AtomicLong X;
        public long Y;
        public p1d<? extends T> Z;

        public b(oof<? super T> actual, long timeout, TimeUnit unit, e6e.c worker, p1d<? extends T> fallback) {
            super(true);
            this.F = actual;
            this.H = timeout;
            this.L = unit;
            this.M = worker;
            this.Z = fallback;
            this.N = new che();
            this.Q = new AtomicReference<>();
            this.X = new AtomicLong();
        }

        public void c(long nextIndex) {
            this.N.replace(this.M.schedule(new e(nextIndex, this), this.H, this.L));
        }

        @Override // defpackage.wof, defpackage.vof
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
        public void onError(Throwable t) {
            if (this.X.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
                return;
            }
            this.N.dispose();
            this.F.onError(t);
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

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this.Q, s)) {
                setSubscription(s);
            }
        }

        @Override // i96.d
        public void onTimeout(long idx) {
            if (this.X.compareAndSet(idx, Long.MAX_VALUE)) {
                bpf.cancel(this.Q);
                long j = this.Y;
                if (j != 0) {
                    produced(j);
                }
                p1d<? extends T> p1dVar = this.Z;
                this.Z = null;
                p1dVar.subscribe(new a(this.F, this));
                this.M.dispose();
            }
        }
    }

    public static final class c<T> extends AtomicLong implements u76<T>, vof, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final che e = new che();
        public final AtomicReference<vof> f = new AtomicReference<>();
        public final AtomicLong m = new AtomicLong();

        public c(oof<? super T> actual, long timeout, TimeUnit unit, e6e.c worker) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
        }

        public void a(long nextIndex) {
            this.e.replace(this.d.schedule(new e(nextIndex, this), this.b, this.c));
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.f);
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
        public void onError(Throwable t) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
                return;
            }
            this.e.dispose();
            this.a.onError(t);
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

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.f, this.m, s);
        }

        @Override // i96.d
        public void onTimeout(long idx) {
            if (compareAndSet(idx, Long.MAX_VALUE)) {
                bpf.cancel(this.f);
                this.a.onError(new TimeoutException(bz4.timeoutMessage(this.b, this.c)));
                this.d.dispose();
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.f, this.m, n);
        }
    }

    public interface d {
        void onTimeout(long idx);
    }

    public static final class e implements Runnable {
        public final d a;
        public final long b;

        public e(long idx, d parent) {
            this.b = idx;
            this.a = parent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onTimeout(this.b);
        }
    }

    public i96(vw5<T> source, long timeout, TimeUnit unit, e6e scheduler, p1d<? extends T> other) {
        super(source);
        this.c = timeout;
        this.d = unit;
        this.e = scheduler;
        this.f = other;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (this.f == null) {
            c cVar = new c(s, this.c, this.d, this.e.createWorker());
            s.onSubscribe(cVar);
            cVar.a(0L);
            this.b.subscribe((u76) cVar);
            return;
        }
        b bVar = new b(s, this.c, this.d, this.e.createWorker(), this.f);
        s.onSubscribe(bVar);
        bVar.c(0L);
        this.b.subscribe((u76) bVar);
    }
}
