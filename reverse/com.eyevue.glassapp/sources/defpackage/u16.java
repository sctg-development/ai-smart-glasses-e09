package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class u16<T> extends ww5<T> implements Callable<T> {
    public final Callable<? extends T> b;

    public u16(Callable<? extends T> callable) {
        this.b = callable;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return (T) d3b.requireNonNull(this.b.call(), "The callable returned a null value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        lw3 lw3Var = new lw3(oofVar);
        oofVar.onSubscribe(lw3Var);
        try {
            lw3Var.complete(d3b.requireNonNull(this.b.call(), "The callable returned a null value"));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (lw3Var.isCancelled()) {
                exd.onError(th);
            } else {
                oofVar.onError(th);
            }
        }
    }
}
