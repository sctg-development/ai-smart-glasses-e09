package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface sh4 extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza sh4 sh4Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return sh4.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza sh4 sh4Var, @dza gm6<? super e.c, Boolean> gm6Var) {
            return sh4.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza sh4 sh4Var, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) sh4.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza sh4 sh4Var, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) sh4.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza sh4 sh4Var, @dza e eVar) {
            return sh4.super.then(eVar);
        }
    }

    void draw(@dza lv2 lv2Var);
}
