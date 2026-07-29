package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p55
@nxe(version = "1.3")
@gz2
public interface ez2 {

    public static final class a {
        public static /* synthetic */ fn1 callsInPlace$default(ez2 ez2Var, km6 km6Var, b28 b28Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
            }
            if ((i & 2) != 0) {
                b28Var = b28.UNKNOWN;
            }
            return ez2Var.callsInPlace(km6Var, b28Var);
        }
    }

    @dza
    @gz2
    <R> fn1 callsInPlace(@dza km6<? extends R> km6Var, @dza b28 b28Var);

    @dza
    @gz2
    sqd returns();

    @dza
    @gz2
    sqd returns(@k1b Object obj);

    @dza
    @gz2
    uqd returnsNotNull();
}
