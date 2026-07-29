package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class cv9<T> extends ie2 implements oo6<T> {
    public final ow9<T> a;

    public static final class a<T> implements zv9<T>, p84 {
        public final nh2 a;
        public p84 b;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
            this.b = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b = d94.DISPOSED;
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.b = d94.DISPOSED;
            this.a.onComplete();
        }
    }

    public cv9(ow9<T> ow9Var) {
        this.a = ow9Var;
    }

    @Override // defpackage.oo6
    public gr9<T> fuseToMaybe() {
        return exd.onAssembly(new av9(this.a));
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
