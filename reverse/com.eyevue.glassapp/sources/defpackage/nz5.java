package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class nz5<T> extends m1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final e6e e;

    public static final class a<T> extends AtomicReference<o84> implements Runnable, o84 {
        private static final long serialVersionUID = 6812032969491025141L;
        public final T a;
        public final long b;
        public final b<T> c;
        public final AtomicBoolean d = new AtomicBoolean();

        public a(T value, long idx, b<T> parent) {
            this.a = value;
            this.b = idx;
            this.c = parent;
        }

        public void a() {
            if (this.d.compareAndSet(false, true)) {
                this.c.a(this.b, this.a, this);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == c94.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }

        public void setResource(o84 d) {
            c94.replace(this, d);
        }
    }

    public static final class b<T> extends AtomicLong implements u76<T>, vof {
        private static final long serialVersionUID = -9102637559663639004L;
        public boolean C;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public vof e;
        public o84 f;
        public volatile long m;

        public b(oof<? super T> actual, long timeout, TimeUnit unit, e6e.c worker) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
        }

        public void a(long idx, T t, a<T> emitter) {
            if (idx == this.m) {
                if (get() == 0) {
                    cancel();
                    this.a.onError(new qfa("Could not deliver value due to lack of requests"));
                } else {
                    this.a.onNext(t);
                    wm0.produced(this, 1L);
                    emitter.dispose();
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.e.cancel();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            o84 o84Var = this.f;
            if (o84Var != null) {
                o84Var.dispose();
            }
            a aVar = (a) o84Var;
            if (aVar != null) {
                aVar.a();
            }
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.C = true;
            o84 o84Var = this.f;
            if (o84Var != null) {
                o84Var.dispose();
            }
            this.a.onError(t);
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            long j = this.m + 1;
            this.m = j;
            o84 o84Var = this.f;
            if (o84Var != null) {
                o84Var.dispose();
            }
            a aVar = new a(t, j, this);
            this.f = aVar;
            aVar.setResource(this.d.schedule(aVar, this.b, this.c));
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }
    }

    public nz5(vw5<T> source, long timeout, TimeUnit unit, e6e scheduler) {
        super(source);
        this.c = timeout;
        this.d = unit;
        this.e = scheduler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new b(new wie(s), this.c, this.d, this.e.createWorker()));
    }
}
