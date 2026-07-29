package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class w94 extends a78 {

    @dza
    public final b94 e;

    public w94(@dza b94 b94Var) {
        this.e = b94Var;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return false;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        this.e.dispose();
    }
}
