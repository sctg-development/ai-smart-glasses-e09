package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x36<T> extends n1<T, T> {
    public final ow9<? extends T> c;

    public static final class a<T> extends AtomicInteger implements v76<T>, vof {
        public static final int X = 1;
        public static final int Y = 2;
        private static final long serialVersionUID = -4592979584110982903L;
        public volatile zwe<T> C;
        public T F;
        public volatile boolean H;
        public volatile boolean L;
        public volatile int M;
        public long N;
        public int Q;
        public final oof<? super T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final C0768a<T> c = new C0768a<>(this);
        public final nb0 d = new nb0();
        public final AtomicLong e = new AtomicLong();
        public final int f;
        public final int m;

        /* JADX INFO: renamed from: x36$a$a, reason: collision with other inner class name */
        public static final class C0768a<T> extends AtomicReference<p84> implements zv9<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            public final a<T> a;

            public C0768a(a<T> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                this.a.d();
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.e(th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(T t) {
                this.a.f(t);
            }
        }

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
            int iBufferSize = ww5.bufferSize();
            this.f = iBufferSize;
            this.m = iBufferSize - (iBufferSize >> 2);
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public void b() {
            oof<? super T> oofVar = this.a;
            long j = this.N;
            int i = this.Q;
            int i2 = this.m;
            int i3 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.e.get();
                while (j != j2) {
                    if (this.H) {
                        this.F = null;
                        this.C = null;
                        return;
                    }
                    if (this.d.get() != null) {
                        this.F = null;
                        this.C = null;
                        oofVar.onError(this.d.terminate());
                        return;
                    }
                    int i4 = this.M;
                    if (i4 == i3) {
                        T t = this.F;
                        this.F = null;
                        this.M = 2;
                        oofVar.onNext(t);
                        j++;
                    } else {
                        boolean z = this.L;
                        zwe<T> zweVar = this.C;
                        a06 a06VarPoll = zweVar != null ? zweVar.poll() : null;
                        boolean z2 = a06VarPoll == null;
                        if (z && z2 && i4 == 2) {
                            this.C = null;
                            oofVar.onComplete();
                            return;
                        } else {
                            if (z2) {
                                break;
                            }
                            oofVar.onNext(a06VarPoll);
                            j++;
                            i++;
                            if (i == i2) {
                                this.b.get().request(i2);
                                i = 0;
                            }
                            i3 = 1;
                        }
                    }
                }
                if (j == j2) {
                    if (this.H) {
                        this.F = null;
                        this.C = null;
                        return;
                    }
                    if (this.d.get() != null) {
                        this.F = null;
                        this.C = null;
                        oofVar.onError(this.d.terminate());
                        return;
                    }
                    boolean z3 = this.L;
                    zwe<T> zweVar2 = this.C;
                    boolean z4 = zweVar2 == null || zweVar2.isEmpty();
                    if (z3 && z4 && this.M == 2) {
                        this.C = null;
                        oofVar.onComplete();
                        return;
                    }
                }
                this.N = j;
                this.Q = i;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i3 = 1;
                }
            }
        }

        public zwe<T> c() {
            zwe<T> zweVar = this.C;
            if (zweVar != null) {
                return zweVar;
            }
            scf scfVar = new scf(ww5.bufferSize());
            this.C = scfVar;
            return scfVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.H = true;
            cpf.cancel(this.b);
            d94.dispose(this.c);
            if (getAndIncrement() == 0) {
                this.C = null;
                this.F = null;
            }
        }

        public void d() {
            this.M = 2;
            a();
        }

        public void e(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else {
                cpf.cancel(this.b);
                a();
            }
        }

        public void f(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.N;
                if (this.e.get() != j) {
                    this.N = j + 1;
                    this.a.onNext(t);
                    this.M = 2;
                } else {
                    this.F = t;
                    this.M = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.F = t;
                this.M = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.L = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!this.d.addThrowable(th)) {
                exd.onError(th);
            } else {
                d94.dispose(this.c);
                a();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.N;
                if (this.e.get() != j) {
                    zwe<T> zweVar = this.C;
                    if (zweVar == null || zweVar.isEmpty()) {
                        this.N = j + 1;
                        this.a.onNext(t);
                        int i = this.Q + 1;
                        if (i == this.m) {
                            this.Q = 0;
                            this.b.get().request(i);
                        } else {
                            this.Q = i;
                        }
                    } else {
                        zweVar.offer(t);
                    }
                } else {
                    c().offer(t);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this.b, vofVar, this.f);
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.add(this.e, j);
            a();
        }
    }

    public x36(ww5<T> ww5Var, ow9<? extends T> ow9Var) {
        super(ww5Var);
        this.c = ow9Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar);
        oofVar.onSubscribe(aVar);
        this.b.subscribe((v76) aVar);
        this.c.subscribe(aVar.c);
    }
}
