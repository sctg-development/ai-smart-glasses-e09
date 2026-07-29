package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public interface agd extends e.c {

    public static final class a {
        @Deprecated
        public static boolean all(@dza agd agdVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return agd.super.all(gm6Var);
        }

        @Deprecated
        public static boolean any(@dza agd agdVar, @dza gm6<? super e.c, Boolean> gm6Var) {
            return agd.super.any(gm6Var);
        }

        @Deprecated
        public static <R> R foldIn(@dza agd agdVar, R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
            return (R) agd.super.foldIn(r, wm6Var);
        }

        @Deprecated
        public static <R> R foldOut(@dza agd agdVar, R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
            return (R) agd.super.foldOut(r, wm6Var);
        }

        @dza
        @Deprecated
        public static e then(@dza agd agdVar, @dza e eVar) {
            return agd.super.then(eVar);
        }
    }

    void onRemeasurementAvailable(@dza zfd zfdVar);
}
