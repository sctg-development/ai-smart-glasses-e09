package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class e46<T> extends m1<T, T> {
    public final e6e c;
    public final boolean d;
    public final int e;

    public static abstract class a<T> extends pt0<T> implements u76<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        public volatile boolean C;
        public volatile boolean F;
        public Throwable H;
        public int L;
        public long M;
        public boolean N;
        public final e6e.c a;
        public final boolean b;
        public final int c;
        public final int d;
        public final AtomicLong e = new AtomicLong();
        public vof f;
        public exe<T> m;

        public a(e6e.c worker, boolean delayError, int prefetch) {
            this.a = worker;
            this.b = delayError;
            this.c = prefetch;
            this.d = prefetch - (prefetch >> 2);
        }

        public final boolean a(boolean d, boolean empty, oof<?> a) {
            if (this.C) {
                clear();
                return true;
            }
            if (!d) {
                return false;
            }
            if (this.b) {
                if (!empty) {
                    return false;
                }
                this.C = true;
                Throwable th = this.H;
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                this.a.dispose();
                return true;
            }
            Throwable th2 = this.H;
            if (th2 != null) {
                this.C = true;
                clear();
                a.onError(th2);
                this.a.dispose();
                return true;
            }
            if (!empty) {
                return false;
            }
            this.C = true;
            a.onComplete();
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

        @Override // defpackage.exe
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

        @Override // defpackage.exe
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
        public final void onError(Throwable t) {
            if (this.F) {
                dxd.onError(t);
                return;
            }
            this.H = t;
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
                this.H = new qfa("Queue is full?!");
                this.F = true;
            }
            e();
        }

        @Override // defpackage.vof
        public final void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.e, n);
                e();
            }
        }

        @Override // defpackage.l5d
        public final int requestFusion(int requestedMode) {
            if ((requestedMode & 2) == 0) {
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
        public final cq2<? super T> Q;
        public long X;

        public b(cq2<? super T> actual, e6e.c worker, boolean delayError, int prefetch) {
            super(worker, delayError, prefetch);
            this.Q = actual;
        }

        @Override // e46.a
        public void b() {
            cq2<? super T> cq2Var = this.Q;
            exe<T> exeVar = this.m;
            long j = this.M;
            long j2 = this.X;
            int iAddAndGet = 1;
            do {
                long j3 = this.e.get();
                while (j != j3) {
                    boolean z = this.F;
                    try {
                        T tPoll = exeVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, cq2Var)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        if (cq2Var.tryOnNext(tPoll)) {
                            j++;
                        }
                        j2++;
                        if (j2 == this.d) {
                            this.f.request(j2);
                            j2 = 0;
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        exeVar.clear();
                        cq2Var.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (j == j3 && a(this.F, exeVar.isEmpty(), cq2Var)) {
                    return;
                }
                this.M = j;
                this.X = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // e46.a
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

        @Override // e46.a
        public void d() {
            cq2<? super T> cq2Var = this.Q;
            exe<T> exeVar = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            do {
                long j2 = this.e.get();
                while (j != j2) {
                    try {
                        T tPoll = exeVar.poll();
                        if (this.C) {
                            return;
                        }
                        if (tPoll == null) {
                            this.C = true;
                            cq2Var.onComplete();
                            this.a.dispose();
                            return;
                        } else if (cq2Var.tryOnNext(tPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        cq2Var.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (this.C) {
                    return;
                }
                if (exeVar.isEmpty()) {
                    this.C = true;
                    cq2Var.onComplete();
                    this.a.dispose();
                    return;
                }
                this.M = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.L = 1;
                        this.m = r5dVar;
                        this.F = true;
                        this.Q.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = 2;
                        this.m = r5dVar;
                        this.Q.onSubscribe(this);
                        s.request(this.c);
                        return;
                    }
                }
                this.m = new rcf(this.c);
                this.Q.onSubscribe(this);
                s.request(this.c);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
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

    public static final class c<T> extends a<T> implements u76<T> {
        private static final long serialVersionUID = -4547113800637756442L;
        public final oof<? super T> Q;

        public c(oof<? super T> actual, e6e.c worker, boolean delayError, int prefetch) {
            super(worker, delayError, prefetch);
            this.Q = actual;
        }

        @Override // e46.a
        public void b() {
            oof<? super T> oofVar = this.Q;
            exe<T> exeVar = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.e.get();
                while (j != jAddAndGet) {
                    boolean z = this.F;
                    try {
                        T tPoll = exeVar.poll();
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
                        fz4.throwIfFatal(th);
                        this.C = true;
                        this.f.cancel();
                        exeVar.clear();
                        oofVar.onError(th);
                        this.a.dispose();
                        return;
                    }
                }
                if (j == jAddAndGet && a(this.F, exeVar.isEmpty(), oofVar)) {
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

        @Override // e46.a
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

        @Override // e46.a
        public void d() {
            oof<? super T> oofVar = this.Q;
            exe<T> exeVar = this.m;
            long j = this.M;
            int iAddAndGet = 1;
            do {
                long j2 = this.e.get();
                while (j != j2) {
                    try {
                        T tPoll = exeVar.poll();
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
                        fz4.throwIfFatal(th);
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
                if (exeVar.isEmpty()) {
                    this.C = true;
                    oofVar.onComplete();
                    this.a.dispose();
                    return;
                }
                this.M = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.L = 1;
                        this.m = r5dVar;
                        this.F = true;
                        this.Q.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.L = 2;
                        this.m = r5dVar;
                        this.Q.onSubscribe(this);
                        s.request(this.c);
                        return;
                    }
                }
                this.m = new rcf(this.c);
                this.Q.onSubscribe(this);
                s.request(this.c);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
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

    public e46(vw5<T> source, e6e scheduler, boolean delayError, int prefetch) {
        super(source);
        this.c = scheduler;
        this.d = delayError;
        this.e = prefetch;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        e6e.c cVarCreateWorker = this.c.createWorker();
        if (s instanceof cq2) {
            this.b.subscribe((u76) new b((cq2) s, cVarCreateWorker, this.d, this.e));
        } else {
            this.b.subscribe((u76) new c(s, cVarCreateWorker, this.d, this.e));
        }
    }
}
