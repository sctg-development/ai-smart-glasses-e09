package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class uxb<T> extends vw5<T> {
    public final lxb<? extends T> b;
    public final int c;
    public final boolean d;

    public static final class a<T> extends AtomicReference<vof> implements u76<T> {
        private static final long serialVersionUID = 8410034718427740355L;
        public final c<T> a;
        public final int b;
        public final int c;
        public long d;
        public volatile ywe<T> e;

        public a(c<T> parent, int prefetch) {
            this.a = parent;
            this.b = prefetch;
            this.c = prefetch - (prefetch >> 2);
        }

        public ywe<T> a() {
            ywe<T> yweVar = this.e;
            if (yweVar != null) {
                return yweVar;
            }
            rcf rcfVar = new rcf(this.b);
            this.e = rcfVar;
            return rcfVar;
        }

        public boolean cancel() {
            return bpf.cancel(this);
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
            this.a.onNext(this, t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, this.b);
        }

        public void request(long n) {
            long j = this.d + n;
            if (j < this.c) {
                this.d = j;
            } else {
                this.d = 0L;
                get().request(j);
            }
        }

        public void requestOne() {
            long j = this.d + 1;
            if (j != this.c) {
                this.d = j;
            } else {
                this.d = 0L;
                get().request(j);
            }
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = 6312374661811000451L;

        public b(oof<? super T> actual, int n, int prefetch) {
            super(actual, n, prefetch);
        }

        @Override // uxb.c
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            d();
        }

        public void d() {
            boolean z;
            T tPoll;
            a<T>[] aVarArr = this.b;
            int length = aVarArr.length;
            oof<? super T> oofVar = this.a;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.e) {
                        b();
                        return;
                    }
                    Throwable th = this.c.get();
                    if (th != null) {
                        b();
                        oofVar.onError(th);
                        return;
                    }
                    boolean z2 = this.f.get() == 0;
                    boolean z3 = true;
                    for (a<T> aVar : aVarArr) {
                        ywe<T> yweVar = aVar.e;
                        if (yweVar != null && (tPoll = yweVar.poll()) != null) {
                            oofVar.onNext(tPoll);
                            aVar.requestOne();
                            j2++;
                            if (j2 == j) {
                                break;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (!z2 || !z3) {
                        if (z3) {
                            break;
                        }
                    } else {
                        oofVar.onComplete();
                        return;
                    }
                }
                if (j2 == j) {
                    if (this.e) {
                        b();
                        return;
                    }
                    Throwable th2 = this.c.get();
                    if (th2 != null) {
                        b();
                        oofVar.onError(th2);
                        return;
                    }
                    boolean z4 = this.f.get() == 0;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = true;
                            break;
                        }
                        ywe<T> yweVar2 = aVarArr[i].e;
                        if (yweVar2 != null && !yweVar2.isEmpty()) {
                            z = false;
                            break;
                        }
                        i++;
                    }
                    if (z4 && z) {
                        oofVar.onComplete();
                        return;
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.d, j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // uxb.c
        public void onComplete() {
            this.f.decrementAndGet();
            c();
        }

        @Override // uxb.c
        public void onError(Throwable e) {
            if (this.c.compareAndSet(null, e)) {
                a();
                c();
            } else if (e != this.c.get()) {
                dxd.onError(e);
            }
        }

        @Override // uxb.c
        public void onNext(a<T> inner, T value) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.d.get() != 0) {
                    this.a.onNext(value);
                    if (this.d.get() != Long.MAX_VALUE) {
                        this.d.decrementAndGet();
                    }
                    inner.request(1L);
                } else if (!inner.a().offer(value)) {
                    a();
                    qfa qfaVar = new qfa("Queue full?!");
                    if (this.c.compareAndSet(null, qfaVar)) {
                        this.a.onError(qfaVar);
                        return;
                    } else {
                        dxd.onError(qfaVar);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!inner.a().offer(value)) {
                a();
                onError(new qfa("Queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            d();
        }
    }

    public static abstract class c<T> extends AtomicInteger implements vof {
        private static final long serialVersionUID = 3100232009247827843L;
        public final oof<? super T> a;
        public final a<T>[] b;
        public volatile boolean e;
        public final mb0 c = new mb0();
        public final AtomicLong d = new AtomicLong();
        public final AtomicInteger f = new AtomicInteger();

        public c(oof<? super T> actual, int n, int prefetch) {
            this.a = actual;
            a<T>[] aVarArr = new a[n];
            for (int i = 0; i < n; i++) {
                aVarArr[i] = new a<>(this, prefetch);
            }
            this.b = aVarArr;
            this.f.lazySet(n);
        }

        public void a() {
            for (a<T> aVar : this.b) {
                aVar.cancel();
            }
        }

        public void b() {
            for (a<T> aVar : this.b) {
                aVar.e = null;
            }
        }

        public abstract void c();

        @Override // defpackage.vof
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            a();
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public abstract void onComplete();

        public abstract void onError(Throwable e);

        public abstract void onNext(a<T> inner, T value);

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.d, n);
                c();
            }
        }
    }

    public static final class d<T> extends c<T> {
        private static final long serialVersionUID = -5737965195918321883L;

        public d(oof<? super T> actual, int n, int prefetch) {
            super(actual, n, prefetch);
        }

        @Override // uxb.c
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            d();
        }

        public void d() {
            boolean z;
            T tPoll;
            a<T>[] aVarArr = this.b;
            int length = aVarArr.length;
            oof<? super T> oofVar = this.a;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.e) {
                        b();
                        return;
                    }
                    boolean z2 = this.f.get() == 0;
                    boolean z3 = true;
                    for (a<T> aVar : aVarArr) {
                        ywe<T> yweVar = aVar.e;
                        if (yweVar != null && (tPoll = yweVar.poll()) != null) {
                            oofVar.onNext(tPoll);
                            aVar.requestOne();
                            j2++;
                            if (j2 == j) {
                                break;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (!z2 || !z3) {
                        if (z3) {
                            break;
                        }
                    } else {
                        this.c.tryTerminateConsumer(oofVar);
                        return;
                    }
                }
                if (j2 == j) {
                    if (this.e) {
                        b();
                        return;
                    }
                    boolean z4 = this.f.get() == 0;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = true;
                            break;
                        }
                        ywe<T> yweVar2 = aVarArr[i].e;
                        if (yweVar2 != null && !yweVar2.isEmpty()) {
                            z = false;
                            break;
                        }
                        i++;
                    }
                    if (z4 && z) {
                        this.c.tryTerminateConsumer(oofVar);
                        return;
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.d, j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // uxb.c
        public void onComplete() {
            this.f.decrementAndGet();
            c();
        }

        @Override // uxb.c
        public void onError(Throwable e) {
            if (this.c.tryAddThrowableOrReport(e)) {
                this.f.decrementAndGet();
                c();
            }
        }

        @Override // uxb.c
        public void onNext(a<T> inner, T value) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.d.get() != 0) {
                    this.a.onNext(value);
                    if (this.d.get() != Long.MAX_VALUE) {
                        this.d.decrementAndGet();
                    }
                    inner.request(1L);
                } else if (!inner.a().offer(value)) {
                    inner.cancel();
                    this.c.tryAddThrowableOrReport(new qfa("Queue full?!"));
                    this.f.decrementAndGet();
                    d();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                if (!inner.a().offer(value)) {
                    inner.cancel();
                    this.c.tryAddThrowableOrReport(new qfa("Queue full?!"));
                    this.f.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            d();
        }
    }

    public uxb(lxb<? extends T> source, int prefetch, boolean delayErrors) {
        this.b = source;
        this.c = prefetch;
        this.d = delayErrors;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        c dVar = this.d ? new d(s, this.b.parallelism(), this.c) : new b(s, this.b.parallelism(), this.c);
        s.onSubscribe(dVar);
        this.b.subscribe(dVar.b);
    }
}
