package defpackage;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class r5b<T, R> extends w3<T, R> {
    public final im6<? super T, ? extends deb<? extends R>> b;
    public final yw4 c;
    public final int d;
    public final int e;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84, mq7<R> {
        private static final long serialVersionUID = 8080567949447303262L;
        public exe<T> C;
        public o84 F;
        public volatile boolean H;
        public int L;
        public volatile boolean M;
        public kq7<R> N;
        public int Q;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends deb<? extends R>> b;
        public final int c;
        public final int d;
        public final yw4 e;
        public final mb0 f = new mb0();
        public final ArrayDeque<kq7<R>> m = new ArrayDeque<>();

        public a(wgb<? super R> actual, im6<? super T, ? extends deb<? extends R>> mapper, int maxConcurrency, int prefetch, yw4 errorMode) {
            this.a = actual;
            this.b = mapper;
            this.c = maxConcurrency;
            this.d = prefetch;
            this.e = errorMode;
        }

        public void a() {
            kq7<R> kq7Var = this.N;
            if (kq7Var != null) {
                kq7Var.dispose();
            }
            while (true) {
                kq7<R> kq7VarPoll = this.m.poll();
                if (kq7VarPoll == null) {
                    return;
                } else {
                    kq7VarPoll.dispose();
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

        @Override // defpackage.o84
        public void dispose() {
            if (this.M) {
                return;
            }
            this.M = true;
            this.F.dispose();
            this.f.tryTerminateAndReport();
            b();
        }

        @Override // defpackage.mq7
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            exe<T> exeVar = this.C;
            ArrayDeque<kq7<R>> arrayDeque = this.m;
            wgb<? super R> wgbVar = this.a;
            yw4 yw4Var = this.e;
            int iAddAndGet = 1;
            while (true) {
                int i = this.Q;
                while (i != this.c) {
                    if (this.M) {
                        exeVar.clear();
                        a();
                        return;
                    }
                    if (yw4Var == yw4.IMMEDIATE && this.f.get() != null) {
                        exeVar.clear();
                        a();
                        this.f.tryTerminateConsumer(this.a);
                        return;
                    }
                    try {
                        T tPoll = exeVar.poll();
                        if (tPoll == null) {
                            break;
                        }
                        deb<? extends R> debVarApply = this.b.apply(tPoll);
                        Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                        deb<? extends R> debVar = debVarApply;
                        kq7<R> kq7Var = new kq7<>(this, this.d);
                        arrayDeque.offer(kq7Var);
                        debVar.subscribe(kq7Var);
                        i++;
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.F.dispose();
                        exeVar.clear();
                        a();
                        this.f.tryAddThrowableOrReport(th);
                        this.f.tryTerminateConsumer(this.a);
                        return;
                    }
                }
                this.Q = i;
                if (this.M) {
                    exeVar.clear();
                    a();
                    return;
                }
                if (yw4Var == yw4.IMMEDIATE && this.f.get() != null) {
                    exeVar.clear();
                    a();
                    this.f.tryTerminateConsumer(this.a);
                    return;
                }
                kq7<R> kq7Var2 = this.N;
                if (kq7Var2 == null) {
                    if (yw4Var == yw4.BOUNDARY && this.f.get() != null) {
                        exeVar.clear();
                        a();
                        this.f.tryTerminateConsumer(wgbVar);
                        return;
                    }
                    boolean z = this.H;
                    kq7<R> kq7VarPoll = arrayDeque.poll();
                    boolean z2 = kq7VarPoll == null;
                    if (z && z2) {
                        if (this.f.get() == null) {
                            wgbVar.onComplete();
                            return;
                        }
                        exeVar.clear();
                        a();
                        this.f.tryTerminateConsumer(wgbVar);
                        return;
                    }
                    if (!z2) {
                        this.N = kq7VarPoll;
                    }
                    kq7Var2 = kq7VarPoll;
                }
                if (kq7Var2 != null) {
                    exe<R> exeVarQueue = kq7Var2.queue();
                    while (true) {
                        if (this.M) {
                            exeVar.clear();
                            a();
                            return;
                        }
                        boolean zIsDone = kq7Var2.isDone();
                        if (yw4Var == yw4.IMMEDIATE && this.f.get() != null) {
                            exeVar.clear();
                            a();
                            this.f.tryTerminateConsumer(wgbVar);
                            return;
                        }
                        try {
                            R rPoll = exeVarQueue.poll();
                            boolean z3 = rPoll == null;
                            if (zIsDone && z3) {
                                this.N = null;
                                this.Q--;
                            } else if (!z3) {
                                wgbVar.onNext(rPoll);
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            this.f.tryAddThrowableOrReport(th2);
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

        @Override // defpackage.mq7
        public void innerComplete(kq7<R> inner) {
            inner.setDone();
            drain();
        }

        @Override // defpackage.mq7
        public void innerError(kq7<R> inner, Throwable e) {
            if (this.f.tryAddThrowableOrReport(e)) {
                if (this.e == yw4.IMMEDIATE) {
                    this.F.dispose();
                }
                inner.setDone();
                drain();
            }
        }

        @Override // defpackage.mq7
        public void innerNext(kq7<R> inner, R value) {
            inner.queue().offer(value);
            drain();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.M;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.H = true;
            drain();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.f.tryAddThrowableOrReport(e)) {
                this.H = true;
                drain();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            if (this.L == 0) {
                this.C.offer(value);
            }
            drain();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.F, d)) {
                this.F = d;
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.L = iRequestFusion;
                        this.C = j4dVar;
                        this.H = true;
                        this.a.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = iRequestFusion;
                        this.C = j4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.C = new tcf(this.d);
                this.a.onSubscribe(this);
            }
        }
    }

    public r5b(deb<T> source, im6<? super T, ? extends deb<? extends R>> mapper, yw4 errorMode, int maxConcurrency, int prefetch) {
        super(source);
        this.b = mapper;
        this.c = errorMode;
        this.d = maxConcurrency;
        this.e = prefetch;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        this.a.subscribe(new a(observer, this.b, this.d, this.e, this.c));
    }
}
