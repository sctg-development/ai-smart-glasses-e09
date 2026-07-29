package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vg2 extends ie2 {
    public final ai2 a;
    public final uh2 b;

    public vg2(ai2 ai2Var, uh2 uh2Var) {
        this.a = ai2Var;
        this.b = uh2Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        try {
            this.a.subscribe(this.b.apply(nh2Var));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }
}
