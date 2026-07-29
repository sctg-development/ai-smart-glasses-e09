package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wy6 implements am8 {

    @dza
    public final wm6<cz3, ku2, zl8> a;
    public long b = nu2.Constraints$default(0, 0, 0, 0, 15, null);
    public float c;

    @k1b
    public zl8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public wy6(@dza wm6<? super cz3, ? super ku2, zl8> wm6Var) {
        this.a = wm6Var;
    }

    @Override // defpackage.am8
    @dza
    /* JADX INFO: renamed from: invoke-0kLqBqw */
    public zl8 mo185invoke0kLqBqw(@dza cz3 cz3Var, long j) {
        if (this.d != null && ku2.m2955equalsimpl0(this.b, j) && this.c == cz3Var.getDensity()) {
            zl8 zl8Var = this.d;
            t08.checkNotNull(zl8Var);
            return zl8Var;
        }
        this.b = j;
        this.c = cz3Var.getDensity();
        zl8 zl8VarInvoke = this.a.invoke(cz3Var, ku2.m2950boximpl(j));
        this.d = zl8VarInvoke;
        return zl8VarInvoke;
    }
}
