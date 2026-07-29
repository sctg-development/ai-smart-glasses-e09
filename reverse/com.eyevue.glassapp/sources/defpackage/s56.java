package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class s56<T, R> extends oxe<R> {
    public final p1d<T> a;
    public final sqf<R> b;
    public final ez0<R, ? super T, R> c;

    public s56(p1d<T> source, sqf<R> seedSupplier, ez0<R, ? super T, R> reducer) {
        this.a = source;
        this.b = seedSupplier;
        this.c = reducer;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        try {
            R r = this.b.get();
            Objects.requireNonNull(r, "The seedSupplier returned a null value");
            this.a.subscribe(new r56.a(observer, this.c, r));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
