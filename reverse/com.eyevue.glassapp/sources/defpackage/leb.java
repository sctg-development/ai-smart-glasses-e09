package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class leb<T, R> extends w3<T, R> {
    public final im6<? super T, ? extends deb<? extends R>> b;
    public final int c;
    public final boolean d;

    public static final class a<T, R> extends AtomicReference<o84> implements wgb<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        public final b<T, R> a;
        public final long b;
        public final int c;
        public volatile exe<R> d;
        public volatile boolean e;

        public a(b<T, R> parent, long index, int bufferSize) {
            this.a = parent;
            this.b = index;
            this.c = bufferSize;
        }

        public void cancel() {
            c94.dispose(this);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.b == this.a.H) {
                this.e = true;
                this.a.b();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.c(this, t);
        }

        @Override // defpackage.wgb
        public void onNext(R t) {
            if (this.b == this.a.H) {
                if (t != null) {
                    this.d.offer(t);
                }
                this.a.b();
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.d = j4dVar;
                        this.e = true;
                        this.a.b();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.d = j4dVar;
                        return;
                    }
                }
                this.d = new tcf(this.c);
            }
        }
    }

    public static final class b<T, R> extends AtomicInteger implements wgb<T>, o84 {
        public static final a<Object, Object> L;
        private static final long serialVersionUID = -3491074160481096299L;
        public o84 C;
        public volatile long H;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends deb<? extends R>> b;
        public final int c;
        public final boolean d;
        public volatile boolean f;
        public volatile boolean m;
        public final AtomicReference<a<T, R>> F = new AtomicReference<>();
        public final mb0 e = new mb0();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            L = aVar;
            aVar.cancel();
        }

        public b(wgb<? super R> actual, im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize, boolean delayErrors) {
            this.a = actual;
            this.b = mapper;
            this.c = bufferSize;
            this.d = delayErrors;
        }

        public void a() {
            a<T, R> andSet = this.F.getAndSet((a<T, R>) L);
            if (andSet != null) {
                andSet.cancel();
            }
        }

        /* JADX WARN: Code duplicated, block: B:77:0x00b7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x000f A[SYNTHETIC] */
        public void b() {
            exe<R> exeVar;
            a06 a06VarPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            wgb<? super R> wgbVar = this.a;
            AtomicReference<a<T, R>> atomicReference = this.F;
            boolean z = this.d;
            int iAddAndGet = 1;
            while (!this.m) {
                if (this.f) {
                    boolean z2 = atomicReference.get() == null;
                    if (z) {
                        if (z2) {
                            Throwable th = this.e.get();
                            if (th != null) {
                                wgbVar.onError(th);
                                return;
                            } else {
                                wgbVar.onComplete();
                                return;
                            }
                        }
                    } else if (this.e.get() != null) {
                        this.e.tryTerminateConsumer(wgbVar);
                        return;
                    } else if (z2) {
                        wgbVar.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (exeVar = aVar.d) != null) {
                    boolean z3 = false;
                    while (!this.m) {
                        if (aVar == atomicReference.get()) {
                            if (!z && this.e.get() != null) {
                                this.e.tryTerminateConsumer(wgbVar);
                                return;
                            }
                            boolean z4 = aVar.e;
                            try {
                                a06VarPoll = exeVar.poll();
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                this.e.tryAddThrowableOrReport(th2);
                                fra.a(atomicReference, aVar, null);
                                if (z) {
                                    aVar.cancel();
                                } else {
                                    a();
                                    this.C.dispose();
                                    this.f = true;
                                }
                                z3 = true;
                                a06VarPoll = null;
                            }
                            boolean z5 = a06VarPoll == null;
                            if (z4 && z5) {
                                fra.a(atomicReference, aVar, null);
                            } else if (!z5) {
                                wgbVar.onNext(a06VarPoll);
                            }
                            if (z3) {
                                continue;
                            }
                        }
                        z3 = true;
                        if (z3) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void c(a<T, R> inner, Throwable ex) {
            if (inner.b != this.H || !this.e.tryAddThrowable(ex)) {
                dxd.onError(ex);
                return;
            }
            if (!this.d) {
                this.C.dispose();
                this.f = true;
            }
            inner.e = true;
            b();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.C.dispose();
            a();
            this.e.tryTerminateAndReport();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            b();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.f || !this.e.tryAddThrowable(t)) {
                dxd.onError(t);
                return;
            }
            if (!this.d) {
                a();
            }
            this.f = true;
            b();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            a<T, R> aVar;
            long j = this.H + 1;
            this.H = j;
            a<T, R> aVar2 = this.F.get();
            if (aVar2 != null) {
                aVar2.cancel();
            }
            try {
                deb<? extends R> debVarApply = this.b.apply(t);
                Objects.requireNonNull(debVarApply, "The ObservableSource returned is null");
                deb<? extends R> debVar = debVarApply;
                a aVar3 = new a(this, j, this.c);
                do {
                    aVar = this.F.get();
                    if (aVar == L) {
                        return;
                    }
                } while (!fra.a(this.F, aVar, aVar3));
                debVar.subscribe(aVar3);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.C.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.C, d)) {
                this.C = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public leb(deb<T> source, im6<? super T, ? extends deb<? extends R>> mapper, int bufferSize, boolean delayErrors) {
        super(source);
        this.b = mapper;
        this.c = bufferSize;
        this.d = delayErrors;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> t) {
        if (cdb.tryScalarXMapSubscribe(this.a, t, this.b)) {
            return;
        }
        this.a.subscribe(new b(t, this.b, this.c, this.d));
    }
}
