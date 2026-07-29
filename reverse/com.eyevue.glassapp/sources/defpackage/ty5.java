package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ty5<T, R> extends ww5<R> {
    public final ww5<T> b;
    public final fm6<? super T, ? extends o2f<? extends R>> c;
    public final zw4 d;
    public final int e;

    public static final class a<T, R> extends AtomicInteger implements v76<T>, vof {
        public static final int Y = 0;
        public static final int Z = 1;
        public static final int g1 = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        public final zw4 C;
        public vof F;
        public volatile boolean H;
        public volatile boolean L;
        public long M;
        public int N;
        public R Q;
        public volatile int X;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends o2f<? extends R>> b;
        public final int c;
        public final AtomicLong d = new AtomicLong();
        public final nb0 e = new nb0();
        public final C0701a<R> f = new C0701a<>(this);
        public final zwe<T> m;

        /* JADX INFO: renamed from: ty5$a$a, reason: collision with other inner class name */
        public static final class C0701a<R> extends AtomicReference<p84> implements m1f<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            public final a<?, R> a;

            public C0701a(a<?, R> aVar) {
                this.a = aVar;
            }

            public void a() {
                d94.dispose(this);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.b(th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.replace(this, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(R r) {
                this.a.c(r);
            }
        }

        public a(oof<? super R> oofVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var, int i, zw4 zw4Var) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = i;
            this.C = zw4Var;
            this.m = new scf(i);
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            zw4 zw4Var = this.C;
            zwe<T> zweVar = this.m;
            nb0 nb0Var = this.e;
            AtomicLong atomicLong = this.d;
            int i = this.c;
            int i2 = i - (i >> 1);
            int iAddAndGet = 1;
            while (true) {
                if (!this.L) {
                    int i3 = this.X;
                    if (nb0Var.get() != null && (zw4Var == zw4.IMMEDIATE || (zw4Var == zw4.BOUNDARY && i3 == 0))) {
                        break;
                    }
                    if (i3 == 0) {
                        boolean z = this.H;
                        T tPoll = zweVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            Throwable thTerminate = nb0Var.terminate();
                            if (thTerminate == null) {
                                oofVar.onComplete();
                                return;
                            } else {
                                oofVar.onError(thTerminate);
                                return;
                            }
                        }
                        if (!z2) {
                            int i4 = this.N + 1;
                            if (i4 == i2) {
                                this.N = 0;
                                this.F.request(i2);
                            } else {
                                this.N = i4;
                            }
                            try {
                                o2f o2fVar = (o2f) d3b.requireNonNull(this.b.apply(tPoll), "The mapper returned a null SingleSource");
                                this.X = 1;
                                o2fVar.subscribe(this.f);
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                this.F.cancel();
                                zweVar.clear();
                                nb0Var.addThrowable(th);
                                oofVar.onError(nb0Var.terminate());
                                return;
                            }
                        }
                    } else if (i3 == 2) {
                        long j = this.M;
                        if (j != atomicLong.get()) {
                            R r = this.Q;
                            this.Q = null;
                            oofVar.onNext(r);
                            this.M = j + 1;
                            this.X = 0;
                        }
                    }
                } else {
                    zweVar.clear();
                    this.Q = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            zweVar.clear();
            this.Q = null;
            oofVar.onError(nb0Var.terminate());
        }

        public void b(Throwable th) {
            if (!this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.C != zw4.END) {
                this.F.cancel();
            }
            this.X = 0;
            a();
        }

        public void c(R r) {
            this.Q = r;
            this.X = 2;
            a();
        }

        @Override // defpackage.vof
        public void cancel() {
            this.L = true;
            this.F.cancel();
            this.f.a();
            if (getAndIncrement() == 0) {
                this.m.clear();
                this.Q = null;
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.H = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (this.C == zw4.IMMEDIATE) {
                this.f.a();
            }
            this.H = true;
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m.offer(t)) {
                a();
            } else {
                this.F.cancel();
                onError(new rfa("queue full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.F, vofVar)) {
                this.F = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(this.c);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.add(this.d, j);
            a();
        }
    }

    public ty5(ww5<T> ww5Var, fm6<? super T, ? extends o2f<? extends R>> fm6Var, zw4 zw4Var, int i) {
        this.b = ww5Var;
        this.c = fm6Var;
        this.d = zw4Var;
        this.e = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.e, this.d));
    }
}
