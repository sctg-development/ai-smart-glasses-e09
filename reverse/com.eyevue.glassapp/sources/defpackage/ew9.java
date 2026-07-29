package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ew9<T> extends c3<T, T> {
    public final fm6<? super Throwable, ? extends T> b;

    public static final class a<T> implements zv9<T>, p84 {
        public final zv9<? super T> a;
        public final fm6<? super Throwable, ? extends T> b;
        public p84 c;

        public a(zv9<? super T> zv9Var, fm6<? super Throwable, ? extends T> fm6Var) {
            this.a = zv9Var;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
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
            try {
                this.a.onSuccess(d3b.requireNonNull(this.b.apply(th), "The valueSupplier returned a null value"));
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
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
            this.a.onSuccess(t);
        }
    }

    public ew9(ow9<T> ow9Var, fm6<? super Throwable, ? extends T> fm6Var) {
        super(ow9Var);
        this.b = fm6Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
