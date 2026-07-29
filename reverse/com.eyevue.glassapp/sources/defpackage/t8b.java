package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class t8b<T> extends Observable<T> implements Callable<T> {
    public final Callable<? extends T> a;

    public t8b(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return (T) d3b.requireNonNull(this.a.call(), "The callable returned a null value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        fw3 fw3Var = new fw3(vgbVar);
        vgbVar.onSubscribe(fw3Var);
        if (fw3Var.isDisposed()) {
            return;
        }
        try {
            fw3Var.complete(d3b.requireNonNull(this.a.call(), "Callable returned null"));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (fw3Var.isDisposed()) {
                exd.onError(th);
            } else {
                vgbVar.onError(th);
            }
        }
    }
}
