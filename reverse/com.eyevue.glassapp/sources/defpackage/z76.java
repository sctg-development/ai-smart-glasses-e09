package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class z76<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final boolean e;

    public static final class a<T, R> extends AtomicReference<vof> implements u76<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        public final b<T, R> a;
        public final long b;
        public final int c;
        public volatile exe<R> d;
        public volatile boolean e;
        public int f;

        public a(b<T, R> parent, long index, int bufferSize) {
            this.a = parent;
            this.b = index;
            this.c = bufferSize;
        }

        public void cancel() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() throws Throwable {
            b<T, R> bVar = this.a;
            if (this.b == bVar.L) {
                this.e = true;
                bVar.b();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) throws Throwable {
            b<T, R> bVar = this.a;
            if (this.b != bVar.L || !bVar.f.tryAddThrowable(t)) {
                dxd.onError(t);
                return;
            }
            if (!bVar.d) {
                bVar.C.cancel();
                bVar.e = true;
            }
            this.e = true;
            bVar.b();
        }

        @Override // defpackage.oof
        public void onNext(R t) throws Throwable {
            b<T, R> bVar = this.a;
            if (this.b == bVar.L) {
                if (this.f != 0 || this.d.offer(t)) {
                    bVar.b();
                } else {
                    onError(new qfa("Queue full?!"));
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) throws Throwable {
            if (bpf.setOnce(this, s)) {
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.f = iRequestFusion;
                        this.d = r5dVar;
                        this.e = true;
                        this.a.b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f = iRequestFusion;
                        this.d = r5dVar;
                        s.request(this.c);
                        return;
                    }
                }
                this.d = new rcf(this.c);
                s.request(this.c);
            }
        }

        public void request(long n) {
            if (this.f != 1) {
                get().request(n);
            }
        }
    }

    public static final class b<T, R> extends AtomicInteger implements u76<T>, vof {
        public static final a<Object, Object> M;
        private static final long serialVersionUID = -3491074160481096299L;
        public vof C;
        public volatile long L;
        public final oof<? super R> a;
        public final im6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final boolean d;
        public volatile boolean e;
        public volatile boolean m;
        public final AtomicReference<a<T, R>> F = new AtomicReference<>();
        public final AtomicLong H = new AtomicLong();
        public final mb0 f = new mb0();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            M = aVar;
            aVar.cancel();
        }

        public b(oof<? super R> actual, im6<? super T, ? extends p1d<? extends R>> mapper, int bufferSize, boolean delayErrors) {
            this.a = actual;
            this.b = mapper;
            this.c = bufferSize;
            this.d = delayErrors;
        }

        public void a() {
            AtomicReference<a<T, R>> atomicReference = this.F;
            a<Object, Object> aVar = M;
            a<T, R> andSet = atomicReference.getAndSet((a<T, R>) aVar);
            if (andSet == aVar || andSet == null) {
                return;
            }
            andSet.cancel();
        }

        /* JADX WARN: Code duplicated, block: B:106:0x011d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:112:0x000c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x0110  */
        public void b() throws Throwable {
            boolean z;
            Object objPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            int iAddAndGet = 1;
            while (!this.m) {
                if (this.e) {
                    if (this.d) {
                        if (this.F.get() == null) {
                            this.f.tryTerminateConsumer(oofVar);
                            return;
                        }
                    } else if (this.f.get() != null) {
                        a();
                        this.f.tryTerminateConsumer(oofVar);
                        return;
                    } else if (this.F.get() == null) {
                        oofVar.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = this.F.get();
                exe<R> exeVar = aVar != null ? aVar.d : null;
                if (exeVar != null) {
                    long j = this.H.get();
                    long j2 = 0;
                    while (true) {
                        if (j2 != j) {
                            if (this.m) {
                                return;
                            }
                            boolean z2 = aVar.e;
                            try {
                                objPoll = exeVar.poll();
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                aVar.cancel();
                                this.f.tryAddThrowableOrReport(th);
                                objPoll = null;
                                z2 = true;
                            }
                            boolean z3 = objPoll == null;
                            if (aVar == this.F.get()) {
                                if (z2) {
                                    if (this.d) {
                                        if (z3) {
                                            fra.a(this.F, aVar, null);
                                        }
                                    } else if (this.f.get() != null) {
                                        this.f.tryTerminateConsumer(oofVar);
                                        return;
                                    } else if (z3) {
                                        fra.a(this.F, aVar, null);
                                    }
                                }
                                if (!z3) {
                                    oofVar.onNext(objPoll);
                                    j2++;
                                }
                            }
                            z = true;
                            if (j2 != j && aVar.e) {
                                if (this.d) {
                                    if (exeVar.isEmpty()) {
                                        fra.a(this.F, aVar, null);
                                    }
                                } else if (this.f.get() != null) {
                                    a();
                                    this.f.tryTerminateConsumer(oofVar);
                                    return;
                                } else if (exeVar.isEmpty()) {
                                    fra.a(this.F, aVar, null);
                                }
                            }
                            if (j2 != 0 && !this.m) {
                                if (j != Long.MAX_VALUE) {
                                    this.H.addAndGet(-j2);
                                }
                                aVar.request(j2);
                            }
                            if (z) {
                                continue;
                            }
                        }
                        z = false;
                        if (j2 != j) {
                        }
                        if (j2 != 0) {
                            if (j != Long.MAX_VALUE) {
                                this.H.addAndGet(-j2);
                            }
                            aVar.request(j2);
                        }
                        if (z) {
                            continue;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.C.cancel();
            a();
            this.f.tryTerminateAndReport();
        }

        @Override // defpackage.oof
        public void onComplete() throws Throwable {
            if (this.e) {
                return;
            }
            this.e = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) throws Throwable {
            if (this.e || !this.f.tryAddThrowable(t)) {
                dxd.onError(t);
                return;
            }
            if (!this.d) {
                a();
            }
            this.e = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) throws Throwable {
            a<T, R> aVar;
            if (this.e) {
                return;
            }
            long j = this.L + 1;
            this.L = j;
            a<T, R> aVar2 = this.F.get();
            if (aVar2 != null) {
                aVar2.cancel();
            }
            try {
                p1d<? extends R> p1dVarApply = this.b.apply(t);
                Objects.requireNonNull(p1dVarApply, "The publisher returned is null");
                p1d<? extends R> p1dVar = p1dVarApply;
                a aVar3 = new a(this, j, this.c);
                do {
                    aVar = this.F.get();
                    if (aVar == M) {
                        return;
                    }
                } while (!fra.a(this.F, aVar, aVar3));
                p1dVar.subscribe(aVar3);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.C.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.C, s)) {
                this.C = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) throws Throwable {
            if (bpf.validate(n)) {
                wm0.add(this.H, n);
                if (this.L == 0) {
                    this.C.request(Long.MAX_VALUE);
                } else {
                    b();
                }
            }
        }
    }

    public z76(vw5<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, int bufferSize, boolean delayErrors) {
        super(source);
        this.c = mapper;
        this.d = bufferSize;
        this.e = delayErrors;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        if (p66.tryScalarXMapSubscribe(this.b, s, this.c)) {
            return;
        }
        this.b.subscribe((u76) new b(s, this.c, this.d, this.e));
    }
}
