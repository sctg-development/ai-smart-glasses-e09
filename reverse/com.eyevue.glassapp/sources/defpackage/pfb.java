package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pfb<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final deb<? extends T> e;

    public static final class a<T> implements wgb<T> {
        public final wgb<? super T> a;
        public final AtomicReference<o84> b;

        public a(wgb<? super T> actual, AtomicReference<o84> arbiter) {
            this.a = actual;
            this.b = arbiter;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.replace(this.b, d);
        }
    }

    public static final class b<T> extends AtomicReference<o84> implements wgb<T>, o84, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public deb<? extends T> C;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final che e = new che();
        public final AtomicLong f = new AtomicLong();
        public final AtomicReference<o84> m = new AtomicReference<>();

        public b(wgb<? super T> actual, long timeout, TimeUnit unit, e6e.c worker, deb<? extends T> fallback) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
            this.C = fallback;
        }

        public void a(long nextIndex) {
            this.e.replace(this.d.schedule(new e(nextIndex, this), this.b, this.c));
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.m);
            c94.dispose(this);
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.e.dispose();
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.f.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
                return;
            }
            this.e.dispose();
            this.a.onError(t);
            this.d.dispose();
        }

        @Override // defpackage.wgb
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.m, d);
        }

        @Override // pfb.d
        public void onTimeout(long idx) {
            if (this.f.compareAndSet(idx, Long.MAX_VALUE)) {
                c94.dispose(this.m);
                deb<? extends T> debVar = this.C;
                this.C = null;
                debVar.subscribe(new a(this.a, this));
                this.d.dispose();
            }
        }
    }

    public static final class c<T> extends AtomicLong implements wgb<T>, o84, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public final che e = new che();
        public final AtomicReference<o84> f = new AtomicReference<>();

        public c(wgb<? super T> actual, long timeout, TimeUnit unit, e6e.c worker) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
        }

        public void a(long nextIndex) {
            this.e.replace(this.d.schedule(new e(nextIndex, this), this.b, this.c));
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.f);
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.f.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.e.dispose();
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
                return;
            }
            this.e.dispose();
            this.a.onError(t);
            this.d.dispose();
        }

        @Override // defpackage.wgb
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.f, d);
        }

        @Override // pfb.d
        public void onTimeout(long idx) {
            if (compareAndSet(idx, Long.MAX_VALUE)) {
                c94.dispose(this.f);
                this.a.onError(new TimeoutException(bz4.timeoutMessage(this.b, this.c)));
                this.d.dispose();
            }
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

    public pfb(c4b<T> source, long timeout, TimeUnit unit, e6e scheduler, deb<? extends T> other) {
        super(source);
        this.b = timeout;
        this.c = unit;
        this.d = scheduler;
        this.e = other;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        if (this.e == null) {
            c cVar = new c(observer, this.b, this.c, this.d.createWorker());
            observer.onSubscribe(cVar);
            cVar.a(0L);
            this.a.subscribe(cVar);
            return;
        }
        b bVar = new b(observer, this.b, this.c, this.d.createWorker(), this.e);
        observer.onSubscribe(bVar);
        bVar.a(0L);
        this.a.subscribe(bVar);
    }
}
