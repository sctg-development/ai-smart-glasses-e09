package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class l0f<T> extends pxe<T> {
    public final Callable<? extends T> a;

    public l0f(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        p84 p84VarEmpty = s94.empty();
        m1fVar.onSubscribe(p84VarEmpty);
        if (p84VarEmpty.isDisposed()) {
            return;
        }
        try {
            a06 a06Var = (Object) d3b.requireNonNull(this.a.call(), "The callable returned a null value");
            if (p84VarEmpty.isDisposed()) {
                return;
            }
            m1fVar.onSuccess(a06Var);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (p84VarEmpty.isDisposed()) {
                exd.onError(th);
            } else {
                m1fVar.onError(th);
            }
        }
    }
}
