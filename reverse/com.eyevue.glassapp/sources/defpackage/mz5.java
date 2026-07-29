package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class mz5<T> extends n1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final d6e e;

    public static final class a<T> extends AtomicReference<p84> implements Runnable, p84 {
        private static final long serialVersionUID = 6812032969491025141L;
        public final T a;
        public final long b;
        public final b<T> c;
        public final AtomicBoolean d = new AtomicBoolean();

        public a(T t, long j, b<T> bVar) {
            this.a = t;
            this.b = j;
            this.c = bVar;
        }

        public void a() {
            if (this.d.compareAndSet(false, true)) {
                this.c.a(this.b, this.a, this);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == d94.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }

        public void setResource(p84 p84Var) {
            d94.replace(this, p84Var);
        }
    }

    public static final class b<T> extends AtomicLong implements v76<T>, vof {
        private static final long serialVersionUID = -9102637559663639004L;
        public boolean C;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public vof e;
        public p84 f;
        public volatile long m;

        public b(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e.c cVar) {
            this.a = oofVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        public void a(long j, T t, a<T> aVar) {
            if (j == this.m) {
                if (get() == 0) {
                    cancel();
                    this.a.onError(new rfa("Could not deliver value due to lack of requests"));
                } else {
                    this.a.onNext(t);
                    xm0.produced(this, 1L);
                    aVar.dispose();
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
            p84 p84Var = this.f;
            if (p84Var != null) {
                p84Var.dispose();
            }
            a aVar = (a) p84Var;
            if (aVar != null) {
                aVar.a();
            }
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.C = true;
            p84 p84Var = this.f;
            if (p84Var != null) {
                p84Var.dispose();
            }
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            long j = this.m + 1;
            this.m = j;
            p84 p84Var = this.f;
            if (p84Var != null) {
                p84Var.dispose();
            }
            a aVar = new a(t, j, this);
            this.f = aVar;
            aVar.setResource(this.d.schedule(aVar, this.b, this.c));
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }
    }

    public mz5(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar) {
        super(ww5Var);
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new b(new vie(oofVar), this.c, this.d, this.e.createWorker()));
    }
}
