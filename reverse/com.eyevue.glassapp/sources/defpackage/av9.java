package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class av9<T> extends c3<T, T> {

    public static final class a<T> implements zv9<T>, p84 {
        public final zv9<? super T> a;
        public p84 b;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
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

    public av9(ow9<T> ow9Var) {
        super(ow9Var);
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var));
    }
}
