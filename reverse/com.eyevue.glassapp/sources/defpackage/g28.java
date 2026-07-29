package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class g28 extends a78 {

    @dza
    public final gm6<Throwable, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public g28(@dza gm6<? super Throwable, u1h> gm6Var) {
        this.e = gm6Var;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return false;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        this.e.invoke(th);
    }
}
