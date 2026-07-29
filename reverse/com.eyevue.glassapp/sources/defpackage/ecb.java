package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ecb<T, R> extends oxe<R> {
    public final deb<T> a;
    public final sqf<R> b;
    public final ez0<R, ? super T, R> c;

    public ecb(deb<T> source, sqf<R> seedSupplier, ez0<R, ? super T, R> reducer) {
        this.a = source;
        this.b = seedSupplier;
        this.c = reducer;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        try {
            R r = this.b.get();
            Objects.requireNonNull(r, "The seedSupplier returned a null value");
            this.a.subscribe(new dcb.a(observer, this.c, r));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
