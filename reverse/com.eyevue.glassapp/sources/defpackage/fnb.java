package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface fnb extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza fnb fnbVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return fnb.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza fnb fnbVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return fnb.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza fnb fnbVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) fnb.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza fnb fnbVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) fnb.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza fnb fnbVar, @dza e eVar) {
            return fnb.super.then(eVar);
        }
    }

    void onPlaced(@dza ri8 ri8Var);
}
