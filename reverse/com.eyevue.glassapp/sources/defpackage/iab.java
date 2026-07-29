package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class iab<R, T> extends w3<T, R> {
    public final lbb<? extends R, ? super T> b;

    public iab(deb<T> source, lbb<? extends R, ? super T> operator) {
        super(source);
        this.b = operator;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        try {
            wgb<? super Object> wgbVarApply = this.b.apply(observer);
            Objects.requireNonNull(wgbVarApply, "Operator " + this.b + " returned a null Observer");
            this.a.subscribe(wgbVarApply);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
