package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class ly5<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final int e;
    public final yw4 f;

    public static final class a<T, R> extends AtomicInteger implements u76<T>, vof, qq7<R> {
        private static final long serialVersionUID = -4255299542215038287L;
        public final tcf<oq7<R>> C;
        public vof F;
        public volatile boolean H;
        public volatile boolean L;
        public volatile oq7<R> M;
        public final oof<? super R> a;
        public final im6<? super T, ? extends p1d<? extends R>> b;
        public final int c;
        public final int d;
        public final yw4 e;
        public final mb0 f = new mb0();
        public final AtomicLong m = new AtomicLong();

        public a(oof<? super R> actual, im6<? super T, ? extends p1d<? extends R>> mapper, int maxConcurrency, int prefetch, yw4 errorMode) {
            this.a = actual;
            this.b = mapper;
            this.c = maxConcurrency;
            this.d = prefetch;
            this.e = errorMode;
            this.C = new tcf<>(Math.min(prefetch, maxConcurrency));
        }

        public void a() {
            oq7<R> oq7Var = this.M;
            this.M = null;
            if (oq7Var != null) {
                oq7Var.cancel();
            }
            while (true) {
                oq7<R> oq7VarPoll = this.C.poll();
                if (oq7VarPoll == null) {
                    return;
                } else {
                    oq7VarPoll.cancel();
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
            this.f.tryTerminateAndReport();
            b();
        }

        @Override // defpackage.qq7
        public void drain() {
            int i;
            boolean z;
            long j;
            long j2;
            exe<R> exeVarQueue;
            if (getAndIncrement() != 0) {
                return;
            }
            oq7<R> oq7VarPoll = this.M;
            oof<? super R> oofVar = this.a;
            yw4 yw4Var = this.e;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.m.get();
                if (oq7VarPoll != null) {
                    oq7VarPoll = oq7VarPoll;
                } else {
                    if (yw4Var != yw4.END && this.f.get() != null) {
                        a();
                        this.f.tryTerminateConsumer(this.a);
                        return;
                    }
                    boolean z2 = this.L;
                    oq7VarPoll = this.C.poll();
                    if (z2 && oq7VarPoll == null) {
                        this.f.tryTerminateConsumer(this.a);
                        return;
                    } else if (oq7VarPoll != null) {
                        this.M = oq7VarPoll;
                    }
                }
                if (oq7VarPoll == null || (exeVarQueue = oq7VarPoll.queue()) == null) {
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
                            if (yw4Var == yw4.IMMEDIATE && this.f.get() != null) {
                                this.M = null;
                                oq7VarPoll.cancel();
                                a();
                                this.f.tryTerminateConsumer(this.a);
                                return;
                            }
                            boolean zIsDone = oq7VarPoll.isDone();
                            try {
                                R rPoll = exeVarQueue.poll();
                                boolean z3 = rPoll == null;
                                if (zIsDone && z3) {
                                    this.M = null;
                                    this.F.request(1L);
                                    oq7VarPoll = null;
                                    z = true;
                                    break;
                                }
                                if (!z3) {
                                    oofVar.onNext(rPoll);
                                    j2++;
                                    oq7VarPoll.request(1L);
                                    iAddAndGet = i;
                                }
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                this.M = null;
                                oq7VarPoll.cancel();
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
                        if (yw4Var == yw4.IMMEDIATE && this.f.get() != null) {
                            this.M = null;
                            oq7VarPoll.cancel();
                            a();
                            this.f.tryTerminateConsumer(this.a);
                            return;
                        }
                        boolean zIsDone2 = oq7VarPoll.isDone();
                        boolean zIsEmpty = exeVarQueue.isEmpty();
                        if (zIsDone2 && zIsEmpty) {
                            this.M = null;
                            this.F.request(1L);
                            oq7VarPoll = null;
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

        @Override // defpackage.qq7
        public void innerComplete(oq7<R> inner) {
            inner.setDone();
            drain();
        }

        @Override // defpackage.qq7
        public void innerError(oq7<R> inner, Throwable e) {
            if (this.f.tryAddThrowableOrReport(e)) {
                inner.setDone();
                if (this.e != yw4.END) {
                    this.F.cancel();
                }
                drain();
            }
        }

        @Override // defpackage.qq7
        public void innerNext(oq7<R> inner, R value) {
            if (inner.queue().offer(value)) {
                drain();
            } else {
                inner.cancel();
                innerError(inner, new qfa());
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.L = true;
            drain();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.f.tryAddThrowableOrReport(t)) {
                this.L = true;
                drain();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                p1d<? extends R> p1dVarApply = this.b.apply(t);
                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                p1d<? extends R> p1dVar = p1dVarApply;
                oq7<R> oq7Var = new oq7<>(this, this.d);
                if (this.H) {
                    return;
                }
                this.C.offer(oq7Var);
                p1dVar.subscribe(oq7Var);
                if (this.H) {
                    oq7Var.cancel();
                    b();
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.F.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.F, s)) {
                this.F = s;
                this.a.onSubscribe(this);
                int i = this.c;
                s.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.m, n);
                drain();
            }
        }
    }

    public ly5(vw5<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, int maxConcurrency, int prefetch, yw4 errorMode) {
        super(source);
        this.c = mapper;
        this.d = maxConcurrency;
        this.e = prefetch;
        this.f = errorMode;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e, this.f));
    }
}
