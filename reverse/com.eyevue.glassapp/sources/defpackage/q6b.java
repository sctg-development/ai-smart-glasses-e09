package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class q6b<T> extends c4b<T> {
    public final sqf<? extends deb<? extends T>> a;

    public q6b(sqf<? extends deb<? extends T>> supplier) {
        this.a = supplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        try {
            deb<? extends T> debVar = this.a.get();
            Objects.requireNonNull(debVar, "The supplier returned a null ObservableSource");
            debVar.subscribe(observer);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
