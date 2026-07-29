package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class t16<T> extends vw5<T> implements sqf<T> {
    public final Callable<? extends T> b;

    public t16(Callable<? extends T> callable) {
        this.b = callable;
    }

    @Override // defpackage.sqf
    public T get() throws Exception {
        T tCall = this.b.call();
        Objects.requireNonNull(tCall, "The callable returned a null value");
        return tCall;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        kw3 kw3Var = new kw3(s);
        s.onSubscribe(kw3Var);
        try {
            T tCall = this.b.call();
            Objects.requireNonNull(tCall, "The callable returned a null value");
            kw3Var.complete(tCall);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            if (kw3Var.isCancelled()) {
                dxd.onError(th);
            } else {
                s.onError(th);
            }
        }
    }
}
