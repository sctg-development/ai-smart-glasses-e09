package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class ef2 extends ie2 {
    public final Callable<? extends ai2> a;

    public ef2(Callable<? extends ai2> callable) {
        this.a = callable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        try {
            ((ai2) d3b.requireNonNull(this.a.call(), "The completableSupplier returned a null CompletableSource")).subscribe(nh2Var);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, nh2Var);
        }
    }
}
