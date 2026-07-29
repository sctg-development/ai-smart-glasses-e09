package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface zlb extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza zlb zlbVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return zlb.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza zlb zlbVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return zlb.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza zlb zlbVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) zlb.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza zlb zlbVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) zlb.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza zlb zlbVar, @dza e eVar) {
            return zlb.super.then(eVar);
        }
    }

    void onGloballyPositioned(@dza ri8 ri8Var);
}
