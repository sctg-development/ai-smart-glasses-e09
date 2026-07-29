package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h16<T, R> extends m1<T, R> {
    public final im6<? super T, ? extends nw9<? extends R>> c;
    public final boolean d;
    public final int e;

    public static final class a<T, R> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = 8600231336733376951L;
        public final im6<? super T, ? extends nw9<? extends R>> C;
        public vof H;
        public volatile boolean L;
        public final oof<? super R> a;
        public final boolean b;
        public final int c;
        public final AtomicLong d = new AtomicLong();
        public final wm2 e = new wm2();
        public final mb0 m = new mb0();
        public final AtomicInteger f = new AtomicInteger(1);
        public final AtomicReference<tcf<R>> F = new AtomicReference<>();

        /* JADX INFO: renamed from: h16$a$a, reason: collision with other inner class name */
        public final class C0385a extends AtomicReference<o84> implements yv9<R>, o84 {
            private static final long serialVersionUID = -502562646270949838L;

            public C0385a() {
            }

            @Override // defpackage.o84
            public void dispose() {
                c94.dispose(this);
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return c94.isDisposed(get());
            }

            @Override // defpackage.yv9
            public void onComplete() {
                a.this.f(this);
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                a.this.g(this, e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(R value) {
                a.this.h(this, value);
            }
        }

        public a(oof<? super R> actual, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors, int maxConcurrency) {
            this.a = actual;
            this.C = mapper;
            this.b = delayErrors;
            this.c = maxConcurrency;
        }

        public static boolean a(boolean d, tcf<?> q) {
            return d && (q == null || q.isEmpty());
        }

        public void b() {
            tcf<R> tcfVar = this.F.get();
            if (tcfVar != null) {
                tcfVar.clear();
            }
        }

        public void c() {
            if (getAndIncrement() == 0) {
                d();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.L = true;
            this.H.cancel();
            this.e.dispose();
            this.m.tryTerminateAndReport();
        }

        public void d() {
            oof<? super R> oofVar = this.a;
            AtomicInteger atomicInteger = this.f;
            AtomicReference<tcf<R>> atomicReference = this.F;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (this.L) {
                        b();
                        return;
                    }
                    if (!this.b && this.m.get() != null) {
                        b();
                        this.m.tryTerminateConsumer(oofVar);
                        return;
                    }
                    boolean z = atomicInteger.get() == 0;
                    tcf<R> tcfVar = atomicReference.get();
                    a06 a06VarPoll = tcfVar != null ? tcfVar.poll() : null;
                    boolean z2 = a06VarPoll == null;
                    if (z && z2) {
                        this.m.tryTerminateConsumer(oofVar);
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        oofVar.onNext(a06VarPoll);
                        j2++;
                    }
                }
                if (j2 == j) {
                    if (this.L) {
                        b();
                        return;
                    }
                    if (!this.b && this.m.get() != null) {
                        b();
                        this.m.tryTerminateConsumer(oofVar);
                        return;
                    }
                    boolean z3 = atomicInteger.get() == 0;
                    tcf<R> tcfVar2 = atomicReference.get();
                    boolean z4 = tcfVar2 == null || tcfVar2.isEmpty();
                    if (z3 && z4) {
                        this.m.tryTerminateConsumer(oofVar);
                        return;
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.d, j2);
                    if (this.c != Integer.MAX_VALUE) {
                        this.H.request(j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public tcf<R> e() {
            tcf<R> tcfVar = this.F.get();
            if (tcfVar != null) {
                return tcfVar;
            }
            tcf<R> tcfVar2 = new tcf<>(vw5.bufferSize());
            return fra.a(this.F, null, tcfVar2) ? tcfVar2 : this.F.get();
        }

        public void f(a<T, R>.C0385a inner) {
            this.e.delete(inner);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    if (a(this.f.decrementAndGet() == 0, this.F.get())) {
                        this.m.tryTerminateConsumer(this.a);
                        return;
                    }
                    if (this.c != Integer.MAX_VALUE) {
                        this.H.request(1L);
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    d();
                    return;
                }
            }
            this.f.decrementAndGet();
            if (this.c != Integer.MAX_VALUE) {
                this.H.request(1L);
            }
            c();
        }

        public void g(a<T, R>.C0385a inner, Throwable e) {
            this.e.delete(inner);
            if (this.m.tryAddThrowableOrReport(e)) {
                if (!this.b) {
                    this.H.cancel();
                    this.e.dispose();
                } else if (this.c != Integer.MAX_VALUE) {
                    this.H.request(1L);
                }
                this.f.decrementAndGet();
                c();
            }
        }

        /* JADX WARN: Code duplicated, block: B:28:0x006a  */
        /* JADX WARN: Code duplicated, block: B:34:0x007e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public void h(a<T, R>.C0385a inner, R value) {
            tcf<R> tcfVarE;
            this.e.delete(inner);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.f.decrementAndGet() == 0;
                    if (this.d.get() != 0) {
                        this.a.onNext(value);
                        if (a(z, this.F.get())) {
                            this.m.tryTerminateConsumer(this.a);
                            return;
                        } else {
                            wm0.produced(this.d, 1L);
                            if (this.c != Integer.MAX_VALUE) {
                                this.H.request(1L);
                            }
                        }
                    } else {
                        tcf<R> tcfVarE2 = e();
                        synchronized (tcfVarE2) {
                            tcfVarE2.offer(value);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    tcfVarE = e();
                    synchronized (tcfVarE) {
                        tcfVarE.offer(value);
                    }
                    this.f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                tcfVarE = e();
                synchronized (tcfVarE) {
                    tcfVarE.offer(value);
                    this.f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            d();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f.decrementAndGet();
            c();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.f.decrementAndGet();
            if (this.m.tryAddThrowableOrReport(t)) {
                if (!this.b) {
                    this.e.dispose();
                }
                c();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            try {
                nw9<? extends R> nw9VarApply = this.C.apply(t);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                this.f.getAndIncrement();
                C0385a c0385a = new C0385a();
                if (this.L || !this.e.add(c0385a)) {
                    return;
                }
                nw9Var.subscribe(c0385a);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.H.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.H, s)) {
                this.H = s;
                this.a.onSubscribe(this);
                int i = this.c;
                if (i == Integer.MAX_VALUE) {
                    s.request(Long.MAX_VALUE);
                } else {
                    s.request(i);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.d, n);
                c();
            }
        }
    }

    public h16(vw5<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayError, int maxConcurrency) {
        super(source);
        this.c = mapper;
        this.d = delayError;
        this.e = maxConcurrency;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e));
    }
}
