package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class cs9<T> extends fr9<T> {
    public final sqf<? extends nw9<? extends T>> a;

    public cs9(sqf<? extends nw9<? extends T>> maybeSupplier) {
        this.a = maybeSupplier;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        try {
            nw9<? extends T> nw9Var = this.a.get();
            Objects.requireNonNull(nw9Var, "The maybeSupplier returned a null MaybeSource");
            nw9Var.subscribe(observer);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
