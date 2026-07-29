package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class ru9<T> extends fr9<T> {
    public final Future<? extends T> a;
    public final long b;
    public final TimeUnit c;

    public ru9(Future<? extends T> future, long timeout, TimeUnit unit) {
        this.a = future;
        this.b = timeout;
        this.c = unit;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> yv9Var) {
        o84 o84VarEmpty = o84.empty();
        yv9Var.onSubscribe(o84VarEmpty);
        if (o84VarEmpty.isDisposed()) {
            return;
        }
        try {
            long j = this.b;
            T t = j <= 0 ? this.a.get() : this.a.get(j, this.c);
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            if (t == null) {
                yv9Var.onComplete();
            } else {
                yv9Var.onSuccess(t);
            }
        } catch (Throwable th) {
            th = th;
            fz4.throwIfFatal(th);
            if (th instanceof ExecutionException) {
                th = th.getCause();
            }
            fz4.throwIfFatal(th);
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            yv9Var.onError(th);
        }
    }
}
