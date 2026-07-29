package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pt9<T, U, R> extends c3<T, R> {
    public final fm6<? super T, ? extends ow9<? extends U>> b;
    public final fz0<? super T, ? super U, ? extends R> c;

    public static final class a<T, U, R> implements zv9<T>, p84 {
        public final fm6<? super T, ? extends ow9<? extends U>> a;
        public final C0606a<T, U, R> b;

        /* JADX INFO: renamed from: pt9$a$a, reason: collision with other inner class name */
        public static final class C0606a<T, U, R> extends AtomicReference<p84> implements zv9<U> {
            private static final long serialVersionUID = -2897979525538174559L;
            public final zv9<? super R> a;
            public final fz0<? super T, ? super U, ? extends R> b;
            public T c;

            public C0606a(zv9<? super R> zv9Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
                this.a = zv9Var;
                this.b = fz0Var;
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
            public void onSuccess(U u) {
                T t = this.c;
                this.c = null;
                try {
                    this.a.onSuccess(d3b.requireNonNull(this.b.apply(t, u), "The resultSelector returned a null value"));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.a.onError(th);
                }
            }
        }

        public a(zv9<? super R> zv9Var, fm6<? super T, ? extends ow9<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
            this.b = new C0606a<>(zv9Var, fz0Var);
            this.a = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.b);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.b.get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this.b, p84Var)) {
                this.b.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ow9 ow9Var = (ow9) d3b.requireNonNull(this.a.apply(t), "The mapper returned a null MaybeSource");
                if (d94.replace(this.b, null)) {
                    C0606a<T, U, R> c0606a = this.b;
                    c0606a.c = t;
                    ow9Var.subscribe(c0606a);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.b.a.onError(th);
            }
        }
    }

    public pt9(ow9<T> ow9Var, fm6<? super T, ? extends ow9<? extends U>> fm6Var, fz0<? super T, ? super U, ? extends R> fz0Var) {
        super(ow9Var);
        this.b = fm6Var;
        this.c = fz0Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b, this.c));
    }
}
