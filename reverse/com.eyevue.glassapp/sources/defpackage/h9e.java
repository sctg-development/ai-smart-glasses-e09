package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface h9e {

    public static final class a {
        @Deprecated
        public static boolean getCanScrollBackward(@dza h9e h9eVar) {
            return h9e.super.getCanScrollBackward();
        }

        @Deprecated
        public static boolean getCanScrollForward(@dza h9e h9eVar) {
            return h9e.super.getCanScrollForward();
        }

        @Deprecated
        public static boolean getLastScrolledBackward(@dza h9e h9eVar) {
            return h9e.super.getLastScrolledBackward();
        }

        @Deprecated
        public static boolean getLastScrolledForward(@dza h9e h9eVar) {
            return h9e.super.getLastScrolledForward();
        }
    }

    static /* synthetic */ Object scroll$default(h9e h9eVar, tqa tqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scroll");
        }
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return h9eVar.scroll(tqaVar, wm6Var, uy2Var);
    }

    float dispatchRawDelta(float f);

    default boolean getCanScrollBackward() {
        return true;
    }

    default boolean getCanScrollForward() {
        return true;
    }

    default boolean getLastScrolledBackward() {
        return false;
    }

    default boolean getLastScrolledForward() {
        return false;
    }

    boolean isScrollInProgress();

    @k1b
    Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var);
}
