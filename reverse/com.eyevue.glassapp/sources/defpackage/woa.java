package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class woa implements voa {

    @dza
    public final fqa<vw7> a = vqe.MutableSharedFlow$default(0, 16, pe1.DROP_OLDEST, 1, null);

    @Override // defpackage.voa
    @k1b
    public Object emit(@dza vw7 vw7Var, @dza uy2<? super u1h> uy2Var) {
        Object objEmit = getInteractions().emit(vw7Var, uy2Var);
        return objEmit == w08.getCOROUTINE_SUSPENDED() ? objEmit : u1h.a;
    }

    @Override // defpackage.voa
    public boolean tryEmit(@dza vw7 vw7Var) {
        return getInteractions().tryEmit(vw7Var);
    }

    @Override // defpackage.ww7
    @dza
    public fqa<vw7> getInteractions() {
        return this.a;
    }
}
