package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class wee {
    public static final int c = 8;

    @dza
    public final qj8 a;

    @dza
    public final ks4 b;

    public wee(@dza qj8 qj8Var, @dza ks4 ks4Var) {
        this.a = qj8Var;
        this.b = ks4Var;
    }

    @dza
    public final see getRootSemanticsNode() {
        return uee.SemanticsNode(this.a, true);
    }

    @dza
    public final see getUnmergedRootSemanticsNode() {
        return new see(this.b, false, this.a, new mee());
    }
}
