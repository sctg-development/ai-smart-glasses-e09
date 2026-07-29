package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class q5b<T, R> extends x3<T, R> {
    public final fm6<? super T, ? extends eeb<? extends R>> b;
    public final zw4 c;
    public final int d;
    public final int e;

    public static final class a<T, R> extends AtomicInteger implements vgb<T>, p84, nq7<R> {
        private static final long serialVersionUID = 8080567949447303262L;
        public fxe<T> C;
        public p84 F;
        public volatile boolean H;
        public int L;
        public volatile boolean M;
        public lq7<R> N;
        public int Q;
        public final vgb<? super R> a;
        public final fm6<? super T, ? extends eeb<? extends R>> b;
        public final int c;
        public final int d;
        public final zw4 e;
        public final nb0 f = new nb0();
        public final ArrayDeque<lq7<R>> m = new ArrayDeque<>();

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, int i, int i2, zw4 zw4Var) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = i;
            this.d = i2;
            this.e = zw4Var;
        }

        public void a() {
            lq7<R> lq7Var = this.N;
            if (lq7Var != null) {
                lq7Var.dispose();
            }
            while (true) {
                lq7<R> lq7VarPoll = this.m.poll();
                if (lq7VarPoll == null) {
                    return;
                } else {
                    lq7VarPoll.dispose();
                }
            }
        }

        public void b() {
            if (getAndIncrement() == 0) {
                do {
                    this.C.clear();
                    a();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.M) {
                return;
            }
            this.M = true;
            this.F.dispose();
            b();
        }

        @Override // defpackage.nq7
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            fxe<T> fxeVar = this.C;
            ArrayDeque<lq7<R>> arrayDeque = this.m;
            vgb<? super R> vgbVar = this.a;
            zw4 zw4Var = this.e;
            int iAddAndGet = 1;
            while (true) {
                int i = this.Q;
                while (i != this.c) {
                    if (this.M) {
                        fxeVar.clear();
                        a();
                        return;
                    }
                    if (zw4Var == zw4.IMMEDIATE && this.f.get() != null) {
                        fxeVar.clear();
                        a();
                        vgbVar.onError(this.f.terminate());
                        return;
                    }
                    try {
                        T tPoll = fxeVar.poll();
                        if (tPoll == null) {
                            break;
                        }
                        eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null ObservableSource");
                        lq7<R> lq7Var = new lq7<>(this, this.d);
                        arrayDeque.offer(lq7Var);
                        eebVar.subscribe(lq7Var);
                        i++;
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.F.dispose();
                        fxeVar.clear();
                        a();
                        this.f.addThrowable(th);
                        vgbVar.onError(this.f.terminate());
                        return;
                    }
                }
                this.Q = i;
                if (this.M) {
                    fxeVar.clear();
                    a();
                    return;
                }
                if (zw4Var == zw4.IMMEDIATE && this.f.get() != null) {
                    fxeVar.clear();
                    a();
                    vgbVar.onError(this.f.terminate());
                    return;
                }
                lq7<R> lq7Var2 = this.N;
                if (lq7Var2 == null) {
                    if (zw4Var == zw4.BOUNDARY && this.f.get() != null) {
                        fxeVar.clear();
                        a();
                        vgbVar.onError(this.f.terminate());
                        return;
                    }
                    boolean z = this.H;
                    lq7<R> lq7VarPoll = arrayDeque.poll();
                    boolean z2 = lq7VarPoll == null;
                    if (z && z2) {
                        if (this.f.get() == null) {
                            vgbVar.onComplete();
                            return;
                        }
                        fxeVar.clear();
                        a();
                        vgbVar.onError(this.f.terminate());
                        return;
                    }
                    if (!z2) {
                        this.N = lq7VarPoll;
                    }
                    lq7Var2 = lq7VarPoll;
                }
                if (lq7Var2 != null) {
                    fxe<R> fxeVarQueue = lq7Var2.queue();
                    while (true) {
                        if (this.M) {
                            fxeVar.clear();
                            a();
                            return;
                        }
                        boolean zIsDone = lq7Var2.isDone();
                        if (zw4Var == zw4.IMMEDIATE && this.f.get() != null) {
                            fxeVar.clear();
                            a();
                            vgbVar.onError(this.f.terminate());
                            return;
                        }
                        try {
                            R rPoll = fxeVarQueue.poll();
                            boolean z3 = rPoll == null;
                            if (zIsDone && z3) {
                                this.N = null;
                                this.Q--;
                            } else if (!z3) {
                                vgbVar.onNext(rPoll);
                            }
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            this.f.addThrowable(th2);
                            this.N = null;
                            this.Q--;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.nq7
        public void innerComplete(lq7<R> lq7Var) {
            lq7Var.setDone();
            drain();
        }

        @Override // defpackage.nq7
        public void innerError(lq7<R> lq7Var, Throwable th) {
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.e == zw4.IMMEDIATE) {
                this.F.dispose();
            }
            lq7Var.setDone();
            drain();
        }

        @Override // defpackage.nq7
        public void innerNext(lq7<R> lq7Var, R r) {
            lq7Var.queue().offer(r);
            drain();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.M;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.H = true;
            drain();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.f.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.H = true;
                drain();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.L == 0) {
                this.C.offer(t);
            }
            drain();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.F, p84Var)) {
                this.F = p84Var;
                if (p84Var instanceof k4d) {
                    k4d k4dVar = (k4d) p84Var;
                    int iRequestFusion = k4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.L = iRequestFusion;
                        this.C = k4dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = iRequestFusion;
                        this.C = k4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.C = new ucf(this.d);
                this.a.onSubscribe(this);
            }
        }
    }

    public q5b(eeb<T> eebVar, fm6<? super T, ? extends eeb<? extends R>> fm6Var, zw4 zw4Var, int i, int i2) {
        super(eebVar);
        this.b = fm6Var;
        this.c = zw4Var;
        this.d = i;
        this.e = i2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.d, this.e, this.c));
    }
}
