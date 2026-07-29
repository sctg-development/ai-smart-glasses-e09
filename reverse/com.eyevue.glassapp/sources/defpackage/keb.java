package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class keb<T, R> extends x3<T, R> {
    public final fm6<? super T, ? extends eeb<? extends R>> b;
    public final int c;
    public final boolean d;

    public static final class a<T, R> extends AtomicReference<p84> implements vgb<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        public final b<T, R> a;
        public final long b;
        public final int c;
        public volatile fxe<R> d;
        public volatile boolean e;

        public a(b<T, R> bVar, long j, int i) {
            this.a = bVar;
            this.b = j;
            this.c = i;
        }

        public void cancel() {
            d94.dispose(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.b == this.a.H) {
                this.e = true;
                this.a.b();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.c(this, th);
        }

        @Override // defpackage.vgb
        public void onNext(R r) {
            if (this.b == this.a.H) {
                if (r != null) {
                    this.d.offer(r);
                }
                this.a.b();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                if (p84Var instanceof k4d) {
                    k4d k4dVar = (k4d) p84Var;
                    int iRequestFusion = k4dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.d = k4dVar;
                        this.e = true;
                        this.a.b();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.d = k4dVar;
                        return;
                    }
                }
                this.d = new ucf(this.c);
            }
        }
    }

    public static final class b<T, R> extends AtomicInteger implements vgb<T>, p84 {
        public static final a<Object, Object> L;
        private static final long serialVersionUID = -3491074160481096299L;
        public p84 C;
        public volatile long H;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends eeb<? extends R>> b;
        public final int c;
        public final boolean d;
        public volatile boolean f;
        public volatile boolean m;
        public final AtomicReference<a<T, R>> F = new AtomicReference<>();
        public final nb0 e = new nb0();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            L = aVar;
            aVar.cancel();
        }

        public b(vgb<? super R> vgbVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, int i, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = i;
            this.d = z;
        }

        public void a() {
            a<T, R> andSet;
            a<T, R> aVar = this.F.get();
            a<Object, Object> aVar2 = L;
            if (aVar == aVar2 || (andSet = this.F.getAndSet((a<T, R>) aVar2)) == aVar2 || andSet == null) {
                return;
            }
            andSet.cancel();
        }

        /* JADX WARN: Code duplicated, block: B:101:0x000f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x00e9 A[SYNTHETIC] */
        public void b() {
            fxe<R> fxeVar;
            a06 a06VarPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            vgb<? super R> vgbVar = this.a;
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
                                vgbVar.onError(th);
                                return;
                            } else {
                                vgbVar.onComplete();
                                return;
                            }
                        }
                    } else if (this.e.get() != null) {
                        vgbVar.onError(this.e.terminate());
                        return;
                    } else if (z2) {
                        vgbVar.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (fxeVar = aVar.d) != null) {
                    if (aVar.e) {
                        boolean zIsEmpty = fxeVar.isEmpty();
                        if (z) {
                            if (zIsEmpty) {
                                fra.a(atomicReference, aVar, null);
                            }
                        } else if (this.e.get() != null) {
                            vgbVar.onError(this.e.terminate());
                            return;
                        } else if (zIsEmpty) {
                            fra.a(atomicReference, aVar, null);
                        }
                    }
                    boolean z3 = false;
                    while (!this.m) {
                        if (aVar == atomicReference.get()) {
                            if (!z && this.e.get() != null) {
                                vgbVar.onError(this.e.terminate());
                                return;
                            }
                            boolean z4 = aVar.e;
                            try {
                                a06VarPoll = fxeVar.poll();
                            } catch (Throwable th2) {
                                ez4.throwIfFatal(th2);
                                this.e.addThrowable(th2);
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
                                vgbVar.onNext(a06VarPoll);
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

        public void c(a<T, R> aVar, Throwable th) {
            if (aVar.b != this.H || !this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.d) {
                this.C.dispose();
                this.f = true;
            }
            aVar.e = true;
            b();
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.C.dispose();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.f || !this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.d) {
                a();
            }
            this.f = true;
            b();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            a<T, R> aVar;
            long j = this.H + 1;
            this.H = j;
            a<T, R> aVar2 = this.F.get();
            if (aVar2 != null) {
                aVar2.cancel();
            }
            try {
                eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(t), "The ObservableSource returned is null");
                a aVar3 = new a(this, j, this.c);
                do {
                    aVar = this.F.get();
                    if (aVar == L) {
                        return;
                    }
                } while (!fra.a(this.F, aVar, aVar3));
                eebVar.subscribe(aVar3);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.C.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public keb(eeb<T> eebVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, int i, boolean z) {
        super(eebVar);
        this.b = fm6Var;
        this.c = i;
        this.d = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        if (bdb.tryScalarXMapSubscribe(this.a, vgbVar, this.b)) {
            return;
        }
        this.a.subscribe(new b(vgbVar, this.b, this.c, this.d));
    }
}
