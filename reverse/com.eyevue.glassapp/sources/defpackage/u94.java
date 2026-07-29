package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class u94 implements ao1 {

    @dza
    public final b94 a;

    public u94(@dza b94 b94Var) {
        this.a = b94Var;
    }

    @Override // defpackage.ao1
    public void invoke(@k1b Throwable th) {
        this.a.dispose();
    }

    @dza
    public String toString() {
        return "DisposeOnCancel[" + this.a + g2.l;
    }
}
