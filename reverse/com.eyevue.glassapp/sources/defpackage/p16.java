package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class p16<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends Iterable<? extends R>> c;
    public final int d;

    public static final class a<T, R> extends pt0<R> implements u76<T> {
        private static final long serialVersionUID = -3096000382929934955L;
        public volatile boolean C;
        public volatile boolean F;
        public Iterator<? extends R> L;
        public int M;
        public int N;
        public final oof<? super R> a;
        public final im6<? super T, ? extends Iterable<? extends R>> b;
        public final int c;
        public final int d;
        public vof f;
        public exe<T> m;
        public final AtomicReference<Throwable> H = new AtomicReference<>();
        public final AtomicLong e = new AtomicLong();

        public a(oof<? super R> actual, im6<? super T, ? extends Iterable<? extends R>> mapper, int prefetch) {
            this.a = actual;
            this.b = mapper;
            this.c = prefetch;
            this.d = prefetch - (prefetch >> 2);
        }

        public boolean a(boolean d, boolean empty, oof<?> a, exe<?> q) {
            if (this.F) {
                this.L = null;
                q.clear();
                return true;
            }
            if (!d) {
                return false;
            }
            if (this.H.get() == null) {
                if (!empty) {
                    return false;
                }
                a.onComplete();
                return true;
            }
            Throwable thTerminate = bz4.terminate(this.H);
            this.L = null;
            q.clear();
            a.onError(thTerminate);
            return true;
        }

        public void b(boolean enabled) {
            if (enabled) {
                int i = this.M + 1;
                if (i != this.d) {
                    this.M = i;
                } else {
                    this.M = 0;
                    this.f.request(i);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.f.cancel();
            if (getAndIncrement() == 0) {
                this.m.clear();
            }
        }

        @Override // defpackage.exe
        public void clear() {
            this.L = null;
            this.m.clear();
        }

        /* JADX WARN: Code duplicated, block: B:70:0x0125 A[PHI: r6
          0x0125: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0080, B:68:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:89:0x012c A[SYNTHETIC] */
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<?> oofVar = this.a;
            exe<T> exeVar = this.m;
            boolean z = true;
            boolean z2 = this.N != 1;
            Iterator<? extends R> it = this.L;
            int iAddAndGet = 1;
            while (true) {
                if (it == null) {
                    boolean z3 = this.C;
                    try {
                        T tPoll = exeVar.poll();
                        if (a(z3, tPoll == null ? z : false, oofVar, exeVar)) {
                            return;
                        }
                        if (tPoll != null) {
                            try {
                                it = this.b.apply(tPoll).iterator();
                                if (it.hasNext()) {
                                    this.L = it;
                                } else {
                                    b(z2);
                                    it = null;
                                }
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                this.f.cancel();
                                bz4.addThrowable(this.H, th);
                                oofVar.onError(bz4.terminate(this.H));
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        this.f.cancel();
                        bz4.addThrowable(this.H, th2);
                        Throwable thTerminate = bz4.terminate(this.H);
                        this.L = null;
                        exeVar.clear();
                        oofVar.onError(thTerminate);
                        return;
                    }
                }
                if (it != null) {
                    long j = this.e.get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (a(this.C, false, oofVar, exeVar)) {
                            return;
                        }
                        try {
                            R next = it.next();
                            Objects.requireNonNull(next, "The iterator returned a null value");
                            oofVar.onNext(next);
                            if (a(this.C, false, oofVar, exeVar)) {
                                return;
                            }
                            j2++;
                            try {
                                if (!it.hasNext()) {
                                    b(z2);
                                    this.L = null;
                                    it = null;
                                    break;
                                }
                            } catch (Throwable th3) {
                                fz4.throwIfFatal(th3);
                                this.L = null;
                                this.f.cancel();
                                bz4.addThrowable(this.H, th3);
                                oofVar.onError(bz4.terminate(this.H));
                                return;
                            }
                        } catch (Throwable th4) {
                            fz4.throwIfFatal(th4);
                            this.L = null;
                            this.f.cancel();
                            bz4.addThrowable(this.H, th4);
                            oofVar.onError(bz4.terminate(this.H));
                            return;
                        }
                    }
                    if (j2 == j) {
                        if (a(this.C, exeVar.isEmpty() && it == null, oofVar, exeVar)) {
                            return;
                        }
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.e.addAndGet(-j2);
                    }
                    if (it != null) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                z = true;
            }
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.L == null && this.m.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            drain();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C || !bz4.addThrowable(this.H, t)) {
                dxd.onError(t);
            } else {
                this.C = true;
                drain();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            if (this.N != 0 || this.m.offer(t)) {
                drain();
            } else {
                onError(new qfa("Queue is full?!"));
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.N = iRequestFusion;
                        this.m = r5dVar;
                        this.C = true;
                        this.a.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.N = iRequestFusion;
                        this.m = r5dVar;
                        this.a.onSubscribe(this);
                        s.request(this.c);
                        return;
                    }
                }
                this.m = new rcf(this.c);
                this.a.onSubscribe(this);
                s.request(this.c);
            }
        }

        @Override // defpackage.exe
        @h1b
        public R poll() throws Throwable {
            Iterator<? extends R> it = this.L;
            while (it == null) {
                T tPoll = this.m.poll();
                if (tPoll != null) {
                    it = this.b.apply(tPoll).iterator();
                    if (it.hasNext()) {
                        this.L = it;
                        break;
                    }
                    it = null;
                } else {
                    return null;
                }
            }
            R next = it.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.L = null;
            }
            return next;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.e, n);
                drain();
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int requestedMode) {
            return ((requestedMode & 1) == 0 || this.N != 1) ? 0 : 1;
        }
    }

    public p16(vw5<T> source, im6<? super T, ? extends Iterable<? extends R>> mapper, int prefetch) {
        super(source);
        this.c = mapper;
        this.d = prefetch;
    }

    public static <T, R> oof<T> subscribe(oof<? super R> downstream, im6<? super T, ? extends Iterable<? extends R>> mapper, int prefetch) {
        return new a(downstream, mapper, prefetch);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> oofVar) {
        vw5<T> vw5Var = this.b;
        if (!(vw5Var instanceof sqf)) {
            vw5Var.subscribe((u76) new a(oofVar, this.c, this.d));
            return;
        }
        try {
            Object obj = ((sqf) vw5Var).get();
            if (obj == null) {
                os4.complete(oofVar);
                return;
            }
            try {
                a26.subscribe(oofVar, this.c.apply(obj).iterator());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                os4.error(th, oofVar);
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            os4.error(th2, oofVar);
        }
    }
}
