package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class nu9<T> extends gr9<T> implements Callable<T> {
    public final Callable<? extends T> a;

    public nu9(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return this.a.call();
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        p84 p84VarEmpty = s94.empty();
        zv9Var.onSubscribe(p84VarEmpty);
        if (p84VarEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.a.call();
            if (p84VarEmpty.isDisposed()) {
                return;
            }
            if (tCall == null) {
                zv9Var.onComplete();
            } else {
                zv9Var.onSuccess(tCall);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (p84VarEmpty.isDisposed()) {
                exd.onError(th);
            } else {
                zv9Var.onError(th);
            }
        }
    }
}
