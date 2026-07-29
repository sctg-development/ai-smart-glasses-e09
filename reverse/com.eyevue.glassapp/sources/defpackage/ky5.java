package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class ky5<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final int e;
    public final zw4 f;

    public static final class a<T, R> extends AtomicInteger implements v76<T>, vof, rq7<R> {
        private static final long serialVersionUID = -4255299542215038287L;
        public final ucf<pq7<R>> C;
        public vof F;
        public volatile boolean H;
        public volatile boolean L;
        public volatile pq7<R> M;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final int d;
        public final zw4 e;
        public final nb0 f = new nb0();
        public final AtomicLong m = new AtomicLong();

        public a(oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, int i2, zw4 zw4Var) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = i;
            this.d = i2;
            this.e = zw4Var;
            this.C = new ucf<>(Math.min(i2, i));
        }

        public void a() {
            pq7<R> pq7Var = this.M;
            this.M = null;
            if (pq7Var != null) {
                pq7Var.cancel();
            }
            while (true) {
                pq7<R> pq7VarPoll = this.C.poll();
                if (pq7VarPoll == null) {
                    return;
                } else {
                    pq7VarPoll.cancel();
                }
            }
        }

        public void b() {
            if (getAndIncrement() == 0) {
                do {
                    a();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.F.cancel();
            b();
        }

        @Override // defpackage.rq7
        public void drain() {
            int i;
            boolean z;
            long j;
            long j2;
            fxe<R> fxeVarQueue;
            if (getAndIncrement() != 0) {
                return;
            }
            pq7<R> pq7VarPoll = this.M;
            oof<? super R> oofVar = this.a;
            zw4 zw4Var = this.e;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.m.get();
                if (pq7VarPoll != null) {
                    pq7VarPoll = pq7VarPoll;
                } else {
                    if (zw4Var != zw4.END && this.f.get() != null) {
                        a();
                        oofVar.onError(this.f.terminate());
                        return;
                    }
                    boolean z2 = this.L;
                    pq7VarPoll = this.C.poll();
                    if (z2 && pq7VarPoll == null) {
                        Throwable thTerminate = this.f.terminate();
                        if (thTerminate != null) {
                            oofVar.onError(thTerminate);
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                    if (pq7VarPoll != null) {
                        this.M = pq7VarPoll;
                    }
                }
                if (pq7VarPoll == null || (fxeVarQueue = pq7VarPoll.queue()) == null) {
                    i = iAddAndGet;
                    z = false;
                    j = 0;
                    j2 = 0;
                } else {
                    j2 = 0;
                    while (true) {
                        i = iAddAndGet;
                        if (j2 != j3) {
                            if (this.H) {
                                a();
                                return;
                            }
                            if (zw4Var == zw4.IMMEDIATE && this.f.get() != null) {
                                this.M = null;
                                pq7VarPoll.cancel();
                                a();
                                oofVar.onError(this.f.terminate());
                                return;
                            }
                            boolean zIsDone = pq7VarPoll.isDone();
                            try {
                                R rPoll = fxeVarQueue.poll();
                                boolean z3 = rPoll == null;
                                if (zIsDone && z3) {
                                    this.M = null;
                                    this.F.request(1L);
                                    pq7VarPoll = null;
                                    z = true;
                                    break;
                                }
                                if (!z3) {
                                    oofVar.onNext(rPoll);
                                    j2++;
                                    pq7VarPoll.requestOne();
                                    iAddAndGet = i;
                                }
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                this.M = null;
                                pq7VarPoll.cancel();
                                a();
                                oofVar.onError(th);
                                return;
                            }
                        }
                        z = false;
                        break;
                    }
                    if (j2 == j3) {
                        if (this.H) {
                            a();
                            return;
                        }
                        if (zw4Var == zw4.IMMEDIATE && this.f.get() != null) {
                            this.M = null;
                            pq7VarPoll.cancel();
                            a();
                            oofVar.onError(this.f.terminate());
                            return;
                        }
                        boolean zIsDone2 = pq7VarPoll.isDone();
                        boolean zIsEmpty = fxeVarQueue.isEmpty();
                        if (zIsDone2 && zIsEmpty) {
                            this.M = null;
                            this.F.request(1L);
                            pq7VarPoll = null;
                            z = true;
                        }
                    }
                    j = 0;
                }
                if (j2 != j && j3 != Long.MAX_VALUE) {
                    this.m.addAndGet(-j2);
                }
                if (z) {
                    iAddAndGet = i;
                } else {
                    iAddAndGet = addAndGet(-i);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.rq7
        public void innerComplete(pq7<R> pq7Var) {
            pq7Var.setDone();
            drain();
        }

        @Override // defpackage.rq7
        public void innerError(pq7<R> pq7Var, Throwable th) {
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            pq7Var.setDone();
            if (this.e != zw4.END) {
                this.F.cancel();
            }
            drain();
        }

        @Override // defpackage.rq7
        public void innerNext(pq7<R> pq7Var, R r) {
            if (pq7Var.queue().offer(r)) {
                drain();
            } else {
                pq7Var.cancel();
                innerError(pq7Var, new rfa());
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.L = true;
            drain();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.L = true;
                drain();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null Publisher");
                pq7<R> pq7Var = new pq7<>(this, this.d);
                if (this.H) {
                    return;
                }
                this.C.offer(pq7Var);
                p1dVar.subscribe(pq7Var);
                if (this.H) {
                    pq7Var.cancel();
                    b();
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.F.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.F, vofVar)) {
                this.F = vofVar;
                this.a.onSubscribe(this);
                int i = this.c;
                vofVar.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.m, j);
                drain();
            }
        }
    }

    public ky5(ww5<T> ww5Var, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, int i2, zw4 zw4Var) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = i;
        this.e = i2;
        this.f = zw4Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e, this.f));
    }
}
