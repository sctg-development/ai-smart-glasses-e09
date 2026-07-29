package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class dg2 extends ie2 {
    public final Callable<?> a;

    public dg2(Callable<?> callable) {
        this.a = callable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        p84 p84VarEmpty = s94.empty();
        nh2Var.onSubscribe(p84VarEmpty);
        try {
            this.a.call();
            if (p84VarEmpty.isDisposed()) {
                return;
            }
            nh2Var.onComplete();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            if (p84VarEmpty.isDisposed()) {
                exd.onError(th);
            } else {
                nh2Var.onError(th);
            }
        }
    }
}
