package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class v56<T> extends vw5<T> {
    public final or2<T> b;
    public final int c;
    public final long d;
    public final TimeUnit e;
    public final e6e f;
    public a m;

    public static final class a extends AtomicReference<o84> implements Runnable, tu2<o84> {
        private static final long serialVersionUID = -4552101107598366241L;
        public final v56<?> a;
        public o84 b;
        public long c;
        public boolean d;
        public boolean e;

        public a(v56<?> parent) {
            this.a = parent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d(this);
        }

        @Override // defpackage.tu2
        public void accept(o84 t) {
            c94.replace(this, t);
            synchronized (this.a) {
                try {
                    if (this.e) {
                        this.a.b.reset();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b<T> extends AtomicBoolean implements u76<T>, vof {
        private static final long serialVersionUID = -7419642935409022375L;
        public final oof<? super T> a;
        public final v56<T> b;
        public final a c;
        public vof d;

        public b(oof<? super T> actual, v56<T> parent, a connection) {
            this.a = actual;
            this.b = parent;
            this.c = connection;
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
                this.b.c(this.c);
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (!compareAndSet(false, true)) {
                dxd.onError(t);
            } else {
                this.b.c(this.c);
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.d.request(n);
        }
    }

    public v56(or2<T> source) {
        this(source, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public void b(a rc) {
        synchronized (this) {
            try {
                a aVar = this.m;
                if (aVar != null && aVar == rc) {
                    long j = rc.c - 1;
                    rc.c = j;
                    if (j == 0 && rc.d) {
                        if (this.d == 0) {
                            d(rc);
                            return;
                        }
                        che cheVar = new che();
                        rc.b = cheVar;
                        cheVar.replace(this.f.scheduleDirect(rc, this.d, this.e));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(a rc) {
        synchronized (this) {
            try {
                if (this.m == rc) {
                    o84 o84Var = rc.b;
                    if (o84Var != null) {
                        o84Var.dispose();
                        rc.b = null;
                    }
                    long j = rc.c - 1;
                    rc.c = j;
                    if (j == 0) {
                        this.m = null;
                        this.b.reset();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(a rc) {
        synchronized (this) {
            try {
                if (rc.c == 0 && rc == this.m) {
                    this.m = null;
                    o84 o84Var = rc.get();
                    c94.dispose(rc);
                    if (o84Var == null) {
                        rc.e = true;
                    } else {
                        this.b.reset();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        a aVar;
        boolean z;
        o84 o84Var;
        synchronized (this) {
            try {
                aVar = this.m;
                if (aVar == null) {
                    aVar = new a(this);
                    this.m = aVar;
                }
                long j = aVar.c;
                if (j == 0 && (o84Var = aVar.b) != null) {
                    o84Var.dispose();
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
        this.b.subscribe((u76) new b(s, this, aVar));
        if (z) {
            this.b.connect(aVar);
        }
    }

    public v56(or2<T> source, int n, long timeout, TimeUnit unit, e6e scheduler) {
        this.b = source;
        this.c = n;
        this.d = timeout;
        this.e = unit;
        this.f = scheduler;
    }
}
