package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class lv9<T, R> extends b3<T, R> {
    public final iw9<? extends R, ? super T> b;

    public lv9(nw9<T> source, iw9<? extends R, ? super T> operator) {
        super(source);
        this.b = operator;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        try {
            yv9<? super Object> yv9VarApply = this.b.apply(observer);
            Objects.requireNonNull(yv9VarApply, "The operator returned a null MaybeObserver");
            this.a.subscribe(yv9VarApply);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
