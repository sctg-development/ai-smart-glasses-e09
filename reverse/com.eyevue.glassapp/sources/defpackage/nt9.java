package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class nt9<T> extends gr9<T> {
    public final o2f<T> a;
    public final sqc<? super T> b;

    public static final class a<T> implements m1f<T>, p84 {
        public final zv9<? super T> a;
        public final sqc<? super T> b;
        public p84 c;

        public a(zv9<? super T> zv9Var, sqc<? super T> sqcVar) {
            this.a = zv9Var;
            this.b = sqcVar;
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
                if (this.b.test(t)) {
                    this.a.onSuccess(t);
                } else {
                    this.a.onComplete();
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public nt9(o2f<T> o2fVar, sqc<? super T> sqcVar) {
        this.a = o2fVar;
        this.b = sqcVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
