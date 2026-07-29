package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j8b<T, R> extends w3<T, R> {
    public final im6<? super T, ? extends nw9<? extends R>> b;
    public final boolean c;

    public static final class a<T, R> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = 8600231336733376951L;
        public o84 C;
        public volatile boolean F;
        public final wgb<? super R> a;
        public final boolean b;
        public final im6<? super T, ? extends nw9<? extends R>> f;
        public final wm2 c = new wm2();
        public final mb0 e = new mb0();
        public final AtomicInteger d = new AtomicInteger(1);
        public final AtomicReference<tcf<R>> m = new AtomicReference<>();

        /* JADX INFO: renamed from: j8b$a$a, reason: collision with other inner class name */
        public final class C0439a extends AtomicReference<o84> implements yv9<R>, o84 {
            private static final long serialVersionUID = -502562646270949838L;

            public C0439a() {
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
                a.this.e(this);
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                a.this.f(this, e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(R value) {
                a.this.g(this, value);
            }
        }

        public a(wgb<? super R> actual, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayErrors) {
            this.a = actual;
            this.f = mapper;
            this.b = delayErrors;
        }

        public void a() {
            tcf<R> tcfVar = this.m.get();
            if (tcfVar != null) {
                tcfVar.clear();
            }
        }

        public void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        public void c() {
            wgb<? super R> wgbVar = this.a;
            AtomicInteger atomicInteger = this.d;
            AtomicReference<tcf<R>> atomicReference = this.m;
            int iAddAndGet = 1;
            while (!this.F) {
                if (!this.b && this.e.get() != null) {
                    a();
                    this.e.tryTerminateConsumer(wgbVar);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                tcf<R> tcfVar = atomicReference.get();
                a06 a06VarPoll = tcfVar != null ? tcfVar.poll() : null;
                boolean z2 = a06VarPoll == null;
                if (z && z2) {
                    this.e.tryTerminateConsumer(wgbVar);
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    wgbVar.onNext(a06VarPoll);
                }
            }
            a();
        }

        public tcf<R> d() {
            tcf<R> tcfVar = this.m.get();
            if (tcfVar != null) {
                return tcfVar;
            }
            tcf<R> tcfVar2 = new tcf<>(c4b.bufferSize());
            return fra.a(this.m, null, tcfVar2) ? tcfVar2 : this.m.get();
        }

        @Override // defpackage.o84
        public void dispose() {
            this.F = true;
            this.C.dispose();
            this.c.dispose();
            this.e.tryTerminateAndReport();
        }

        public void e(a<T, R>.C0439a inner) {
            this.c.delete(inner);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.d.decrementAndGet() == 0;
                    tcf<R> tcfVar = this.m.get();
                    if (z && (tcfVar == null || tcfVar.isEmpty())) {
                        this.e.tryTerminateConsumer(this.a);
                        return;
                    } else {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        c();
                        return;
                    }
                }
            }
            this.d.decrementAndGet();
            b();
        }

        public void f(a<T, R>.C0439a inner, Throwable e) {
            this.c.delete(inner);
            if (this.e.tryAddThrowableOrReport(e)) {
                if (!this.b) {
                    this.C.dispose();
                    this.c.dispose();
                }
                this.d.decrementAndGet();
                b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0042  */
        /* JADX WARN: Code duplicated, block: B:25:0x0056 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public void g(a<T, R>.C0439a inner, R value) {
            tcf<R> tcfVarD;
            this.c.delete(inner);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.a.onNext(value);
                    boolean z = this.d.decrementAndGet() == 0;
                    tcf<R> tcfVar = this.m.get();
                    if (z && (tcfVar == null || tcfVar.isEmpty())) {
                        this.e.tryTerminateConsumer(this.a);
                        return;
                    } else if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    tcfVarD = d();
                    synchronized (tcfVarD) {
                        tcfVarD.offer(value);
                    }
                    this.d.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                tcfVarD = d();
                synchronized (tcfVarD) {
                    tcfVarD.offer(value);
                    this.d.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            c();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.d.decrementAndGet();
            b();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.d.decrementAndGet();
            if (this.e.tryAddThrowableOrReport(t)) {
                if (!this.b) {
                    this.c.dispose();
                }
                b();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            try {
                nw9<? extends R> nw9VarApply = this.f.apply(t);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                this.d.getAndIncrement();
                C0439a c0439a = new C0439a();
                if (this.F || !this.c.add(c0439a)) {
                    return;
                }
                nw9Var.subscribe(c0439a);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.C.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.C, d)) {
                this.C = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public j8b(deb<T> source, im6<? super T, ? extends nw9<? extends R>> mapper, boolean delayError) {
        super(source);
        this.b = mapper;
        this.c = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
