package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k16<T, R> extends n1<T, R> {
    public final fm6<? super T, ? extends o2f<? extends R>> c;
    public final boolean d;
    public final int e;

    public static final class a<T, R> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = 8600231336733376951L;
        public final fm6<? super T, ? extends o2f<? extends R>> C;
        public vof H;
        public volatile boolean L;
        public final oof<? super R> a;
        public final boolean b;
        public final int c;
        public final AtomicLong d = new AtomicLong();
        public final xm2 e = new xm2();
        public final nb0 m = new nb0();
        public final AtomicInteger f = new AtomicInteger(1);
        public final AtomicReference<ucf<R>> F = new AtomicReference<>();

        /* JADX INFO: renamed from: k16$a$a, reason: collision with other inner class name */
        public final class C0460a extends AtomicReference<p84> implements m1f<R>, p84 {
            private static final long serialVersionUID = -502562646270949838L;

            public C0460a() {
            }

            @Override // defpackage.p84
            public void dispose() {
                d94.dispose(this);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return d94.isDisposed(get());
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.e(this, th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(R r) {
                a.this.f(this, r);
            }
        }

        public a(oof<? super R> oofVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z, int i) {
            this.a = oofVar;
            this.C = fm6Var;
            this.b = z;
            this.c = i;
        }

        public void a() {
            ucf<R> ucfVar = this.F.get();
            if (ucfVar != null) {
                ucfVar.clear();
            }
        }

        public void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        public void c() {
            oof<? super R> oofVar = this.a;
            AtomicInteger atomicInteger = this.f;
            AtomicReference<ucf<R>> atomicReference = this.F;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (this.L) {
                        a();
                        return;
                    }
                    if (!this.b && this.m.get() != null) {
                        Throwable thTerminate = this.m.terminate();
                        a();
                        oofVar.onError(thTerminate);
                        return;
                    }
                    boolean z = atomicInteger.get() == 0;
                    ucf<R> ucfVar = atomicReference.get();
                    a06 a06VarPoll = ucfVar != null ? ucfVar.poll() : null;
                    boolean z2 = a06VarPoll == null;
                    if (z && z2) {
                        Throwable thTerminate2 = this.m.terminate();
                        if (thTerminate2 != null) {
                            oofVar.onError(thTerminate2);
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(a06VarPoll);
                    j2++;
                }
                if (j2 == j) {
                    if (this.L) {
                        a();
                        return;
                    }
                    if (!this.b && this.m.get() != null) {
                        Throwable thTerminate3 = this.m.terminate();
                        a();
                        oofVar.onError(thTerminate3);
                        return;
                    }
                    boolean z3 = atomicInteger.get() == 0;
                    ucf<R> ucfVar2 = atomicReference.get();
                    boolean z4 = ucfVar2 == null || ucfVar2.isEmpty();
                    if (z3 && z4) {
                        Throwable thTerminate4 = this.m.terminate();
                        if (thTerminate4 != null) {
                            oofVar.onError(thTerminate4);
                            return;
                        } else {
                            oofVar.onComplete();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    xm0.produced(this.d, j2);
                    if (this.c != Integer.MAX_VALUE) {
                        this.H.request(j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.L = true;
            this.H.cancel();
            this.e.dispose();
        }

        public ucf<R> d() {
            ucf<R> ucfVar;
            do {
                ucf<R> ucfVar2 = this.F.get();
                if (ucfVar2 != null) {
                    return ucfVar2;
                }
                ucfVar = new ucf<>(ww5.bufferSize());
            } while (!fra.a(this.F, null, ucfVar));
            return ucfVar;
        }

        public void e(a<T, R>.C0460a c0460a, Throwable th) {
            this.e.delete(c0460a);
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.b) {
                this.H.cancel();
                this.e.dispose();
            } else if (this.c != Integer.MAX_VALUE) {
                this.H.request(1L);
            }
            this.f.decrementAndGet();
            b();
        }

        /* JADX WARN: Code duplicated, block: B:34:0x007a  */
        /* JADX WARN: Code duplicated, block: B:40:0x008e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public void f(a<T, R>.C0460a c0460a, R r) {
            ucf<R> ucfVarD;
            this.e.delete(c0460a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.f.decrementAndGet() == 0;
                    if (this.d.get() != 0) {
                        this.a.onNext(r);
                        ucf<R> ucfVar = this.F.get();
                        if (z && (ucfVar == null || ucfVar.isEmpty())) {
                            Throwable thTerminate = this.m.terminate();
                            if (thTerminate != null) {
                                this.a.onError(thTerminate);
                                return;
                            } else {
                                this.a.onComplete();
                                return;
                            }
                        }
                        xm0.produced(this.d, 1L);
                        if (this.c != Integer.MAX_VALUE) {
                            this.H.request(1L);
                        }
                    } else {
                        ucf<R> ucfVarD2 = d();
                        synchronized (ucfVarD2) {
                            ucfVarD2.offer(r);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    ucfVarD = d();
                    synchronized (ucfVarD) {
                        ucfVarD.offer(r);
                    }
                    this.f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                ucfVarD = d();
                synchronized (ucfVarD) {
                    ucfVarD.offer(r);
                    this.f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            c();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f.decrementAndGet();
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.f.decrementAndGet();
            if (!this.m.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.b) {
                this.e.dispose();
            }
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                o2f o2fVar = (o2f) d3b.requireNonNull(this.C.apply(t), "The mapper returned a null SingleSource");
                this.f.getAndIncrement();
                C0460a c0460a = new C0460a();
                if (this.L || !this.e.add(c0460a)) {
                    return;
                }
                o2fVar.subscribe(c0460a);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.H.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.H, vofVar)) {
                this.H = vofVar;
                this.a.onSubscribe(this);
                int i = this.c;
                if (i == Integer.MAX_VALUE) {
                    vofVar.request(Long.MAX_VALUE);
                } else {
                    vofVar.request(i);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.d, j);
                b();
            }
        }
    }

    public k16(ww5<T> ww5Var, fm6<? super T, ? extends o2f<? extends R>> fm6Var, boolean z, int i) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = z;
        this.e = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e));
    }
}
