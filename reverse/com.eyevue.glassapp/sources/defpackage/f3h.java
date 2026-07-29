package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class f3h extends g13 {

    @dza
    public static final f3h c = new f3h();

    private f3h() {
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        zs3.F.dispatchWithContext$kotlinx_coroutines_core(runnable, true, false);
    }

    @Override // defpackage.g13
    @sx7
    public void dispatchYield(@dza y03 y03Var, @dza Runnable runnable) {
        zs3.F.dispatchWithContext$kotlinx_coroutines_core(runnable, true, true);
    }

    @Override // defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        ft8.checkParallelism(i);
        return i >= wyf.d ? ft8.namedOrThis(this, str) : super.limitedParallelism(i, str);
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return "Dispatchers.IO";
    }
}
