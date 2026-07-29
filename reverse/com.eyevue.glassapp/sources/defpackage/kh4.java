package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface kh4 {

    public static final class a {
    }

    static /* synthetic */ Object drag$default(kh4 kh4Var, tqa tqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drag");
        }
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return kh4Var.drag(tqaVar, wm6Var, uy2Var);
    }

    void dispatchRawDelta(float f);

    @k1b
    Object drag(@dza tqa tqaVar, @dza wm6<? super yg4, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var);
}
