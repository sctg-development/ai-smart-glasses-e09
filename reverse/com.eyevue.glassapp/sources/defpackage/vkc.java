package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface vkc extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza vkc vkcVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return vkc.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza vkc vkcVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return vkc.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza vkc vkcVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) vkc.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza vkc vkcVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) vkc.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza vkc vkcVar, @dza e eVar) {
            return vkc.super.then(eVar);
        }
    }

    @dza
    ukc getPointerInputFilter();
}
