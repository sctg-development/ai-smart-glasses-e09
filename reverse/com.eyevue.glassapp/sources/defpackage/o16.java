package defpackage;

import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class o16<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends Iterable<? extends R>> c;
    public final int d;

    public static final class a<T, R> extends qt0<R> implements v76<T> {
        private static final long serialVersionUID = -3096000382929934955L;
        public volatile boolean C;
        public volatile boolean F;
        public Iterator<? extends R> L;
        public int M;
        public int N;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends Iterable<? extends R>> b;
        public final int c;
        public final int d;
        public vof f;
        public fxe<T> m;
        public final AtomicReference<Throwable> H = new AtomicReference<>();
        public final AtomicLong e = new AtomicLong();

        public a(oof<? super R> oofVar, fm6<? super T, ? extends Iterable<? extends R>> fm6Var, int i) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = i;
            this.d = i - (i >> 2);
        }

        public boolean a(boolean z, boolean z2, oof<?> oofVar, fxe<?> fxeVar) {
            if (this.F) {
                this.L = null;
                fxeVar.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.H.get() == null) {
                if (!z2) {
                    return false;
                }
                oofVar.onComplete();
                return true;
            }
            Throwable thTerminate = az4.terminate(this.H);
            this.L = null;
            fxeVar.clear();
            oofVar.onError(thTerminate);
            return true;
        }

        public void b(boolean z) {
            if (z) {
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

        @Override // defpackage.fxe
        public void clear() {
            this.L = null;
            this.m.clear();
        }

        /* JADX WARN: Code duplicated, block: B:70:0x0126 A[PHI: r6
          0x0126: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0080, B:68:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:89:0x012d A[SYNTHETIC] */
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<?> oofVar = this.a;
            fxe<T> fxeVar = this.m;
            boolean z = true;
            boolean z2 = this.N != 1;
            Iterator<? extends R> it = this.L;
            int iAddAndGet = 1;
            while (true) {
                if (it == null) {
                    boolean z3 = this.C;
                    try {
                        T tPoll = fxeVar.poll();
                        if (a(z3, tPoll == null ? z : false, oofVar, fxeVar)) {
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
                                ez4.throwIfFatal(th);
                                this.f.cancel();
                                az4.addThrowable(this.H, th);
                                oofVar.onError(az4.terminate(this.H));
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        this.f.cancel();
                        az4.addThrowable(this.H, th2);
                        Throwable thTerminate = az4.terminate(this.H);
                        this.L = null;
                        fxeVar.clear();
                        oofVar.onError(thTerminate);
                        return;
                    }
                }
                if (it != null) {
                    long j = this.e.get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (a(this.C, false, oofVar, fxeVar)) {
                            return;
                        }
                        try {
                            oofVar.onNext((Object) d3b.requireNonNull(it.next(), "The iterator returned a null value"));
                            if (a(this.C, false, oofVar, fxeVar)) {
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
                                ez4.throwIfFatal(th3);
                                this.L = null;
                                this.f.cancel();
                                az4.addThrowable(this.H, th3);
                                oofVar.onError(az4.terminate(this.H));
                                return;
                            }
                        } catch (Throwable th4) {
                            ez4.throwIfFatal(th4);
                            this.L = null;
                            this.f.cancel();
                            az4.addThrowable(this.H, th4);
                            oofVar.onError(az4.terminate(this.H));
                            return;
                        }
                    }
                    if (j2 == j) {
                        if (a(this.C, fxeVar.isEmpty() && it == null, oofVar, fxeVar)) {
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

        @Override // defpackage.fxe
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
        public void onError(Throwable th) {
            if (this.C || !az4.addThrowable(this.H, th)) {
                exd.onError(th);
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
                onError(new rfa("Queue is full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.N = iRequestFusion;
                        this.m = s5dVar;
                        this.C = true;
                        this.a.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.N = iRequestFusion;
                        this.m = s5dVar;
                        this.a.onSubscribe(this);
                        vofVar.request(this.c);
                        return;
                    }
                }
                this.m = new scf(this.c);
                this.a.onSubscribe(this);
                vofVar.request(this.c);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public R poll() throws Exception {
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
            R r = (R) d3b.requireNonNull(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.L = null;
            }
            return r;
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.e, j);
                drain();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return ((i & 1) == 0 || this.N != 1) ? 0 : 1;
        }
    }

    public o16(ww5<T> ww5Var, fm6<? super T, ? extends Iterable<? extends R>> fm6Var, int i) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = i;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        ww5<T> ww5Var = this.b;
        if (!(ww5Var instanceof Callable)) {
            ww5Var.subscribe((v76) new a(oofVar, this.c, this.d));
            return;
        }
        try {
            Object objCall = ((Callable) ww5Var).call();
            if (objCall == null) {
                ps4.complete(oofVar);
                return;
            }
            try {
                z16.subscribe(oofVar, this.c.apply(objCall).iterator());
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                ps4.error(th, oofVar);
            }
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            ps4.error(th2, oofVar);
        }
    }
}
