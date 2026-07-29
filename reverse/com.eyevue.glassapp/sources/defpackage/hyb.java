package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class hyb<T> extends mxb<T> {
    public final mxb<? extends T> a;
    public final d6e b;
    public final int c;

    public static abstract class a<T> extends AtomicInteger implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = 9222303586456402150L;
        public final AtomicLong C = new AtomicLong();
        public volatile boolean F;
        public int H;
        public final int a;
        public final int b;
        public final scf<T> c;
        public final d6e.c d;
        public vof e;
        public volatile boolean f;
        public Throwable m;

        public a(int i, scf<T> scfVar, d6e.c cVar) {
            this.a = i;
            this.c = scfVar;
            this.b = i - (i >> 2);
            this.d = cVar;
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
        public final void onError(Throwable th) {
            if (this.f) {
                exd.onError(th);
                return;
            }
            this.m = th;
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
                onError(new rfa("Queue is full?!"));
            }
        }

        @Override // defpackage.vof
        public final void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.C, j);
                a();
            }
        }
    }

    public final class b implements i6e.a {
        public final oof<? super T>[] a;
        public final oof<T>[] b;

        public b(oof<? super T>[] oofVarArr, oof<T>[] oofVarArr2) {
            this.a = oofVarArr;
            this.b = oofVarArr2;
        }

        @Override // i6e.a
        public void onWorker(int i, d6e.c cVar) {
            hyb.this.b(i, this.a, this.b, cVar);
        }
    }

    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final dq2<? super T> L;

        public c(dq2<? super T> dq2Var, int i, scf<T> scfVar, d6e.c cVar) {
            super(i, scfVar, cVar);
            this.L = dq2Var;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.L.onSubscribe(this);
                vofVar.request(this.a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i = this.H;
            scf<T> scfVar = this.c;
            dq2<? super T> dq2Var = this.L;
            int i2 = this.b;
            int iAddAndGet = 1;
            while (true) {
                long j = this.C.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.F) {
                        scfVar.clear();
                        return;
                    }
                    boolean z = this.f;
                    if (z && (th = this.m) != null) {
                        scfVar.clear();
                        dq2Var.onError(th);
                        this.d.dispose();
                        return;
                    }
                    T tPoll = scfVar.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        dq2Var.onComplete();
                        this.d.dispose();
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        if (dq2Var.tryOnNext(tPoll)) {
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
                        scfVar.clear();
                        return;
                    }
                    if (this.f) {
                        Throwable th2 = this.m;
                        if (th2 != null) {
                            scfVar.clear();
                            dq2Var.onError(th2);
                            this.d.dispose();
                            return;
                        } else if (scfVar.isEmpty()) {
                            dq2Var.onComplete();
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

    public static final class d<T> extends a<T> {
        private static final long serialVersionUID = 1075119423897941642L;
        public final oof<? super T> L;

        public d(oof<? super T> oofVar, int i, scf<T> scfVar, d6e.c cVar) {
            super(i, scfVar, cVar);
            this.L = oofVar;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.L.onSubscribe(this);
                vofVar.request(this.a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i = this.H;
            scf<T> scfVar = this.c;
            oof<? super T> oofVar = this.L;
            int i2 = this.b;
            int iAddAndGet = 1;
            while (true) {
                long j = this.C.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.F) {
                        scfVar.clear();
                        return;
                    }
                    boolean z = this.f;
                    if (z && (th = this.m) != null) {
                        scfVar.clear();
                        oofVar.onError(th);
                        this.d.dispose();
                        return;
                    }
                    T tPoll = scfVar.poll();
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
                        scfVar.clear();
                        return;
                    }
                    if (this.f) {
                        Throwable th2 = this.m;
                        if (th2 != null) {
                            scfVar.clear();
                            oofVar.onError(th2);
                            this.d.dispose();
                            return;
                        } else if (scfVar.isEmpty()) {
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

    public hyb(mxb<? extends T> mxbVar, d6e d6eVar, int i) {
        this.a = mxbVar;
        this.b = d6eVar;
        this.c = i;
    }

    public void b(int i, oof<? super T>[] oofVarArr, oof<T>[] oofVarArr2, d6e.c cVar) {
        oof<? super T> oofVar = oofVarArr[i];
        scf scfVar = new scf(this.c);
        if (oofVar instanceof dq2) {
            oofVarArr2[i] = new c((dq2) oofVar, this.c, scfVar, cVar);
        } else {
            oofVarArr2[i] = new d(oofVar, this.c, scfVar, cVar);
        }
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super T>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<T>[] oofVarArr2 = new oof[length];
            Object obj = this.b;
            if (obj instanceof i6e) {
                ((i6e) obj).createWorkers(length, new b(oofVarArr, oofVarArr2));
            } else {
                for (int i = 0; i < length; i++) {
                    b(i, oofVarArr, oofVarArr2, this.b.createWorker());
                }
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
