package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class xu9<T> extends fr9<T> implements sqf<T> {
    public final sqf<? extends T> a;

    public xu9(sqf<? extends T> supplier) {
        this.a = supplier;
    }

    @Override // defpackage.sqf
    public T get() throws Throwable {
        return this.a.get();
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> yv9Var) {
        o84 o84VarEmpty = o84.empty();
        yv9Var.onSubscribe(o84VarEmpty);
        if (o84VarEmpty.isDisposed()) {
            return;
        }
        try {
            T t = this.a.get();
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            if (t == null) {
                yv9Var.onComplete();
            } else {
                yv9Var.onSuccess(t);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (o84VarEmpty.isDisposed()) {
                dxd.onError(th);
            } else {
                yv9Var.onError(th);
            }
        }
    }
}
