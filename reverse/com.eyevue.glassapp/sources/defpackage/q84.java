package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q84<T> extends d1 implements l1f<T>, yv9<T>, mh2 {
    private static final long serialVersionUID = 8924480688481408726L;
    public final tu2<? super T> d;

    public q84(v84 composite, tu2<? super T> onSuccess, tu2<? super Throwable> onError, k8 onComplete) {
        super(composite, onError, onComplete);
        this.d = onSuccess;
    }

    @Override // defpackage.l1f
    public void onSuccess(T t) {
        o84 o84Var = get();
        c94 c94Var = c94.DISPOSED;
        if (o84Var != c94Var) {
            lazySet(c94Var);
            try {
                this.d.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }
        a();
    }
}
