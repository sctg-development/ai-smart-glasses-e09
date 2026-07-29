package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zw9<T, U> extends c3<T, T> {
    public final p1d<U> b;

    public static final class a<T, U> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = -2187421758664251153L;
        public final zv9<? super T> a;
        public final C0826a<U> b = new C0826a<>(this);

        /* JADX INFO: renamed from: zw9$a$a, reason: collision with other inner class name */
        public static final class C0826a<U> extends AtomicReference<vof> implements v76<U> {
            private static final long serialVersionUID = -1266041316834525931L;
            public final a<?, U> a;

            public C0826a(a<?, U> aVar) {
                this.a = aVar;
            }

            @Override // defpackage.oof
            public void onComplete() {
                this.a.a();
            }

            @Override // defpackage.oof
            public void onError(Throwable th) {
                this.a.b(th);
            }

            @Override // defpackage.oof
            public void onNext(Object obj) {
                cpf.cancel(this);
                this.a.a();
            }

            @Override // defpackage.v76, defpackage.oof
            public void onSubscribe(vof vofVar) {
                cpf.setOnce(this, vofVar, Long.MAX_VALUE);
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
            cpf.cancel(this.b);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            cpf.cancel(this.b);
            d94 d94Var = d94.DISPOSED;
            if (getAndSet(d94Var) != d94Var) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            cpf.cancel(this.b);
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
            cpf.cancel(this.b);
            d94 d94Var = d94.DISPOSED;
            if (getAndSet(d94Var) != d94Var) {
                this.a.onSuccess(t);
            }
        }
    }

    public zw9(ow9<T> ow9Var, p1d<U> p1dVar) {
        super(ow9Var);
        this.b = p1dVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        a aVar = new a(zv9Var);
        zv9Var.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
