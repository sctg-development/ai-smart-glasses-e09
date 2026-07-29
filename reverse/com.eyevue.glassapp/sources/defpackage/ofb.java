package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ofb<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final eeb<? extends T> e;

    public static final class a<T> implements vgb<T> {
        public final vgb<? super T> a;
        public final AtomicReference<p84> b;

        public a(vgb<? super T> vgbVar, AtomicReference<p84> atomicReference) {
            this.a = vgbVar;
            this.b = atomicReference;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this.b, p84Var);
        }
    }

    public static final class b<T> extends AtomicReference<p84> implements vgb<T>, p84, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public eeb<? extends T> C;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public final dhe e = new dhe();
        public final AtomicLong f = new AtomicLong();
        public final AtomicReference<p84> m = new AtomicReference<>();

        public b(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e.c cVar, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
            this.C = eebVar;
        }

        public void a(long j) {
            this.e.replace(this.d.schedule(new e(j, this), this.b, this.c));
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.m);
            d94.dispose(this);
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.e.dispose();
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.f.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
                return;
            }
            this.e.dispose();
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            long j = this.f.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.f.compareAndSet(j, j2)) {
                    this.e.get().dispose();
                    this.a.onNext(t);
                    a(j2);
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.m, p84Var);
        }

        @Override // ofb.d
        public void onTimeout(long j) {
            if (this.f.compareAndSet(j, Long.MAX_VALUE)) {
                d94.dispose(this.m);
                eeb<? extends T> eebVar = this.C;
                this.C = null;
                eebVar.subscribe(new a(this.a, this));
                this.d.dispose();
            }
        }
    }

    public static final class c<T> extends AtomicLong implements vgb<T>, p84, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public final dhe e = new dhe();
        public final AtomicReference<p84> f = new AtomicReference<>();

        public c(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e.c cVar) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        public void a(long j) {
            this.e.replace(this.d.schedule(new e(j, this), this.b, this.c));
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.f);
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.f.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.e.dispose();
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
                return;
            }
            this.e.dispose();
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.vgb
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

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.f, p84Var);
        }

        @Override // ofb.d
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                d94.dispose(this.f);
                this.a.onError(new TimeoutException(az4.timeoutMessage(this.b, this.c)));
                this.d.dispose();
            }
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

    public ofb(Observable<T> observable, long j, TimeUnit timeUnit, d6e d6eVar, eeb<? extends T> eebVar) {
        super(observable);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = eebVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        if (this.e == null) {
            c cVar = new c(vgbVar, this.b, this.c, this.d.createWorker());
            vgbVar.onSubscribe(cVar);
            cVar.a(0L);
            this.a.subscribe(cVar);
            return;
        }
        b bVar = new b(vgbVar, this.b, this.c, this.d.createWorker(), this.e);
        vgbVar.onSubscribe(bVar);
        bVar.a(0L);
        this.a.subscribe(bVar);
    }
}
