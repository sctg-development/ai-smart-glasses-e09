package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class kg2 extends ie2 {
    public final Runnable a;

    public kg2(Runnable runnable) {
        this.a = runnable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        p84 p84VarEmpty = s94.empty();
        nh2Var.onSubscribe(p84VarEmpty);
        try {
            this.a.run();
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
