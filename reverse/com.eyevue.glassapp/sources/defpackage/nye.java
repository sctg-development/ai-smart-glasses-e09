package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@b55
public final class nye<T, R> extends gr9<R> {
    public final pxe<T> a;
    public final fm6<? super T, pza<R>> b;

    public static final class a<T, R> implements m1f<T>, p84 {
        public final zv9<? super R> a;
        public final fm6<? super T, pza<R>> b;
        public p84 c;

        public a(zv9<? super R> zv9Var, fm6<? super T, pza<R>> fm6Var) {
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

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            try {
                pza pzaVar = (pza) d3b.requireNonNull(this.b.apply(t), "The selector returned a null Notification");
                if (pzaVar.isOnNext()) {
                    this.a.onSuccess((Object) pzaVar.getValue());
                } else if (pzaVar.isOnComplete()) {
                    this.a.onComplete();
                } else {
                    this.a.onError(pzaVar.getError());
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public nye(pxe<T> pxeVar, fm6<? super T, pza<R>> fm6Var) {
        this.a = pxeVar;
        this.b = fm6Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
