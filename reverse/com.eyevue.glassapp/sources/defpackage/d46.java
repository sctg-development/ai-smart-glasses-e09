package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class d46<T> extends n1<T, T> {
    public final d6e c;
    public final boolean d;
    public final int e;

    public static abstract class a<T> extends qt0<T> implements v76<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        public volatile boolean C;
        public volatile boolean F;
        public Throwable H;
        public int L;
        public long M;
        public boolean N;
        public final d6e.c a;
        public final boolean b;
        public final int c;
        public final int d;
        public final AtomicLong e = new AtomicLong();
        public vof f;
        public fxe<T> m;

        public a(d6e.c cVar, boolean z, int i) {
            this.a = cVar;
            this.b = z;
            this.c = i;
            this.d = i - (i >> 2);
        }

        public final boolean a(boolean z, boolean z2, oof<?> oofVar) {
            if (this.C) {
                clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.b) {
                if (!z2) {
                    return false;
                }
                this.C = true;
                Throwable th = this.H;
                if (th != null) {
                    oofVar.onError(th);
                } else {
                    oofVar.onComplete();
                }
                this.a.dispose();
                return true;
            }
            Throwable th2 = this.H;
            if (th2 != null) {
                this.C = true;
                clear();
                oofVar.onError(th2);
                this.a.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.C = true;
            oofVar.onComplete();
            this.a.dispose();
            return true;
        }

        public abstract void b();

        public abstract void c();

        @Override // defpackage.vof
        public final void cancel() {
            if (this.C) {
                return;
            }
            this.C = true;
            this.f.cancel();
            this.a.dispose();
            if (this.N || getAndIncrement() != 0) {
                return;
            }
            this.m.clear();
        }

        @Override // defpackage.fxe
        public final void clear() {
            this.m.clear();
        }

        public abstract void d();

        public final void e() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.a.schedule(this);
        }

        @Override // defpackage.fxe
        public final boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // defpackage.oof
        public final void onComplete() {
            if (this.F) {
                return;
            }
            this.F = true;
            e();
        }

        @Override // defpackage.oof
        public final void onError(Throwable th) {
            if (this.F) {
                exd.onError(th);
                return;
            }
            this.H = th;
            this.F = true;
            e();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (this.F) {
                return;
            }
            if (this.L == 2) {
                e();
                return;
            }
            if (!this.m.offer(t)) {
                this.f.cancel();
                this.H = new rfa("Queue is full?!");
                this.F = true;
            }
            e();
        }

        @Override // defpackage.vof
        public final void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.e, j);
                e();
            }
        }

        @Override // defpackage.m5d
        public final int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.N = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.N) {
                c();
            } else if (this.L == 1) {
                d();
            } else {
                b();
            }
        }
    }

    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = 644624475404284533L;
        public final dq2<? super T> Q;
        public long X;

        public b(dq2<? super T> dq2Var, d6e.c cVar, boolean z, int i) {
            super(cVar, z, i);
            this.Q = dq2Var;
        }

        @Override // d46.a
        public void b() {
            dq2<? super T> dq2Var = this.Q;
            fxe<T> fxeVar = this.m;
            long j = this.M;
            long j2 = this.X;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.e.get();
                while (j != j3) {
                    boolean z = this.F;
                    try {
                        T tPoll = fxeVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, dq2Var)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        if (dq2Var.tryOnNext(tPoll)) {
                            j++;
                        }
                        j2++;
                        if (j2 == this.d) {
                            this.f.request(j2);
                            j2 = 0;
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        fxeVar.clear();
                        dq2Var.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (j == j3 && a(this.F, fxeVar.isEmpty(), dq2Var)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.M = j;
                    this.X = j2;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // d46.a
        public void c() {
            int iAddAndGet = 1;
            while (!this.C) {
                boolean z = this.F;
                this.Q.onNext(null);
                if (z) {
                    this.C = true;
                    Throwable th = this.H;
                    if (th != null) {
                        this.Q.onError(th);
                    } else {
                        this.Q.onComplete();
                    }
                    this.a.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // d46.a
        public void d() {
            dq2<? super T> dq2Var = this.Q;
            fxe<T> fxeVar = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.e.get();
                while (j != j2) {
                    try {
                        T tPoll = fxeVar.poll();
                        if (this.C) {
                            return;
                        }
                        if (tPoll == null) {
                            this.C = true;
                            dq2Var.onComplete();
                            this.a.dispose();
                            return;
                        } else if (dq2Var.tryOnNext(tPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        dq2Var.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (this.C) {
                    return;
                }
                if (fxeVar.isEmpty()) {
                    this.C = true;
                    dq2Var.onComplete();
                    this.a.dispose();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.M = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.L = 1;
                        this.m = s5dVar;
                        this.F = true;
                        this.Q.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = 2;
                        this.m = s5dVar;
                        this.Q.onSubscribe(this);
                        vofVar.request(this.c);
                        return;
                    }
                }
                this.m = new scf(this.c);
                this.Q.onSubscribe(this);
                vofVar.request(this.c);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll = this.m.poll();
            if (tPoll != null && this.L != 1) {
                long j = this.X + 1;
                if (j == this.d) {
                    this.X = 0L;
                    this.f.request(j);
                } else {
                    this.X = j;
                }
            }
            return tPoll;
        }
    }

    public static final class c<T> extends a<T> implements v76<T> {
        private static final long serialVersionUID = -4547113800637756442L;
        public final oof<? super T> Q;

        public c(oof<? super T> oofVar, d6e.c cVar, boolean z, int i) {
            super(cVar, z, i);
            this.Q = oofVar;
        }

        @Override // d46.a
        public void b() {
            oof<? super T> oofVar = this.Q;
            fxe<T> fxeVar = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.e.get();
                while (j != jAddAndGet) {
                    boolean z = this.F;
                    try {
                        T tPoll = fxeVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, oofVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(tPoll);
                        j++;
                        if (j == this.d) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.e.addAndGet(-j);
                            }
                            this.f.request(j);
                            j = 0;
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        fxeVar.clear();
                        oofVar.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (j == jAddAndGet && a(this.F, fxeVar.isEmpty(), oofVar)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.M = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // d46.a
        public void c() {
            int iAddAndGet = 1;
            while (!this.C) {
                boolean z = this.F;
                this.Q.onNext(null);
                if (z) {
                    this.C = true;
                    Throwable th = this.H;
                    if (th != null) {
                        this.Q.onError(th);
                    } else {
                        this.Q.onComplete();
                    }
                    this.a.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // d46.a
        public void d() {
            oof<? super T> oofVar = this.Q;
            fxe<T> fxeVar = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.e.get();
                while (j != j2) {
                    try {
                        T tPoll = fxeVar.poll();
                        if (this.C) {
                            return;
                        }
                        if (tPoll == null) {
                            this.C = true;
                            oofVar.onComplete();
                            this.a.dispose();
                            return;
                        }
                        oofVar.onNext(tPoll);
                        j++;
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        oofVar.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (this.C) {
                    return;
                }
                if (fxeVar.isEmpty()) {
                    this.C = true;
                    oofVar.onComplete();
                    this.a.dispose();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.M = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.L = 1;
                        this.m = s5dVar;
                        this.F = true;
                        this.Q.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = 2;
                        this.m = s5dVar;
                        this.Q.onSubscribe(this);
                        vofVar.request(this.c);
                        return;
                    }
                }
                this.m = new scf(this.c);
                this.Q.onSubscribe(this);
                vofVar.request(this.c);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll = this.m.poll();
            if (tPoll != null && this.L != 1) {
                long j = this.M + 1;
                if (j == this.d) {
                    this.M = 0L;
                    this.f.request(j);
                } else {
                    this.M = j;
                }
            }
            return tPoll;
        }
    }

    public d46(ww5<T> ww5Var, d6e d6eVar, boolean z, int i) {
        super(ww5Var);
        this.c = d6eVar;
        this.d = z;
        this.e = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        d6e.c cVarCreateWorker = this.c.createWorker();
        if (oofVar instanceof dq2) {
            this.b.subscribe((v76) new b((dq2) oofVar, cVarCreateWorker, this.d, this.e));
        } else {
            this.b.subscribe((v76) new c(oofVar, cVarCreateWorker, this.d, this.e));
        }
    }
}
