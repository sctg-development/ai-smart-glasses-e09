package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class co2 {
    @n55
    @k1b
    public static final ao2 observe(@dza in2 in2Var, @dza zn2 zn2Var) {
        nn2 nn2Var = (nn2) on2.getCompositionService(in2Var, on2.getCompositionImplServiceKey());
        if (nn2Var != null) {
            return nn2Var.observe$runtime_release(zn2Var);
        }
        return null;
    }

    @n55
    @dza
    public static final ao2 observe(@dza mad madVar, @dza pad padVar) {
        t08.checkNotNull(madVar, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
        return ((nad) madVar).observe$runtime_release(padVar);
    }
}
