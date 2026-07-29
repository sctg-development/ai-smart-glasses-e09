package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ou9<T> extends gr9<T> implements q47 {
    public final ai2 a;

    public static final class a<T> implements nh2, p84 {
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

        @Override // defpackage.nh2
        public void onComplete() {
            this.b = d94.DISPOSED;
            this.a.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.b = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ou9(ai2 ai2Var) {
        this.a = ai2Var;
    }

    @Override // defpackage.q47
    public ai2 source() {
        return this.a;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var));
    }
}
