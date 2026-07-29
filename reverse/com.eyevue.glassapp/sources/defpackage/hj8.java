package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
public interface hj8 extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza hj8 hj8Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return hj8.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza hj8 hj8Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return hj8.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza hj8 hj8Var, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) hj8.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza hj8 hj8Var, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) hj8.super.foldOut(r, wm6Var);
        }

        @Deprecated
        public static int maxIntrinsicHeight(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
            return hj8.super.maxIntrinsicHeight(n08Var, l08Var, i);
        }

        @Deprecated
        public static int maxIntrinsicWidth(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
            return hj8.super.maxIntrinsicWidth(n08Var, l08Var, i);
        }

        @Deprecated
        public static int minIntrinsicHeight(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
            return hj8.super.minIntrinsicHeight(n08Var, l08Var, i);
        }

        @Deprecated
        public static int minIntrinsicWidth(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
            return hj8.super.minIntrinsicWidth(n08Var, l08Var, i);
        }

        @dza
        @Deprecated
        public static e then(@dza hj8 hj8Var, @dza e eVar) {
            return hj8.super.then(eVar);
        }
    }

    default int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return fz9.a.maxHeight(this, n08Var, l08Var, i);
    }

    default int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return fz9.a.maxWidth(this, n08Var, l08Var, i);
    }

    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    jy9 mo214measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j);

    default int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return fz9.a.minHeight(this, n08Var, l08Var, i);
    }

    default int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return fz9.a.minWidth(this, n08Var, l08Var, i);
    }
}
