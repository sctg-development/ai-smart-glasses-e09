package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class lu9<T> extends gr9<T> implements Callable<T> {
    public final j8 a;

    public lu9(j8 j8Var) {
        this.a = j8Var;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        this.a.run();
        return null;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        p84 p84VarEmpty = s94.empty();
        zv9Var.onSubscribe(p84VarEmpty);
        if (p84VarEmpty.isDisposed()) {
            return;
        }
        try {
            this.a.run();
            if (p84VarEmpty.isDisposed()) {
                return;
            }
            zv9Var.onComplete();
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
