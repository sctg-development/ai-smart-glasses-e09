package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xw9<T, U> extends c3<T, T> {
    public final ow9<U> b;

    public static final class a<T, U> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = -2187421758664251153L;
        public final zv9<? super T> a;
        public final C0783a<U> b = new C0783a<>(this);

        /* JADX INFO: renamed from: xw9$a$a, reason: collision with other inner class name */
        public static final class C0783a<U> extends AtomicReference<p84> implements zv9<U> {
            private static final long serialVersionUID = -1266041316834525931L;
            public final a<?, U> a;

            public C0783a(a<?, U> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.b(th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(Object obj) {
                this.a.a();
            }
        }

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        public void a() {
            if (d94.dispose(this)) {
                this.a.onComplete();
            }
        }

        public void b(Throwable th) {
            if (d94.dispose(this)) {
                this.a.onError(th);
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            d94.dispose(this.b);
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
    }

    public xw9(ow9<T> ow9Var, ow9<U> ow9Var2) {
        super(ow9Var);
        this.b = ow9Var2;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        a aVar = new a(zv9Var);
        zv9Var.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
