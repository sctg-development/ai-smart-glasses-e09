package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class p6b<T> extends w3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;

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
            if (this.d.compareAndSet(false, true)) {
                this.c.a(this.b, this.a, this);
            }
        }

        public void setResource(o84 d) {
            c94.replace(this, d);
        }
    }

    public static final class b<T> implements wgb<T>, o84 {
        public boolean C;
        public final wgb<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e.c d;
        public o84 e;
        public o84 f;
        public volatile long m;

        public b(wgb<? super T> actual, long timeout, TimeUnit unit, e6e.c worker) {
            this.a = actual;
            this.b = timeout;
            this.c = unit;
            this.d = worker;
        }

        public void a(long idx, T t, a<T> emitter) {
            if (idx == this.m) {
                this.a.onNext(t);
                emitter.dispose();
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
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
                aVar.run();
            }
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            o84 o84Var = this.f;
            if (o84Var != null) {
                o84Var.dispose();
            }
            this.C = true;
            this.a.onError(t);
            this.d.dispose();
        }

        @Override // defpackage.wgb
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public p6b(deb<T> source, long timeout, TimeUnit unit, e6e scheduler) {
        super(source);
        this.b = timeout;
        this.c = unit;
        this.d = scheduler;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new b(new oie(t), this.b, this.c, this.d.createWorker()));
    }
}
