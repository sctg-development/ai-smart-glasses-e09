package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class su9<T> extends gr9<T> {
    public final Future<? extends T> a;
    public final long b;
    public final TimeUnit c;

    public su9(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.a = future;
        this.b = j;
        this.c = timeUnit;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        p84 p84VarEmpty = s94.empty();
        zv9Var.onSubscribe(p84VarEmpty);
        if (p84VarEmpty.isDisposed()) {
            return;
        }
        try {
            long j = this.b;
            T t = j <= 0 ? this.a.get() : this.a.get(j, this.c);
            if (p84VarEmpty.isDisposed()) {
                return;
            }
            if (t == null) {
                zv9Var.onComplete();
            } else {
                zv9Var.onSuccess(t);
            }
        } catch (Throwable th) {
            th = th;
            if (th instanceof ExecutionException) {
                th = th.getCause();
            }
            ez4.throwIfFatal(th);
            if (p84VarEmpty.isDisposed()) {
                return;
            }
            zv9Var.onError(th);
        }
    }
}
