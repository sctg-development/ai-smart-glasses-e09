package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface vb1 {
    static /* synthetic */ Object bringIntoView$default(vb1 vb1Var, ocd ocdVar, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bringIntoView");
        }
        if ((i & 1) != 0) {
            ocdVar = null;
        }
        return vb1Var.bringIntoView(ocdVar, uy2Var);
    }

    @k1b
    Object bringIntoView(@k1b ocd ocdVar, @dza uy2<? super u1h> uy2Var);
}
