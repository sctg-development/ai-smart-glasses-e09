package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class mib extends eo4 {
    public final eo4 a;
    public final float b;

    public mib(@kya eo4 eo4Var, float f) {
        this.a = eo4Var;
        this.b = f;
    }

    @Override // defpackage.eo4
    public boolean a() {
        return this.a.a();
    }

    @Override // defpackage.eo4
    public void getEdgePath(float f, float f2, float f3, @kya zpe zpeVar) {
        this.a.getEdgePath(f, f2 - this.b, f3, zpeVar);
    }
}
