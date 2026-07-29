package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vu9<T> extends gr9<T> implements y47<T> {
    public final o2f<T> a;

    public static final class a<T> implements m1f<T>, p84 {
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

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = d94.DISPOSED;
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.b = d94.DISPOSED;
            this.a.onSuccess(t);
        }
    }

    public vu9(o2f<T> o2fVar) {
        this.a = o2fVar;
    }

    @Override // defpackage.y47
    public o2f<T> source() {
        return this.a;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var));
    }
}
