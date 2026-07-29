package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cq8 implements em8 {

    @dza
    public final wm6<cz3, ku2, dq8> a;
    public long b = nu2.Constraints$default(0, 0, 0, 0, 15, null);
    public float c;

    @k1b
    public dq8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public cq8(@dza wm6<? super cz3, ? super ku2, dq8> wm6Var) {
        this.a = wm6Var;
    }

    @Override // defpackage.em8
    @dza
    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public dq8 mo1084invoke0kLqBqw(@dza cz3 cz3Var, long j) {
        if (this.d != null && ku2.m2955equalsimpl0(this.b, j) && this.c == cz3Var.getDensity()) {
            dq8 dq8Var = this.d;
            t08.checkNotNull(dq8Var);
            return dq8Var;
        }
        this.b = j;
        this.c = cz3Var.getDensity();
        dq8 dq8VarInvoke = this.a.invoke(cz3Var, ku2.m2950boximpl(j));
        this.d = dq8VarInvoke;
        return dq8VarInvoke;
    }
}
