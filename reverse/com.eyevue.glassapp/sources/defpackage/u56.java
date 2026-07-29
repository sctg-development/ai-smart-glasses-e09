package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class u56<T> extends ww5<T> {
    public final pr2<T> b;
    public final int c;
    public final long d;
    public final TimeUnit e;
    public final d6e f;
    public a m;

    public static final class a extends AtomicReference<p84> implements Runnable, su2<p84> {
        private static final long serialVersionUID = -4552101107598366241L;
        public final u56<?> a;
        public p84 b;
        public long c;
        public boolean d;
        public boolean e;

        public a(u56<?> u56Var) {
            this.a = u56Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.f(this);
        }

        @Override // defpackage.su2
        public void accept(p84 p84Var) throws Exception {
            d94.replace(this, p84Var);
            synchronized (this.a) {
                try {
                    if (this.e) {
                        ((dnd) this.a.b).resetIf(p84Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b<T> extends AtomicBoolean implements v76<T>, vof {
        private static final long serialVersionUID = -7419642935409022375L;
        public final oof<? super T> a;
        public final u56<T> b;
        public final a c;
        public vof d;

        public b(oof<? super T> oofVar, u56<T> u56Var, a aVar) {
            this.a = oofVar;
            this.b = u56Var;
            this.c = aVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
            if (compareAndSet(false, true)) {
                this.b.b(this.c);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.b.e(this.c);
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                this.b.e(this.c);
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.d.request(j);
        }
    }

    public u56(pr2<T> pr2Var) {
        this(pr2Var, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                a aVar2 = this.m;
                if (aVar2 != null && aVar2 == aVar) {
                    long j = aVar.c - 1;
                    aVar.c = j;
                    if (j == 0 && aVar.d) {
                        if (this.d == 0) {
                            f(aVar);
                            return;
                        }
                        dhe dheVar = new dhe();
                        aVar.b = dheVar;
                        dheVar.replace(this.f.scheduleDirect(aVar, this.d, this.e));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(a aVar) {
        p84 p84Var = aVar.b;
        if (p84Var != null) {
            p84Var.dispose();
            aVar.b = null;
        }
    }

    public void d(a aVar) {
        pr2<T> pr2Var = this.b;
        if (pr2Var instanceof p84) {
            ((p84) pr2Var).dispose();
        } else if (pr2Var instanceof dnd) {
            ((dnd) pr2Var).resetIf(aVar.get());
        }
    }

    public void e(a aVar) {
        synchronized (this) {
            try {
                if (this.b instanceof f56) {
                    a aVar2 = this.m;
                    if (aVar2 != null && aVar2 == aVar) {
                        this.m = null;
                        c(aVar);
                    }
                    long j = aVar.c - 1;
                    aVar.c = j;
                    if (j == 0) {
                        d(aVar);
                    }
                } else {
                    a aVar3 = this.m;
                    if (aVar3 != null && aVar3 == aVar) {
                        c(aVar);
                        long j2 = aVar.c - 1;
                        aVar.c = j2;
                        if (j2 == 0) {
                            this.m = null;
                            d(aVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(a aVar) {
        synchronized (this) {
            try {
                if (aVar.c == 0 && aVar == this.m) {
                    this.m = null;
                    p84 p84Var = aVar.get();
                    d94.dispose(aVar);
                    pr2<T> pr2Var = this.b;
                    if (pr2Var instanceof p84) {
                        ((p84) pr2Var).dispose();
                    } else if (pr2Var instanceof dnd) {
                        if (p84Var == null) {
                            aVar.e = true;
                        } else {
                            ((dnd) pr2Var).resetIf(p84Var);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar;
        boolean z;
        p84 p84Var;
        synchronized (this) {
            try {
                aVar = this.m;
                if (aVar == null) {
                    aVar = new a(this);
                    this.m = aVar;
                }
                long j = aVar.c;
                if (j == 0 && (p84Var = aVar.b) != null) {
                    p84Var.dispose();
                }
                long j2 = j + 1;
                aVar.c = j2;
                if (aVar.d || j2 != this.c) {
                    z = false;
                } else {
                    z = true;
                    aVar.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.subscribe((v76) new b(oofVar, this, aVar));
        if (z) {
            this.b.connect(aVar);
        }
    }

    public u56(pr2<T> pr2Var, int i, long j, TimeUnit timeUnit, d6e d6eVar) {
        this.b = pr2Var;
        this.c = i;
        this.d = j;
        this.e = timeUnit;
        this.f = d6eVar;
    }
}
