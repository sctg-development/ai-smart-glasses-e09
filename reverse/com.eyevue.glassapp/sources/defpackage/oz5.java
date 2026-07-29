package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class oz5<T> extends vw5<T> {
    public final sqf<? extends p1d<? extends T>> b;

    public oz5(sqf<? extends p1d<? extends T>> supplier) {
        this.b = supplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        try {
            p1d<? extends T> p1dVar = this.b.get();
            Objects.requireNonNull(p1dVar, "The publisher supplied is null");
            p1dVar.subscribe(s);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
