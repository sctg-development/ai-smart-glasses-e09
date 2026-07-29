package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface jng {

    public static final class a {
    }

    static /* synthetic */ Object transform$default(jng jngVar, tqa tqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transform");
        }
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return jngVar.transform(tqaVar, wm6Var, uy2Var);
    }

    boolean isTransformInProgress();

    @k1b
    Object transform(@dza tqa tqaVar, @dza wm6<? super ing, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var);
}
