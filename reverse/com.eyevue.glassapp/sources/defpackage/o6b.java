package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class o6b<T> extends x3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final d6e d;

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
            if (this.d.compareAndSet(false, true)) {
                this.c.a(this.b, this.a, this);
            }
        }

        public void setResource(p84 p84Var) {
            d94.replace(this, p84Var);
        }
    }

    public static final class b<T> implements vgb<T>, p84 {
        public boolean C;
        public final vgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public p84 e;
        public p84 f;
        public volatile long m;

        public b(vgb<? super T> vgbVar, long j, TimeUnit timeUnit, d6e.c cVar) {
            this.a = vgbVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        public void a(long j, T t, a<T> aVar) {
            if (j == this.m) {
                this.a.onNext(t);
                aVar.dispose();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e.dispose();
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                aVar.run();
            }
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            p84 p84Var = this.f;
            if (p84Var != null) {
                p84Var.dispose();
            }
            this.C = true;
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.vgb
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

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public o6b(eeb<T> eebVar, long j, TimeUnit timeUnit, d6e d6eVar) {
        super(eebVar);
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new b(new pie(vgbVar), this.b, this.c, this.d.createWorker()));
    }
}
