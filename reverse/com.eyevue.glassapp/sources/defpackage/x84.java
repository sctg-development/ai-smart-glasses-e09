package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x84 implements cgd {

    @dza
    public final gm6<z84, y84> a;

    @k1b
    public y84 b;

    /* JADX WARN: Multi-variable type inference failed */
    public x84(@dza gm6<? super z84, ? extends y84> gm6Var) {
        this.a = gm6Var;
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        y84 y84Var = this.b;
        if (y84Var != null) {
            y84Var.dispose();
        }
        this.b = null;
    }

    @Override // defpackage.cgd
    public void onRemembered() {
        this.b = this.a.invoke(dp4.a);
    }
}
