package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class nv9<T, R> extends c3<T, R> {
    public final fm6<? super T, ? extends R> b;

    public static final class a<T, R> implements zv9<T>, p84 {
        public final zv9<? super R> a;
        public final fm6<? super T, ? extends R> b;
        public p84 c;

        public a(zv9<? super R> zv9Var, fm6<? super T, ? extends R> fm6Var) {
            this.a = zv9Var;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            p84 p84Var = this.c;
            this.c = d94.DISPOSED;
            p84Var.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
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
                this.a.onSuccess(d3b.requireNonNull(this.b.apply(t), "The mapper returned a null item"));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public nv9(ow9<T> ow9Var, fm6<? super T, ? extends R> fm6Var) {
        super(ow9Var);
        this.b = fm6Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
