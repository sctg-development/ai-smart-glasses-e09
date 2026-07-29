package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class i8b<T, R> extends x3<T, R> {
    public final fm6<? super T, ? extends ow9<? extends R>> b;
    public final boolean c;

    public static final class a<T, R> extends AtomicInteger implements vgb<T>, p84 {
        private static final long serialVersionUID = 8600231336733376951L;
        public p84 C;
        public volatile boolean F;
        public final vgb<? super R> a;
        public final boolean b;
        public final fm6<? super T, ? extends ow9<? extends R>> f;
        public final xm2 c = new xm2();
        public final nb0 e = new nb0();
        public final AtomicInteger d = new AtomicInteger(1);
        public final AtomicReference<ucf<R>> m = new AtomicReference<>();

        /* JADX INFO: renamed from: i8b$a$a, reason: collision with other inner class name */
        public final class C0419a extends AtomicReference<p84> implements zv9<R>, p84 {
            private static final long serialVersionUID = -502562646270949838L;

            public C0419a() {
            }

            @Override // defpackage.p84
            public void dispose() {
                d94.dispose(this);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return d94.isDisposed(get());
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a.this.e(this);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.f(this, th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(R r) {
                a.this.g(this, r);
            }
        }

        public a(vgb<? super R> vgbVar, fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z) {
            this.a = vgbVar;
            this.f = fm6Var;
            this.b = z;
        }

        public void a() {
            ucf<R> ucfVar = this.m.get();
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
            vgb<? super R> vgbVar = this.a;
            AtomicInteger atomicInteger = this.d;
            AtomicReference<ucf<R>> atomicReference = this.m;
            int iAddAndGet = 1;
            while (!this.F) {
                if (!this.b && this.e.get() != null) {
                    Throwable thTerminate = this.e.terminate();
                    a();
                    vgbVar.onError(thTerminate);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                ucf<R> ucfVar = atomicReference.get();
                a06 a06VarPoll = ucfVar != null ? ucfVar.poll() : null;
                boolean z2 = a06VarPoll == null;
                if (z && z2) {
                    Throwable thTerminate2 = this.e.terminate();
                    if (thTerminate2 != null) {
                        vgbVar.onError(thTerminate2);
                        return;
                    } else {
                        vgbVar.onComplete();
                        return;
                    }
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    vgbVar.onNext(a06VarPoll);
                }
            }
            a();
        }

        public ucf<R> d() {
            ucf<R> ucfVar;
            do {
                ucf<R> ucfVar2 = this.m.get();
                if (ucfVar2 != null) {
                    return ucfVar2;
                }
                ucfVar = new ucf<>(Observable.bufferSize());
            } while (!fra.a(this.m, null, ucfVar));
            return ucfVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.F = true;
            this.C.dispose();
            this.c.dispose();
        }

        public void e(a<T, R>.C0419a c0419a) {
            this.c.delete(c0419a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.d.decrementAndGet() == 0;
                    ucf<R> ucfVar = this.m.get();
                    if (!z || (ucfVar != null && !ucfVar.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        c();
                        return;
                    } else {
                        Throwable thTerminate = this.e.terminate();
                        if (thTerminate != null) {
                            this.a.onError(thTerminate);
                            return;
                        } else {
                            this.a.onComplete();
                            return;
                        }
                    }
                }
            }
            this.d.decrementAndGet();
            b();
        }

        public void f(a<T, R>.C0419a c0419a, Throwable th) {
            this.c.delete(c0419a);
            if (!this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.b) {
                this.C.dispose();
                this.c.dispose();
            }
            this.d.decrementAndGet();
            b();
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public void g(a<T, R>.C0419a c0419a, R r) {
            ucf<R> ucfVarD;
            this.c.delete(c0419a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.a.onNext(r);
                    boolean z = this.d.decrementAndGet() == 0;
                    ucf<R> ucfVar = this.m.get();
                    if (z && (ucfVar == null || ucfVar.isEmpty())) {
                        Throwable thTerminate = this.e.terminate();
                        if (thTerminate != null) {
                            this.a.onError(thTerminate);
                            return;
                        } else {
                            this.a.onComplete();
                            return;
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
                    this.d.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                ucfVarD = d();
                synchronized (ucfVarD) {
                    ucfVarD.offer(r);
                    this.d.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            c();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.d.decrementAndGet();
            b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d.decrementAndGet();
            if (!this.e.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            if (!this.b) {
                this.c.dispose();
            }
            b();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            try {
                ow9 ow9Var = (ow9) d3b.requireNonNull(this.f.apply(t), "The mapper returned a null MaybeSource");
                this.d.getAndIncrement();
                C0419a c0419a = new C0419a();
                if (this.F || !this.c.add(c0419a)) {
                    return;
                }
                ow9Var.subscribe(c0419a);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.C.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.C, p84Var)) {
                this.C = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public i8b(eeb<T> eebVar, fm6<? super T, ? extends ow9<? extends R>> fm6Var, boolean z) {
        super(eebVar);
        this.b = fm6Var;
        this.c = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c));
    }
}
