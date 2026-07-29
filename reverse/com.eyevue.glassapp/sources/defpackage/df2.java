package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class df2 extends he2 {
    public final sqf<? extends zh2> a;

    public df2(sqf<? extends zh2> completableSupplier) {
        this.a = completableSupplier;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        try {
            zh2 zh2Var = this.a.get();
            Objects.requireNonNull(zh2Var, "The completableSupplier returned a null CompletableSource");
            zh2Var.subscribe(observer);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
