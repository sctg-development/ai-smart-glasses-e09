package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class l0h extends g13 {

    @dza
    public static final l0h c = new l0h();

    private l0h() {
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        i0i i0iVar = (i0i) y03Var.get(i0i.c);
        if (i0iVar == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        i0iVar.b = true;
    }

    @Override // defpackage.g13
    public boolean isDispatchNeeded(@dza y03 y03Var) {
        return false;
    }

    @Override // defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
