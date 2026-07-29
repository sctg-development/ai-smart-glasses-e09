package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class ptd implements nw2 {
    public final String a;
    public final jx<Float, Float> b;

    public ptd(String str, jx<Float, Float> jxVar) {
        this.a = str;
        this.b = jxVar;
    }

    public jx<Float, Float> getCornerRadius() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    @Override // defpackage.nw2
    @l1b
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new qtd(xa9Var, rp0Var, this);
    }
}
