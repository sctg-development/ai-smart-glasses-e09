package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class k0f<T> extends oxe<T> {
    public final Callable<? extends T> a;

    public k0f(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> l1fVar) {
        o84 o84VarEmpty = o84.empty();
        l1fVar.onSubscribe(o84VarEmpty);
        if (o84VarEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.a.call();
            Objects.requireNonNull(tCall, "The callable returned a null value");
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            l1fVar.onSuccess(tCall);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (o84VarEmpty.isDisposed()) {
                dxd.onError(th);
            } else {
                l1fVar.onError(th);
            }
        }
    }
}
