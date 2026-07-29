package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ps9<T> extends c3<T, T> {
    public final su2<? super T> b;

    public static final class a<T> implements zv9<T>, p84 {
        public final zv9<? super T> a;
        public final su2<? super T> b;
        public p84 c;

        public a(zv9<? super T> zv9Var, su2<? super T> su2Var) {
            this.a = zv9Var;
            this.b = su2Var;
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
            this.a.onSuccess(t);
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
        }
    }

    public ps9(ow9<T> ow9Var, su2<? super T> su2Var) {
        super(ow9Var);
        this.b = su2Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
