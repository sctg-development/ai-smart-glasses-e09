package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class kt9<T> extends gr9<T> {
    public final Callable<? extends Throwable> a;

    public kt9(Callable<? extends Throwable> callable) {
        this.a = callable;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        zv9Var.onSubscribe(s94.disposed());
        try {
            th = (Throwable) d3b.requireNonNull(this.a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            ez4.throwIfFatal(th);
        }
        zv9Var.onError(th);
    }
}
