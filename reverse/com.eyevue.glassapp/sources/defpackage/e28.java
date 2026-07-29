package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class e28 extends yff {
    public final ek6 a;
    public final Object b;

    public e28(ek6 ek6Var, Object obj) {
        this.a = ek6Var;
        this.b = obj;
    }

    @Override // defpackage.yff
    public void evaluate() throws Throwable {
        this.a.invokeExplosively(this.b, new Object[0]);
    }
}
