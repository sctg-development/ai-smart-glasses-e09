package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface eh4 {
    static /* synthetic */ Object drag$default(eh4 eh4Var, tqa tqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drag");
        }
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return eh4Var.drag(tqaVar, wm6Var, uy2Var);
    }

    /* JADX INFO: renamed from: dispatchRawDelta-k-4lQ0M, reason: not valid java name */
    void mo1682dispatchRawDeltak4lQ0M(long j);

    @k1b
    Object drag(@dza tqa tqaVar, @dza wm6<? super gg4, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var);
}
