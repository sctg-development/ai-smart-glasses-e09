package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class bye<T> extends oxe<T> {
    public final sqf<? extends n2f<? extends T>> a;

    public bye(sqf<? extends n2f<? extends T>> singleSupplier) {
        this.a = singleSupplier;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        try {
            n2f<? extends T> n2fVar = this.a.get();
            Objects.requireNonNull(n2fVar, "The singleSupplier returned a null SingleSource");
            n2fVar.subscribe(observer);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
