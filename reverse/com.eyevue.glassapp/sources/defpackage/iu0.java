package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
@u55
public interface iu0 {
    static /* synthetic */ Object show$default(iu0 iu0Var, tqa tqaVar, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return iu0Var.show(tqaVar, uy2Var);
    }

    void dismiss();

    boolean isPersistent();

    boolean isVisible();

    void onDispose();

    @k1b
    Object show(@dza tqa tqaVar, @dza uy2<? super u1h> uy2Var);
}
