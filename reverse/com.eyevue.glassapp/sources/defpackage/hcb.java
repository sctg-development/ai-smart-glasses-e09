package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hcb<T> extends c4b<T> {
    public final qr2<T> a;
    public final int b;
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public a f;

    public static final class a extends AtomicReference<o84> implements Runnable, tu2<o84> {
        private static final long serialVersionUID = -4552101107598366241L;
        public final hcb<?> a;
        public o84 b;
        public long c;
        public boolean d;
        public boolean e;

        public a(hcb<?> parent) {
            this.a = parent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c(this);
        }

        @Override // defpackage.tu2
        public void accept(o84 t) {
            c94.replace(this, t);
            synchronized (this.a) {
                try {
                    if (this.e) {
                        this.a.a.reset();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b<T> extends AtomicBoolean implements wgb<T>, o84 {
        private static final long serialVersionUID = -7419642935409022375L;
        public final wgb<? super T> a;
        public final hcb<T> b;
        public final a c;
        public o84 d;

        public b(wgb<? super T> downstream, hcb<T> parent, a connection) {
            this.a = downstream;
            this.b = parent;
            this.c = connection;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
            if (compareAndSet(false, true)) {
                this.b.a(this.c);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.b.b(this.c);
                this.a.onComplete();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (!compareAndSet(false, true)) {
                dxd.onError(t);
            } else {
                this.b.b(this.c);
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public hcb(qr2<T> source) {
        this(source, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public void a(a rc) {
        synchronized (this) {
            try {
                a aVar = this.f;
                if (aVar != null && aVar == rc) {
                    long j = rc.c - 1;
                    rc.c = j;
                    if (j == 0 && rc.d) {
                        if (this.c == 0) {
                            c(rc);
                            return;
                        }
                        che cheVar = new che();
                        rc.b = cheVar;
                        cheVar.replace(this.e.scheduleDirect(rc, this.c, this.d));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(a rc) {
        synchronized (this) {
            try {
                if (this.f == rc) {
                    o84 o84Var = rc.b;
                    if (o84Var != null) {
                        o84Var.dispose();
                        rc.b = null;
                    }
                    long j = rc.c - 1;
                    rc.c = j;
                    if (j == 0) {
                        this.f = null;
                        this.a.reset();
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
                if (rc.c == 0 && rc == this.f) {
                    this.f = null;
                    o84 o84Var = rc.get();
                    c94.dispose(rc);
                    if (o84Var == null) {
                        rc.e = true;
                    } else {
                        this.a.reset();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a aVar;
        boolean z;
        o84 o84Var;
        synchronized (this) {
            try {
                aVar = this.f;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f = aVar;
                }
                long j = aVar.c;
                if (j == 0 && (o84Var = aVar.b) != null) {
                    o84Var.dispose();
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
        this.a.subscribe(new b(observer, this, aVar));
        if (z) {
            this.a.connect(aVar);
        }
    }

    public hcb(qr2<T> source, int n, long timeout, TimeUnit unit, e6e scheduler) {
        this.a = source;
        this.b = n;
        this.c = timeout;
        this.d = unit;
        this.e = scheduler;
    }
}
