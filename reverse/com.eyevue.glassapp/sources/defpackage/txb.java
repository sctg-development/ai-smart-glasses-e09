package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class txb<T> extends ww5<T> {
    public final mxb<? extends T> b;
    public final int c;
    public final boolean d;

    public static final class a<T> extends AtomicReference<vof> implements v76<T> {
        private static final long serialVersionUID = 8410034718427740355L;
        public final c<T> a;
        public final int b;
        public final int c;
        public long d;
        public volatile zwe<T> e;

        public a(c<T> cVar, int i) {
            this.a = cVar;
            this.b = i;
            this.c = i - (i >> 2);
        }

        public zwe<T> a() {
            zwe<T> zweVar = this.e;
            if (zweVar != null) {
                return zweVar;
            }
            scf scfVar = new scf(this.b);
            this.e = scfVar;
            return scfVar;
        }

        public boolean cancel() {
            return cpf.cancel(this);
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
            this.a.onNext(this, t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, this.b);
        }

        public void request(long j) {
            long j2 = this.d + j;
            if (j2 < this.c) {
                this.d = j2;
            } else {
                this.d = 0L;
                get().request(j2);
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

        public b(oof<? super T> oofVar, int i, int i2) {
            super(oofVar, i, i2);
        }

        @Override // txb.c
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
            int i = 1;
            while (true) {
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
                        zwe<T> zweVar = aVar.e;
                        if (zweVar != null && (tPoll = zweVar.poll()) != null) {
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
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                            break;
                        }
                        zwe<T> zweVar2 = aVarArr[i2].e;
                        if (zweVar2 != null && !zweVar2.isEmpty()) {
                            z = false;
                            break;
                        }
                        i2++;
                    }
                    if (z4 && z) {
                        oofVar.onComplete();
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.d.addAndGet(-j2);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i && (iAddAndGet = addAndGet(-i)) == 0) {
                    return;
                } else {
                    i = iAddAndGet;
                }
            }
        }

        @Override // txb.c
        public void onComplete() {
            this.f.decrementAndGet();
            c();
        }

        @Override // txb.c
        public void onError(Throwable th) {
            if (this.c.compareAndSet(null, th)) {
                a();
                c();
            } else if (th != this.c.get()) {
                exd.onError(th);
            }
        }

        @Override // txb.c
        public void onNext(a<T> aVar, T t) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.d.get() != 0) {
                    this.a.onNext(t);
                    if (this.d.get() != Long.MAX_VALUE) {
                        this.d.decrementAndGet();
                    }
                    aVar.request(1L);
                } else if (!aVar.a().offer(t)) {
                    a();
                    rfa rfaVar = new rfa("Queue full?!");
                    if (this.c.compareAndSet(null, rfaVar)) {
                        this.a.onError(rfaVar);
                        return;
                    } else {
                        exd.onError(rfaVar);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!aVar.a().offer(t)) {
                a();
                onError(new rfa("Queue full?!"));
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
        public final nb0 c = new nb0();
        public final AtomicLong d = new AtomicLong();
        public final AtomicInteger f = new AtomicInteger();

        public c(oof<? super T> oofVar, int i, int i2) {
            this.a = oofVar;
            a<T>[] aVarArr = new a[i];
            for (int i3 = 0; i3 < i; i3++) {
                aVarArr[i3] = new a<>(this, i2);
            }
            this.b = aVarArr;
            this.f.lazySet(i);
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

        public abstract void onError(Throwable th);

        public abstract void onNext(a<T> aVar, T t);

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.d, j);
                c();
            }
        }
    }

    public static final class d<T> extends c<T> {
        private static final long serialVersionUID = -5737965195918321883L;

        public d(oof<? super T> oofVar, int i, int i2) {
            super(oofVar, i, i2);
        }

        @Override // txb.c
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
            int i = 1;
            while (true) {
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
                        zwe<T> zweVar = aVar.e;
                        if (zweVar != null && (tPoll = zweVar.poll()) != null) {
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
                    if (z2 && z3) {
                        if (this.c.get() != null) {
                            oofVar.onError(this.c.terminate());
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                    if (z3) {
                        break;
                    }
                }
                if (j2 == j) {
                    if (this.e) {
                        b();
                        return;
                    }
                    boolean z4 = this.f.get() == 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                            break;
                        }
                        zwe<T> zweVar2 = aVarArr[i2].e;
                        if (zweVar2 != null && !zweVar2.isEmpty()) {
                            z = false;
                            break;
                        }
                        i2++;
                    }
                    if (z4 && z) {
                        if (this.c.get() != null) {
                            oofVar.onError(this.c.terminate());
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.d.addAndGet(-j2);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i && (iAddAndGet = addAndGet(-i)) == 0) {
                    return;
                } else {
                    i = iAddAndGet;
                }
            }
        }

        @Override // txb.c
        public void onComplete() {
            this.f.decrementAndGet();
            c();
        }

        @Override // txb.c
        public void onError(Throwable th) {
            this.c.addThrowable(th);
            this.f.decrementAndGet();
            c();
        }

        @Override // txb.c
        public void onNext(a<T> aVar, T t) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.d.get() != 0) {
                    this.a.onNext(t);
                    if (this.d.get() != Long.MAX_VALUE) {
                        this.d.decrementAndGet();
                    }
                    aVar.request(1L);
                } else if (!aVar.a().offer(t)) {
                    aVar.cancel();
                    this.c.addThrowable(new rfa("Queue full?!"));
                    this.f.decrementAndGet();
                    d();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                if (!aVar.a().offer(t) && aVar.cancel()) {
                    this.c.addThrowable(new rfa("Queue full?!"));
                    this.f.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            d();
        }
    }

    public txb(mxb<? extends T> mxbVar, int i, boolean z) {
        this.b = mxbVar;
        this.c = i;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        c dVar = this.d ? new d(oofVar, this.b.parallelism(), this.c) : new b(oofVar, this.b.parallelism(), this.c);
        oofVar.onSubscribe(dVar);
        this.b.subscribe(dVar.b);
    }
}
