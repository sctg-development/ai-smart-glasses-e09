package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class f46<T> extends n1<T, T> {
    public final int c;
    public final boolean d;
    public final boolean e;
    public final j8 f;

    public static final class a<T> extends qt0<T> implements v76<T> {
        private static final long serialVersionUID = -2514538129242366402L;
        public Throwable C;
        public final AtomicLong F = new AtomicLong();
        public boolean H;
        public final oof<? super T> a;
        public final zwe<T> b;
        public final boolean c;
        public final j8 d;
        public vof e;
        public volatile boolean f;
        public volatile boolean m;

        public a(oof<? super T> oofVar, int i, boolean z, boolean z2, j8 j8Var) {
            this.a = oofVar;
            this.d = j8Var;
            this.c = z2;
            this.b = z ? new ucf<>(i) : new scf<>(i);
        }

        public boolean a(boolean z, boolean z2, oof<? super T> oofVar) {
            if (this.f) {
                this.b.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.c) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.C;
                if (th != null) {
                    oofVar.onError(th);
                } else {
                    oofVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.C;
            if (th2 != null) {
                this.b.clear();
                oofVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            oofVar.onComplete();
            return true;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.e.cancel();
            if (this.H || getAndIncrement() != 0) {
                return;
            }
            this.b.clear();
        }

        @Override // defpackage.fxe
        public void clear() {
            this.b.clear();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                zwe<T> zweVar = this.b;
                oof<? super T> oofVar = this.a;
                int iAddAndGet = 1;
                while (!a(this.m, zweVar.isEmpty(), oofVar)) {
                    long j = this.F.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.m;
                        T tPoll = zweVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, oofVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(tPoll);
                        j2++;
                    }
                    if (j2 == j && a(this.m, zweVar.isEmpty(), oofVar)) {
                        return;
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.F.addAndGet(-j2);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.b.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.m = true;
            if (this.H) {
                this.a.onComplete();
            } else {
                drain();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.C = th;
            this.m = true;
            if (this.H) {
                this.a.onError(th);
            } else {
                drain();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b.offer(t)) {
                if (this.H) {
                    this.a.onNext(null);
                    return;
                } else {
                    drain();
                    return;
                }
            }
            this.e.cancel();
            rfa rfaVar = new rfa("Buffer is full");
            try {
                this.d.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                rfaVar.initCause(th);
            }
            onError(rfaVar);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            return this.b.poll();
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (this.H || !cpf.validate(j)) {
                return;
            }
            xm0.add(this.F, j);
            drain();
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.H = true;
            return 2;
        }
    }

    public f46(ww5<T> ww5Var, int i, boolean z, boolean z2, j8 j8Var) {
        super(ww5Var);
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = j8Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e, this.f));
    }
}
