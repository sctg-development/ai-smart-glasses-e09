package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class y76<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final boolean e;

    public static final class a<T, R> extends AtomicReference<vof> implements v76<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        public final b<T, R> a;
        public final long b;
        public final int c;
        public volatile fxe<R> d;
        public volatile boolean e;
        public int f;

        public a(b<T, R> bVar, long j, int i) {
            this.a = bVar;
            this.b = j;
            this.c = i;
        }

        public void cancel() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            b<T, R> bVar = this.a;
            if (this.b == bVar.L) {
                this.e = true;
                bVar.b();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            b<T, R> bVar = this.a;
            if (this.b != bVar.L || !bVar.f.addThrowable(th)) {
                exd.onError(th);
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
        public void onNext(R r) {
            b<T, R> bVar = this.a;
            if (this.b == bVar.L) {
                if (this.f != 0 || this.d.offer(r)) {
                    bVar.b();
                } else {
                    onError(new rfa("Queue full?!"));
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this, vofVar)) {
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.f = iRequestFusion;
                        this.d = s5dVar;
                        this.e = true;
                        this.a.b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f = iRequestFusion;
                        this.d = s5dVar;
                        vofVar.request(this.c);
                        return;
                    }
                }
                this.d = new scf(this.c);
                vofVar.request(this.c);
            }
        }

        public void request(long j) {
            if (this.f != 1) {
                get().request(j);
            }
        }
    }

    public static final class b<T, R> extends AtomicInteger implements v76<T>, vof {
        public static final a<Object, Object> M;
        private static final long serialVersionUID = -3491074160481096299L;
        public vof C;
        public volatile long L;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final boolean d;
        public volatile boolean e;
        public volatile boolean m;
        public final AtomicReference<a<T, R>> F = new AtomicReference<>();
        public final AtomicLong H = new AtomicLong();
        public final nb0 f = new nb0();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            M = aVar;
            aVar.cancel();
        }

        public b(oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, boolean z) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = i;
            this.d = z;
        }

        public void a() {
            a<T, R> andSet;
            a<T, R> aVar = this.F.get();
            a<Object, Object> aVar2 = M;
            if (aVar == aVar2 || (andSet = this.F.getAndSet((a<T, R>) aVar2)) == aVar2 || andSet == null) {
                return;
            }
            andSet.cancel();
        }

        public void b() {
            boolean z;
            a06 a06VarPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            int iAddAndGet = 1;
            while (!this.m) {
                if (this.e) {
                    if (this.d) {
                        if (this.F.get() == null) {
                            if (this.f.get() != null) {
                                oofVar.onError(this.f.terminate());
                                return;
                            } else {
                                oofVar.onComplete();
                                return;
                            }
                        }
                    } else if (this.f.get() != null) {
                        a();
                        oofVar.onError(this.f.terminate());
                        return;
                    } else if (this.F.get() == null) {
                        oofVar.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = this.F.get();
                fxe<R> fxeVar = aVar != null ? aVar.d : null;
                if (fxeVar != null) {
                    if (aVar.e) {
                        if (this.d) {
                            if (fxeVar.isEmpty()) {
                                fra.a(this.F, aVar, null);
                            }
                        } else if (this.f.get() != null) {
                            a();
                            oofVar.onError(this.f.terminate());
                            return;
                        } else if (fxeVar.isEmpty()) {
                            fra.a(this.F, aVar, null);
                        }
                    }
                    long j = this.H.get();
                    long j2 = 0;
                    while (true) {
                        z = false;
                        if (j2 != j) {
                            if (!this.m) {
                                boolean z2 = aVar.e;
                                try {
                                    a06VarPoll = fxeVar.poll();
                                } catch (Throwable th) {
                                    ez4.throwIfFatal(th);
                                    aVar.cancel();
                                    this.f.addThrowable(th);
                                    a06VarPoll = null;
                                    z2 = true;
                                }
                                boolean z3 = a06VarPoll == null;
                                if (aVar == this.F.get()) {
                                    if (z2) {
                                        if (this.d) {
                                            if (z3) {
                                                fra.a(this.F, aVar, null);
                                            }
                                        } else if (this.f.get() != null) {
                                            oofVar.onError(this.f.terminate());
                                            return;
                                        } else if (z3) {
                                            fra.a(this.F, aVar, null);
                                        }
                                    }
                                    if (z3) {
                                        break;
                                    }
                                    oofVar.onNext(a06VarPoll);
                                    j2++;
                                }
                                z = true;
                                break;
                            }
                            return;
                        }
                        break;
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
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.e || !this.f.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.d) {
                a();
            }
            this.e = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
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
                p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(t), "The publisher returned is null");
                a aVar3 = new a(this, j, this.c);
                do {
                    aVar = this.F.get();
                    if (aVar == M) {
                        return;
                    }
                } while (!fra.a(this.F, aVar, aVar3));
                p1dVar.subscribe(aVar3);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.C.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.C, vofVar)) {
                this.C = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.H, j);
                if (this.L == 0) {
                    this.C.request(Long.MAX_VALUE);
                } else {
                    b();
                }
            }
        }
    }

    public y76(ww5<T> ww5Var, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, boolean z) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = i;
        this.e = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        if (o66.tryScalarXMapSubscribe(this.b, oofVar, this.c)) {
            return;
        }
        this.b.subscribe((v76) new b(oofVar, this.c, this.d, this.e));
    }
}
