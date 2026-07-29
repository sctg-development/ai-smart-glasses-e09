package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fx6 implements cgd {

    @dza
    public final ex6 a;

    @dza
    public final gx6 b;

    public fx6(@dza ex6 ex6Var) {
        this.a = ex6Var;
        this.b = ex6Var.createGraphicsLayer();
    }

    @dza
    public final gx6 getGraphicsLayer() {
        return this.b;
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
        this.a.releaseGraphicsLayer(this.b);
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        this.a.releaseGraphicsLayer(this.b);
    }

    @Override // defpackage.cgd
    public void onRemembered() {
    }
}
