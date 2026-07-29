package defpackage;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cx9<T, U> extends c3<T, T> {
    public final ow9<U> b;
    public final ow9<? extends T> c;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T> {
        private static final long serialVersionUID = 8663801314800248617L;
        public final zv9<? super T> a;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public static final class b<T, U> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = -5955289211445418871L;
        public final zv9<? super T> a;
        public final c<T, U> b = new c<>(this);
        public final ow9<? extends T> c;
        public final a<T> d;

        public b(zv9<? super T> zv9Var, ow9<? extends T> ow9Var) {
            this.a = zv9Var;
            this.c = ow9Var;
            this.d = ow9Var != null ? new a<>(zv9Var) : null;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            d94.dispose(this.b);
            a<T> aVar = this.d;
            if (aVar != null) {
                d94.dispose(aVar);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            d94.dispose(this.b);
            d94 d94Var = d94.DISPOSED;
            if (getAndSet(d94Var) != d94Var) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            d94.dispose(this.b);
            d94 d94Var = d94.DISPOSED;
            if (getAndSet(d94Var) != d94Var) {
                this.a.onError(th);
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            d94.dispose(this.b);
            d94 d94Var = d94.DISPOSED;
            if (getAndSet(d94Var) != d94Var) {
                this.a.onSuccess(t);
            }
        }

        public void otherComplete() {
            if (d94.dispose(this)) {
                ow9<? extends T> ow9Var = this.c;
                if (ow9Var == null) {
                    this.a.onError(new TimeoutException());
                } else {
                    ow9Var.subscribe(this.d);
                }
            }
        }

        public void otherError(Throwable th) {
            if (d94.dispose(this)) {
                this.a.onError(th);
            } else {
                exd.onError(th);
            }
        }
    }

    public static final class c<T, U> extends AtomicReference<p84> implements zv9<Object> {
        private static final long serialVersionUID = 8663801314800248617L;
        public final b<T, U> a;

        public c(b<T, U> bVar) {
            this.a = bVar;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.otherComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.otherError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(Object obj) {
            this.a.otherComplete();
        }
    }

    public cx9(ow9<T> ow9Var, ow9<U> ow9Var2, ow9<? extends T> ow9Var3) {
        super(ow9Var);
        this.b = ow9Var2;
        this.c = ow9Var3;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        b bVar = new b(zv9Var, this.c);
        zv9Var.onSubscribe(bVar);
        this.b.subscribe(bVar.b);
        this.a.subscribe(bVar);
    }
}
