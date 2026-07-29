package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class iyb<T> extends lxb<T> {
    public final lxb<? extends T> a;
    public final e6e b;
    public final int c;

    public static abstract class a<T> extends AtomicInteger implements u76<T>, vof, Runnable {
        private static final long serialVersionUID = 9222303586456402150L;
        public final AtomicLong C = new AtomicLong();
        public volatile boolean F;
        public int H;
        public final int a;
        public final int b;
        public final rcf<T> c;
        public final e6e.c d;
        public vof e;
        public volatile boolean f;
        public Throwable m;

        public a(int prefetch, rcf<T> queue, e6e.c worker) {
            this.a = prefetch;
            this.c = queue;
            this.b = prefetch - (prefetch >> 2);
            this.d = worker;
        }

        public final void a() {
            if (getAndIncrement() == 0) {
                this.d.schedule(this);
            }
        }

        @Override // defpackage.vof
        public final void cancel() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.e.cancel();
            this.d.dispose();
            if (getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        @Override // defpackage.oof
        public final void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            a();
        }

        @Override // defpackage.oof
        public final void onError(Throwable t) {
            if (this.f) {
                dxd.onError(t);
                return;
            }
            this.m = t;
            this.f = true;
            a();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (this.f) {
                return;
            }
            if (this.c.offer(t)) {
                a();
            } else {
                this.e.cancel();
                onError(new qfa("Queue is full?!"));
            }
        }

        @Override // defpackage.vof
        public final void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.C, n);
                a();
            }
        }
    }

    public final class b implements j6e.a {
        public final oof<? super T>[] a;
        public final oof<T>[] b;

        public b(oof<? super T>[] subscribers, oof<T>[] parents) {
            this.a = subscribers;
            this.b = parents;
        }

        @Override // j6e.a
        public void onWorker(int i, e6e.c w) {
            iyb.this.b(i, this.a, this.b, w);
        }
    }

    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final cq2<? super T> L;

        public c(cq2<? super T> actual, int prefetch, rcf<T> queue, e6e.c worker) {
            super(prefetch, queue, worker);
            this.L = actual;
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.L.onSubscribe(this);
                s.request(this.a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i = this.H;
            rcf<T> rcfVar = this.c;
            cq2<? super T> cq2Var = this.L;
            int i2 = this.b;
            int iAddAndGet = 1;
            do {
                long j = this.C.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.F) {
                        rcfVar.clear();
                        return;
                    }
                    boolean z = this.f;
                    if (z && (th = this.m) != null) {
                        rcfVar.clear();
                        cq2Var.onError(th);
                        this.d.dispose();
                        return;
                    }
                    T tPoll = rcfVar.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        cq2Var.onComplete();
                        this.d.dispose();
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        if (cq2Var.tryOnNext(tPoll)) {
                            j2++;
                        }
                        i++;
                        if (i == i2) {
                            this.e.request(i);
                            i = 0;
                        }
                    }
                }
                if (j2 == j) {
                    if (this.F) {
                        rcfVar.clear();
                        return;
                    }
                    if (this.f) {
                        Throwable th2 = this.m;
                        if (th2 != null) {
                            rcfVar.clear();
                            cq2Var.onError(th2);
                            this.d.dispose();
                            return;
                        } else if (rcfVar.isEmpty()) {
                            cq2Var.onComplete();
                            this.d.dispose();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.C, j2);
                }
                this.H = i;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public static final class d<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final oof<? super T> L;

        public d(oof<? super T> actual, int prefetch, rcf<T> queue, e6e.c worker) {
            super(prefetch, queue, worker);
            this.L = actual;
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.L.onSubscribe(this);
                s.request(this.a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i = this.H;
            rcf<T> rcfVar = this.c;
            oof<? super T> oofVar = this.L;
            int i2 = this.b;
            int iAddAndGet = 1;
            while (true) {
                long j = this.C.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.F) {
                        rcfVar.clear();
                        return;
                    }
                    boolean z = this.f;
                    if (z && (th = this.m) != null) {
                        rcfVar.clear();
                        oofVar.onError(th);
                        this.d.dispose();
                        return;
                    }
                    T tPoll = rcfVar.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        oofVar.onComplete();
                        this.d.dispose();
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(tPoll);
                        j2++;
                        i++;
                        if (i == i2) {
                            this.e.request(i);
                            i = 0;
                        }
                    }
                }
                if (j2 == j) {
                    if (this.F) {
                        rcfVar.clear();
                        return;
                    }
                    if (this.f) {
                        Throwable th2 = this.m;
                        if (th2 != null) {
                            rcfVar.clear();
                            oofVar.onError(th2);
                            this.d.dispose();
                            return;
                        } else if (rcfVar.isEmpty()) {
                            oofVar.onComplete();
                            this.d.dispose();
                            return;
                        }
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.C.addAndGet(-j2);
                }
                int i3 = get();
                if (i3 == iAddAndGet) {
                    this.H = i;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i3;
                }
            }
        }
    }

    public iyb(lxb<? extends T> parent, e6e scheduler, int prefetch) {
        this.a = parent;
        this.b = scheduler;
        this.c = prefetch;
    }

    public void b(int i, oof<? super T>[] subscribers, oof<T>[] parents, e6e.c worker) {
        oof<? super T> oofVar = subscribers[i];
        rcf rcfVar = new rcf(this.c);
        if (oofVar instanceof cq2) {
            parents[i] = new c((cq2) oofVar, this.c, rcfVar, worker);
        } else {
            parents[i] = new d(oofVar, this.c, rcfVar, worker);
        }
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super T>[] subscribers) {
        oof<? super T>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<T>[] oofVarArr = new oof[length];
            Object obj = this.b;
            if (obj instanceof j6e) {
                ((j6e) obj).createWorkers(length, new b(oofVarArrOnSubscribe, oofVarArr));
            } else {
                for (int i = 0; i < length; i++) {
                    b(i, oofVarArrOnSubscribe, oofVarArr, this.b.createWorker());
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
