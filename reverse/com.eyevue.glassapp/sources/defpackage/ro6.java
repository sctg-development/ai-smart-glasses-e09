package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public interface ro6<T> extends iu5<T> {

    public static final class a {
        public static /* synthetic */ iu5 fuse$default(ro6 ro6Var, y03 y03Var, int i, pe1 pe1Var, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i2 & 1) != 0) {
                y03Var = tr4.a;
            }
            if ((i2 & 2) != 0) {
                i = -3;
            }
            if ((i2 & 4) != 0) {
                pe1Var = pe1.SUSPEND;
            }
            return ro6Var.fuse(y03Var, i, pe1Var);
        }
    }

    @dza
    iu5<T> fuse(@dza y03 y03Var, int i, @dza pe1 pe1Var);
}
