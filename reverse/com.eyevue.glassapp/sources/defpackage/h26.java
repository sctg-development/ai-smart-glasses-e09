package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class h26<T> extends vw5<T> implements sqf<T> {
    public final sqf<? extends T> b;

    public h26(sqf<? extends T> supplier) {
        this.b = supplier;
    }

    @Override // defpackage.sqf
    public T get() throws Throwable {
        T t = this.b.get();
        Objects.requireNonNull(t, "The supplier returned a null value");
        return t;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        kw3 kw3Var = new kw3(s);
        s.onSubscribe(kw3Var);
        try {
            T t = this.b.get();
            Objects.requireNonNull(t, "The supplier returned a null value");
            kw3Var.complete(t);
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
