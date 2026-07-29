package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface oh4 extends sh4 {

    public static final class a {
        @Deprecated
        public static boolean all(@dza oh4 oh4Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return oh4.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza oh4 oh4Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return oh4.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza oh4 oh4Var, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) oh4.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza oh4 oh4Var, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) oh4.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza oh4 oh4Var, @dza e eVar) {
            return oh4.super.then(eVar);
        }
    }

    void onBuildCache(@dza xe1 xe1Var);
}
