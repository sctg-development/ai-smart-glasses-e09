package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class mu9<T> extends fr9<T> implements sqf<T> {
    public final Callable<? extends T> a;

    public mu9(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // defpackage.sqf
    public T get() throws Exception {
        return this.a.call();
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> yv9Var) {
        o84 o84VarEmpty = o84.empty();
        yv9Var.onSubscribe(o84VarEmpty);
        if (o84VarEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.a.call();
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            if (tCall == null) {
                yv9Var.onComplete();
            } else {
                yv9Var.onSuccess(tCall);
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
