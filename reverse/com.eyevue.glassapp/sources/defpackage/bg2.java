package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class bg2 extends ie2 {
    public final j8 a;

    public bg2(j8 j8Var) {
        this.a = j8Var;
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
