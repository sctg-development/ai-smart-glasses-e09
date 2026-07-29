package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class p0f<T> extends oxe<T> {
    public final sqf<? extends T> a;

    public p0f(sqf<? extends T> supplier) {
        this.a = supplier;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> l1fVar) {
        o84 o84VarEmpty = o84.empty();
        l1fVar.onSubscribe(o84VarEmpty);
        if (o84VarEmpty.isDisposed()) {
            return;
        }
        try {
            T t = this.a.get();
            Objects.requireNonNull(t, "The supplier returned a null value");
            if (o84VarEmpty.isDisposed()) {
                return;
            }
            l1fVar.onSuccess(t);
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
