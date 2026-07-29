package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class upd extends a78 {

    @dza
    public final uy2<u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public upd(@dza uy2<? super u1h> uy2Var) {
        this.e = uy2Var;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return false;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        uy2<u1h> uy2Var = this.e;
        lpd.a aVar = lpd.b;
        uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
    }
}
