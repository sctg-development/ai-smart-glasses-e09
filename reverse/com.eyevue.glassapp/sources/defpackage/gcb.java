package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gcb<T> extends Observable<T> {
    public final rr2<T> a;
    public final int b;
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public a f;

    public static final class a extends AtomicReference<p84> implements Runnable, su2<p84> {
        private static final long serialVersionUID = -4552101107598366241L;
        public final gcb<?> a;
        public p84 b;
        public long c;
        public boolean d;
        public boolean e;

        public a(gcb<?> gcbVar) {
            this.a = gcbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.e(this);
        }

        @Override // defpackage.su2
        public void accept(p84 p84Var) throws Exception {
            d94.replace(this, p84Var);
            synchronized (this.a) {
                try {
                    if (this.e) {
                        ((dnd) this.a.a).resetIf(p84Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b<T> extends AtomicBoolean implements vgb<T>, p84 {
        private static final long serialVersionUID = -7419642935409022375L;
        public final vgb<? super T> a;
        public final gcb<T> b;
        public final a c;
        public p84 d;

        public b(vgb<? super T> vgbVar, gcb<T> gcbVar, a aVar) {
            this.a = vgbVar;
            this.b = gcbVar;
            this.c = aVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.dispose();
            if (compareAndSet(false, true)) {
                this.b.a(this.c);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.b.d(this.c);
                this.a.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                this.b.d(this.c);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public gcb(rr2<T> rr2Var) {
        this(rr2Var, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public void a(a aVar) {
        synchronized (this) {
            try {
                a aVar2 = this.f;
                if (aVar2 != null && aVar2 == aVar) {
                    long j = aVar.c - 1;
                    aVar.c = j;
                    if (j == 0 && aVar.d) {
                        if (this.c == 0) {
                            e(aVar);
                            return;
                        }
                        dhe dheVar = new dhe();
                        aVar.b = dheVar;
                        dheVar.replace(this.e.scheduleDirect(aVar, this.c, this.d));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(a aVar) {
        p84 p84Var = aVar.b;
        if (p84Var != null) {
            p84Var.dispose();
            aVar.b = null;
        }
    }

    public void c(a aVar) {
        rr2<T> rr2Var = this.a;
        if (rr2Var instanceof p84) {
            ((p84) rr2Var).dispose();
        } else if (rr2Var instanceof dnd) {
            ((dnd) rr2Var).resetIf(aVar.get());
        }
    }

    public void d(a aVar) {
        synchronized (this) {
            try {
                if (this.a instanceof rbb) {
                    a aVar2 = this.f;
                    if (aVar2 != null && aVar2 == aVar) {
                        this.f = null;
                        b(aVar);
                    }
                    long j = aVar.c - 1;
                    aVar.c = j;
                    if (j == 0) {
                        c(aVar);
                    }
                } else {
                    a aVar3 = this.f;
                    if (aVar3 != null && aVar3 == aVar) {
                        b(aVar);
                        long j2 = aVar.c - 1;
                        aVar.c = j2;
                        if (j2 == 0) {
                            this.f = null;
                            c(aVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(a aVar) {
        synchronized (this) {
            try {
                if (aVar.c == 0 && aVar == this.f) {
                    this.f = null;
                    p84 p84Var = aVar.get();
                    d94.dispose(aVar);
                    rr2<T> rr2Var = this.a;
                    if (rr2Var instanceof p84) {
                        ((p84) rr2Var).dispose();
                    } else if (rr2Var instanceof dnd) {
                        if (p84Var == null) {
                            aVar.e = true;
                        } else {
                            ((dnd) rr2Var).resetIf(p84Var);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar;
        boolean z;
        p84 p84Var;
        synchronized (this) {
            try {
                aVar = this.f;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f = aVar;
                }
                long j = aVar.c;
                if (j == 0 && (p84Var = aVar.b) != null) {
                    p84Var.dispose();
                }
                long j2 = j + 1;
                aVar.c = j2;
                if (aVar.d || j2 != this.b) {
                    z = false;
                } else {
                    z = true;
                    aVar.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.subscribe(new b(vgbVar, this, aVar));
        if (z) {
            this.a.connect(aVar);
        }
    }

    public gcb(rr2<T> rr2Var, int i, long j, TimeUnit timeUnit, d6e d6eVar) {
        this.a = rr2Var;
        this.b = i;
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
    }
}
