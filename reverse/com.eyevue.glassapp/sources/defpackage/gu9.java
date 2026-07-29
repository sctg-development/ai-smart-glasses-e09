package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gu9<T, R> extends c3<T, R> {
    public final fm6<? super T, ? extends ow9<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = 4375739915521278546L;
        public final zv9<? super R> a;
        public final fm6<? super T, ? extends ow9<? extends R>> b;
        public p84 c;

        /* JADX INFO: renamed from: gu9$a$a, reason: collision with other inner class name */
        public final class C0380a implements zv9<R> {
            public C0380a() {
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a.this.a.onComplete();
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.a.onError(th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(a.this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(R r) {
                a.this.a.onSuccess(r);
            }
        }

        public a(zv9<? super R> zv9Var, fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
            this.a = zv9Var;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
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
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ow9 ow9Var = (ow9) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null MaybeSource");
                if (isDisposed()) {
                    return;
                }
                ow9Var.subscribe(new C0380a());
            } catch (Exception e) {
                ez4.throwIfFatal(e);
                this.a.onError(e);
            }
        }
    }

    public gu9(ow9<T> ow9Var, fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        super(ow9Var);
        this.b = fm6Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
