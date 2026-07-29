package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nq4 implements oq4 {

    @dza
    public static final nq4 a = new nq4();

    @dza
    public static oq4 b = new mq3();
    public static final int c = 8;

    private nq4() {
    }

    @Override // defpackage.oq4
    @dza
    public bff<Boolean> getFontLoaded() {
        return b.getFontLoaded();
    }

    @mkh
    public final void setDelegateForTesting$ui_text_release(@k1b oq4 oq4Var) {
        if (oq4Var == null) {
            oq4Var = new mq3();
        }
        b = oq4Var;
    }
}
