package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class y0f<T, R> extends oxe<R> {
    public final n2f<T> a;
    public final s1f<? extends R, ? super T> b;

    public y0f(n2f<T> source, s1f<? extends R, ? super T> onLift) {
        this.a = source;
        this.b = onLift;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        try {
            l1f<? super Object> l1fVarApply = this.b.apply(observer);
            Objects.requireNonNull(l1fVarApply, "The onLift returned a null SingleObserver");
            this.a.subscribe(l1fVarApply);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
